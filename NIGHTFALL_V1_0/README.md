# NIGHTFALL V1.0 — Quest 2 visual demo

This project builds a simple Android APK with a dark-purple neon ADB-style control panel. It is a standalone 2D Android app intended as a first prototype for testing on a Quest headset.

**Important limitations:** this first APK is not yet a true 3D wrist-attached VR menu. The ADB console is a visual mock-up and does not connect to ADB. Movement controls are demo sliders only and do not affect Gorilla Tag. A true wrist menu requires a Unity/OpenXR project and controller tracking integration.

## Build from a phone using GitHub Actions
1. Create a GitHub account if needed.
2. Create a new public or private repository named `NIGHTFALL`.
3. Upload the contents of this folder to the repository root (not the containing folder itself).
4. Open the repository's **Actions** tab and select **Build NIGHTFALL APK**.
5. Press **Run workflow**. When complete, open the run and download the `NIGHTFALL-debug-apk` artifact.
6. Extract the artifact ZIP to get `app-debug.apk`.

The APK is debug-signed by the Android build process and can be installed for testing. Quest compatibility and UI presentation must be tested on the headset.
