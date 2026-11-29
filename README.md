# XiaoZhi Control — cloud-build starter

This is a small native Android starter app with a GitHub Actions workflow that builds a **debug APK** in the cloud.

## Build without installing Android Studio

1. Create a GitHub account and a **private** repository.
2. Upload the contents of this folder to the repository (keep the `.github` folder).
3. Open the repository's **Actions** tab.
4. Select **Build XiaoZhi Control APK** and press **Run workflow**.
5. When the run finishes, open it and download the `XiaoZhiControl-debug-apk` artifact.
6. Extract the downloaded artifact ZIP; it contains `app-debug.apk`.

A push to the `main` branch also starts a build automatically.

## Important limitations

- This is a starter/demo app, not a finished XiaoZhi controller.
- The AI Chat button only displays a local demo response.
- It does not yet connect to the robot, control motors, read battery level, or discover Wi-Fi.
- Real functionality requires the exact robot firmware/API protocol and safe, documented command formats.

## Build note

The workflow uses the GitHub-hosted runner's installed Gradle command and Android SDK. No Android Studio installation is required on your PC.
