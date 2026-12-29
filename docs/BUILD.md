# Build
GitHub Actions (`.github/workflows/android.yml`) builds a debug APK, runs lint and fails if the APK requests INTERNET.
Pinned: Gradle 8.9, AGP 8.7.3, Kotlin 2.0.21, Compose BOM 2024.12.01, compile/target SDK 35, min SDK 26. These are not the latest releases; review before release.
Debug signing keys differ between CI runs, so uninstall before installing a newer debug APK. Do not store real data in debug builds.
Phase 1 keeps the theme choice for the current session only.
