# TETRA CAB Android starter app

This is a native Android Studio starter project for TETRA CAB SERVICE.

## Included in this first prototype
- Passenger ride request form (name, phone, pickup, destination, notes).
- Admin booking list.
- Manual driver assignment from a sample driver list.
- Mark booking as completed.
- Driver workspace showing assigned demo trips.
- TETRA branding and the supplied business contact number.

## Important limitations
This is a local prototype, not a production ride-hailing service and not an installable APK yet.
Data is held only in app memory and is lost when the app process is closed.
It does NOT yet send bookings to your phone, support real passenger/driver accounts,
sync across devices, send push notifications, calculate fares, or provide live GPS tracking.
Those require a secure backend/database, authentication, notification service, and a maps/location
integration. The driver names are placeholders and should be replaced with your real driver roster.

## Build an APK
1. Install Android Studio on a computer.
2. Open this `TetraCabAndroid` folder in Android Studio.
3. Allow Gradle sync and install the required Android SDK (API 35).
4. Select **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
5. Android Studio will show the generated APK location.

Package: `com.tetracab.app`
Minimum Android: Android 8.0 (API 26)

## Before public launch
Configure a backend (for example Firebase or a custom server), secure admin/driver login,
database rules, real driver accounts, live location sharing with driver consent, booking alerts,
fare rules, privacy policy, and Play Store signing.


## Build the APK using GitHub Actions (no Android Studio required on your phone)
1. Create a GitHub repository and upload the contents of this project to its `main` branch.
2. Open the repository's **Actions** tab.
3. Select **Build TETRA CAB APK** and choose **Run workflow** (or let the first push trigger it).
4. Wait for the workflow to finish successfully.
5. Open the completed workflow run and download the `TETRA-CAB-debug-APK` artifact.
6. Extract the downloaded artifact. The installable test APK is `app-debug.apk`.

The workflow builds a debug/test APK. A production release APK still needs a private signing key
and the production backend/security work described above.
