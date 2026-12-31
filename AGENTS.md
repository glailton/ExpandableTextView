# Git workflow

- Start every change on a new `feature/*` branch based on the latest `develop`.
- Commit and push changes only on the feature branch. Never commit or push directly to `develop` or `main`.
- Integrate through pull requests only, first from `feature/*` into `develop`, then from this repository's `develop` into `main`.
- Run `./gradlew --max-workers=3 assembleDebug testDebugUnitTest lintDebug` before requesting integration. In the prepared cloud environment, source `/workspace/expandable-android-env.sh` first.
- Track planned work in [TODO.md](TODO.md).

## Robolectric in the cloud

If the sandbox prevents Robolectric from creating `~/.robolectric-download-lock`, source the Android environment as above, then run the checks with a writable test home and the existing JVM proxy settings:

```bash
mkdir -p /workspace/robo-home
JAVA_TOOL_OPTIONS="$GRADLE_OPTS -Duser.home=/workspace/robo-home -Drobolectric.dependency.repo.url=https://repo.maven.apache.org/maven2" \
  ./gradlew --max-workers=3 assembleDebug testDebugUnitTest lintDebug
```
