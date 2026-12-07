# Tahajjud Salat (Android)

Android app guiding the Tahajjud night prayer: step-by-step screens, surah/dua
lists, bookmarks, a name list, and optional MP3 downloads.

- Package: `org.AcademyOfIslam.TahajjudSalat`
- Version: 1.1 (versionCode 2)
- Native Android (Java, plain `Activity`, no AndroidX), bundled SQLite DB in `app/src/main/assets/TahajjutSalat`

> **Origin note:** this repository was reconstructed from the compiled APK
> (`tahajjud-salat-1-1.apk`) using jadx (Java) and apktool (resources/manifest).
> The code is decompiler output with light cleanup, so naming and structure follow
> what the compiler left behind. Make sure you have the right to use and
> redistribute the original app's code, artwork, fonts and database before publishing.

## Build

Requires JDK 17 and the Android SDK (API 34).

```bash
./gradlew assembleDebug
# APK: app/build/outputs/apk/debug/app-debug.apk
```

Or push to GitHub: the **Build APK** workflow (`.github/workflows/build.yml`)
builds the debug APK and uploads it as a workflow artifact.

## Changes from the original APK

| Change | Why |
|---|---|
| Gradle project (AGP 8.5.2, Gradle 8.7), `minSdk 21`, `compileSdk 34` | Original targeted API 7 |
| `targetSdk 28` | App writes MP3s to `/sdcard/my_downloads/`; scoped storage (target 30+) would block it |
| Runtime `WRITE_EXTERNAL_STORAGE` request in `HomeActivity` | Required on Android 6+; the original only had the install-time permission |
| `android:exported="true"` on the launcher activity | Manifest requirement on modern Android |
| `android.nonFinalResIds=false` in `gradle.properties` | Code uses `case R.id.x:` in switches |
| Restored `return 0` in `DatabaseUtils.updateBookMarkByDetail` | Decompiler dropped the fall-through return |

## Known limitations

- The download screen fetches MP3s from URLs stored in the bundled database; those
  servers may no longer exist.
- `targetSdk 28` means the app can't be published on Google Play as-is. Moving to a
  current target needs the download code rewritten for scoped storage (MediaStore /
  app-specific directories).
- The database is copied from a hardcoded `/data/data/<package>/databases/` path; this
  works for the primary user, but `getDatabasePath()` would be more robust.
- Several deprecated APIs are still in use (`AsyncTask`, `ProgressDialog`,
  `Display.getWidth()`); they compile with warnings.
