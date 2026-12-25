# Git workflow

- Start every change on a new `feature/*` branch based on the latest `develop`.
- Commit and push changes only on the feature branch. Never commit or push directly to `develop` or `main`.
- Integrate through pull requests only, first from `feature/*` into `develop`, then from this repository's `develop` into `main`.
- Run `./gradlew --max-workers=3 assembleDebug testDebugUnitTest lintDebug` before requesting integration. In the prepared cloud environment, source `/workspace/expandable-android-env.sh` first.
- Track planned work in [TODO.md](TODO.md).
