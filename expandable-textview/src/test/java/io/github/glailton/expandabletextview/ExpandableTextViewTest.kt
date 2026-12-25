package io.github.glailton.expandabletextview

import android.app.Activity
import android.os.Looper
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.Robolectric
import org.robolectric.RobolectricTestRunner
import org.robolectric.Shadows.shadowOf
import org.robolectric.annotation.Config
import org.robolectric.shadows.ShadowAlertDialog

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35])
class ExpandableTextViewTest {
    private val longText = "First line\nSecond line\nHidden line"

    private fun withView(
        content: String,
        mode: Int = EXPAND_TYPE_LAYOUT,
        verify: ExpandableTextView.() -> Unit
    ) {
        Robolectric.buildActivity(Activity::class.java).use { controller ->
            val activity = controller.get()
            activity.setTheme(androidx.appcompat.R.style.Theme_AppCompat)
            controller.setup()
            val attrs = Robolectric.buildAttributeSet()
                .addAttribute(R.attr.collapsedLines, "2")
                .addAttribute(R.attr.animDuration, "0")
                .build()
            val view = ExpandableTextView(activity, attrs)
                .setExpandType(mode)
                .setReadMoreText("More")
                .setReadLessText("Less")
            view.text = content
            activity.setContentView(view)
            shadowOf(Looper.getMainLooper()).idle()
            view.verify()
        }
    }

    @Test
    fun clicksExpandAndRestoreCollapsedText() = withView(longText) {
        val collapsed = text.toString()
        assertFalse(isExpanded)
        assertEquals(2, maxLines)
        assertTrue(collapsed.startsWith("First"))
        assertTrue(collapsed.endsWith("… More"))
        assertFalse(collapsed.contains("Hidden"))

        performClick()
        assertTrue(isExpanded)
        assertEquals("$longText Less", text.toString())
        assertTrue(maxLines >= 3)

        performClick()
        assertFalse(isExpanded)
        assertEquals(2, maxLines)
        assertEquals(collapsed, text.toString())
    }

    @Test
    fun shortTextStaysUnchangedOnClick() = withView("Short") {
        assertEquals("Short", text.toString())
        performClick()
        assertEquals("Short", text.toString())
    }

    @Test
    fun popupShowsFullTextAndKeepsPreviewCollapsed() = withView(longText, EXPAND_TYPE_POPUP) {
        val preview = text.toString()
        assertTrue(preview.endsWith("… More"))
        performClick()
        val dialog = ShadowAlertDialog.getLatestAlertDialog()
        assertTrue(dialog.isShowing)
        assertEquals(longText, shadowOf(dialog).message.toString())
        assertFalse(isExpanded)
        assertEquals(preview, text.toString())
        dialog.dismiss()
    }
}
