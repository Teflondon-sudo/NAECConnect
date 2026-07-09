# NAEC Connect - Installation & Setup Guide

## System Requirements

### Minimum Requirements
- **Android Version**: 7.0 (API 24) - Minimum
- **Android Version**: 14 (API 34) - Target/Recommended
- **RAM**: 2 GB minimum (4 GB recommended)
- **Storage**: 100 MB free space
- **Internet**: WiFi or mobile data connection

### Development Requirements (For Building)
- **Java**: JDK 17 or higher
- **RAM**: 8 GB (16 GB recommended for smooth building)
- **Disk Space**: 2-3 GB
- **OS**: Windows 10+, macOS 10.14+, Linux (Ubuntu 18.04+)

## Installation Methods

### Method 1: Using Pre-Built APK (Easiest)

#### Step 1: Download APK
- Obtain `app-debug.apk` from build output or distribution channel

#### Step 2: Enable Installation from Unknown Sources
On your Android device:
1. Go to **Settings**
2. Navigate to **Apps & Notifications** (or **Applications**)
3. Tap **Advanced** or **Special app access**
4. Select **Install unknown apps** (or **Unknown sources** on older Android)
5. Choose your file manager and toggle on

#### Step 3: Install APK
1. Transfer APK to your device via USB or cloud storage
2. Open file manager
3. Navigate to the APK file
4. Tap the APK file
5. Review permissions and tap **Install**
6. Wait for installation to complete

#### Step 4: Launch App
1. Go to **Settings** → **Apps**
2. Find "NAEC Connect"
3. Tap to open, or find it in your app drawer

### Method 2: Using Android Studio (Recommended for Developers)

#### Step 1: Install Prerequisites
- Download Android Studio from https://developer.android.com/studio
- Install JDK 17: https://adoptopenjdk.net/
- Launch Android Studio and install SDK (Platform Tools, Emulator)

#### Step 2: Open Project
1. Launch Android Studio
2. Click **File** → **Open**
3. Navigate to `NAECConnect` folder
4. Click **OK**

#### Step 3: Connect Device/Emulator
- **Physical Device**: Connect via USB, enable USB Debugging
- **Emulator**: Launch via **Device Manager** in Android Studio

#### Step 4: Build & Install
1. Click **Run** menu → **Run 'app'** (or press Shift+F10)
2. Select your device from dialog
3. Android Studio will build and install automatically

### Method 3: Using ADB (Android Debug Bridge)

#### Step 1: Install ADB
```bash
# Windows (with Android Studio)
C:\Users\YourUsername\AppData\Local\Android\Sdk\platform-tools

# macOS
brew install android-platform-tools

# Linux
sudo apt-get install android-tools-adb
```

#### Step 2: Enable USB Debugging
On Android device:
1. Go to **Settings** → **About Phone**
2. Tap **Build Number** 7 times (to enable Developer Options)
3. Go to **Settings** → **Developer Options**
4. Enable **USB Debugging**

#### Step 3: Connect & Install
```bash
# Connect device via USB
adb devices  # Verify connection

# Install APK
adb install -r app/build/outputs/apk/debug/app-debug.apk

# Verify installation
adb shell pm list packages | grep naec
```

## Build from Source

### Step 1: Clone/Download Project
```bash
# Download and extract NAECConnect project
cd path/to/NAECConnect
```

### Step 2: Setup Java
Verify Java is installed and set JAVA_HOME:
```bash
# Windows
set JAVA_HOME=C:\Program Files\Java\jdk-17

# macOS/Linux
export JAVA_HOME=/Library/Java/JavaVirtualMachines/jdk-17.jdk/Contents/Home
```

### Step 3: Build APK
```bash
# Navigate to project
cd NAECConnect

# Build debug APK
./gradlew assembleDebug

# Or use the build script
./build-apk.sh  # macOS/Linux
build-apk.bat   # Windows
```

### Step 4: Locate & Install
```bash
# APK location
app/build/outputs/apk/debug/app-debug.apk

# Install using ADB
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

## First Launch

### Initial Setup
1. **App Loads**: Splash screen displays NAEC Connect logo
2. **Login Screen**: Enter credentials or use biometric login
3. **Permissions**: Grant necessary app permissions:
   - Camera (for QR code scanning)
   - Contacts (for directory)
   - Location (for asset tracking)
   - Biometric (for fingerprint login)

### Credentials (Demo)
For testing without backend:
- **Email**: demo@naec.com
- **Password**: Demo@123

Or use **Fingerprint Login** (will work on configured devices)

### First Time Features
- Dashboard displays personalized greeting
- Quick actions available immediately
- Sample data populated for exploration
- Animations and transitions working smoothly

## Configuration

### App Settings
Access from **Profile** → **Settings**:
- **Appearance**: Light/Dark mode
- **Notifications**: On/Off, notification types
- **Language**: English (default)
- **Security**: Biometric, Session timeout
- **Privacy**: Data collection preferences

### Advanced Settings (For Developers)
Edit `gradle.properties`:
```properties
# Increase memory for large builds
org.gradle.jvmargs=-Xmx2048m

# Enable parallel builds
org.gradle.parallel=true

# Enable daemon for faster builds
org.gradle.daemon=true
```

## Troubleshooting

### App Won't Install
**Error**: "App not installed" or "Invalid APK"
- **Solution**: 
  - Ensure APK is not corrupted: verify file size matches
  - Uninstall previous version: `adb uninstall com.naec.connect.debug`
  - Check device storage space (needs ~100 MB free)

### Crashes on Launch
**Error**: App force closes after opening
- **Solution**:
  - Check device is running Android 7.0 or higher
  - Clear app cache: Settings → Apps → NAEC Connect → Storage → Clear Cache
  - Reinstall app from fresh APK

### Biometric Login Not Working
**Error**: Fingerprint/Face ID fails
- **Solution**:
  - Ensure device has biometric enrolled (Settings → Security → Fingerprint)
  - Grant biometric permission in app settings
  - Some emulators don't support biometric (test on physical device)

### Build Fails with "No Space"
**Error**: Gradle build out of memory
- **Solution**:
  ```bash
  # Increase JVM memory
  set GRADLE_OPTS=-Xmx3g  # Windows
  export GRADLE_OPTS=-Xmx3g  # macOS/Linux
  ```

### Gradle Sync Issues
**Error**: "Failed to resolve dependency"
- **Solution**:
  - Delete `.gradle` folder in project
  - Click **File** → **Sync Now** in Android Studio
  - Or run: `./gradlew --refresh-dependencies`

### Device Not Recognized
**Error**: `adb devices` shows "unauthorized"
- **Solution**:
  - Tap "Allow" on device USB authorization prompt
  - Restart adb: `adb kill-server && adb start-server`
  - Try different USB cable or port

## Uninstallation

### Remove App from Device
```bash
# Via ADB
adb uninstall com.naec.connect.debug

# Via Device
Settings → Apps → NAEC Connect → Uninstall
```

### Remove Build Files (Development)
```bash
# Clean build artifacts
./gradlew clean

# Remove .gradle cache
rm -rf .gradle  # macOS/Linux
rmdir /s .gradle  # Windows
```

## Next Steps

### 1. Explore Features
- Test all modules (Messages, Projects, etc.)
- Try quick actions
- Review notifications
- Explore profile settings

### 2. Customize
- Update app name, logo, and colors in theme files
- Modify API endpoints in repositories
- Add your organization's branding

### 3. Connect to Backend
- Configure API endpoints in `data/repositories/`
- Implement authentication with your server
- Setup data synchronization

### 4. Deploy
- Build release APK for production
- Sign with your release keystore
- Distribute via Google Play Store, internal channels, or APK files

## Support & Help

### Common Errors & Solutions
See [BUILD_GUIDE.md](./BUILD_GUIDE.md) for detailed build troubleshooting.

### Documentation
- [README.md](./README.md) - Project overview
- [BUILD_GUIDE.md](./BUILD_GUIDE.md) - Build instructions
- [Android Developer Docs](https://developer.android.com/docs)
- [Jetpack Compose Documentation](https://developer.android.com/jetpack/compose/documentation)

### Getting Help
1. Check error message in Android Studio
2. Review logcat output: **View** → **Tool Windows** → **Logcat**
3. Search Android Developer documentation
4. Check GitHub issues for similar problems

## Security Notes

### During Development
- Debug APK contains symbols and is debuggable
- Don't use debug APKs for production
- Never commit API keys or credentials to version control

### Before Release
- Build release APK: `./gradlew assembleRelease`
- Sign with release keystore
- Enable ProGuard/R8 obfuscation
- Test thoroughly on real devices

## Version Information

- **App Name**: NAEC Connect
- **Version**: 1.0.0
- **Minimum SDK**: API 24 (Android 7.0)
- **Target SDK**: API 34 (Android 14)
- **Build Tool**: Gradle 8.6
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose + Material Design 3

---

**Last Updated**: 2024
**For Support**: Contact development team

