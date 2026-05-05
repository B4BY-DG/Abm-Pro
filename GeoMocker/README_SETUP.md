# GeoMocker (Android Mock Location App for QA/Development)

This project is for **testing and development** only.

## Can I run this directly from Termux?
Short answer: **Not fully on-device**.

- `GeoMocker` is a native Android app project (Android Studio/Gradle + Android SDK build).
- Termux alone usually does **not** provide a complete Android build environment (SDK manager, emulator, IDE workflow).
- So you generally **build APK on PC (Windows/macOS/Linux)**, then install/run on your phone.

## Termux-friendly workflow (recommended)
1. On your PC, open `GeoMocker/` in Android Studio.
2. Put your Google Maps API key in `app/src/main/AndroidManifest.xml` (replace `YOUR_MAPS_API_KEY`).
3. Build debug APK (`Build > Build APK(s)`).
4. Copy the APK to phone.
5. In Termux, install with:
   - `pkg install android-tools`
   - `adb install -r app-debug.apk` (when ADB over USB/Wi‑Fi is available)
6. On phone: Developer options → **Select mock location app** → choose `GeoMocker`.

## If you only have mobile + Termux (no PC)
You can still try advanced CLI setup, but it is fragile and not beginner-friendly:
- download Android command-line tools,
- install SDK/Build-tools manually,
- run Gradle from shell.

For beginners, Android Studio on PC is strongly recommended.

## 1) Requirements
- Android Studio (latest)
- Android SDK 26+
- A real Android device (recommended)

## 2) Open project
1. Open Android Studio
2. File → Open → select `GeoMocker`
3. Let Gradle sync complete

## 3) Add Google Maps API Key
Edit `app/src/main/AndroidManifest.xml` and replace:
- `YOUR_MAPS_API_KEY`

## 4) Build and install
1. Connect your Android phone
2. Enable Developer Options
3. In Developer Options, set **Select mock location app** = `GeoMocker`
4. Run from Android Studio

## 5) How to use
1. Open app
2. Tap map to pick target location
3. Tap **Start Mocking**
4. Verify in any map app
5. Tap **Stop Mocking** to restore normal behavior

## 6) Important notes
- Use only for legal, policy-compliant QA/testing.
- Some apps detect and block mocked location.
