# SinceThen

SinceThen is an Android app that tracks elapsed time since meaningful moments.

## Included
- Multi-event support
- Custom elapsed formats
- Dark, light, and system theme
- 4x1 and 4x2 widgets
- Lock-screen-capable widget categories
- Adaptive launcher icon

## Open in Android Studio
1. Open this folder in Android Studio.
2. Let Gradle sync.
3. Run on a device with Android 8.0+.

## Release checklist
- Replace `applicationId` if needed.
- Create a signing key in Android Studio.
- Test widgets across Pixel and Samsung launchers.
- Review alarm-driven widget refresh behavior on Android 13/14.
- Add a privacy policy URL before Play Store submission.
- Increment versionCode/versionName for production.

## Notes
The in-app timer updates every second.
Widgets are refreshed by an inexact repeating alarm to balance battery and freshness.
