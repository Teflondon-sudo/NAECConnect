# NAEC Connect - Quick Start & Build Guide

## Quick Start

### Building the APK

#### Option 1: Using Windows Batch Script (Easiest)
```bash
cd "c:\Users\Little One\Desktop\HTML Projects\makeup\html\naec mobile app\NAECConnect"
build-apk.bat
```

#### Option 2: Using macOS/Linux Shell Script
```bash
cd ~/Desktop/makeup/html/naec\ mobile\ app/NAECConnect
chmod +x build-apk.sh
./build-apk.sh
```

#### Option 3: Manual Build with Gradle
```bash
cd NAECConnect
./gradlew assembleDebug
```

## Build Outputs

After successful build, the APK will be located at:
```
NAECConnect/app/build/outputs/apk/debug/app-debug.apk
```

### File Size & Details
- **Debug APK**: ~5-8 MB (with all debugging symbols)
- **Format**: Android Package (APK)
- **Minimum API**: 24 (Android 7.0)
- **Target API**: 34 (Android 14)
- **Architecture**: ARM64-v8a (Primary), ARM v7 (Secondary)

## Installation on Android Device

### Prerequisites
1. Android device with USB Debugging enabled
2. Android Debug Bridge (ADB) installed
3. USB cable to connect device to computer

### Installation Steps

#### Method 1: ADB Command Line
```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

#### Method 2: Direct File Transfer
1. Transfer APK to device via USB
2. Open file manager on device
3. Navigate to the APK file
4. Tap to install
5. Grant permissions when prompted

#### Method 3: Android Studio
1. Open project in Android Studio
2. Select "Run" menu → "Run 'app'"
3. Select your device from the dialog
4. App will automatically build and install

## Build System Requirements

### Minimum System Requirements
- **RAM**: 8 GB (16 GB recommended)
- **Disk Space**: 2 GB free (for Gradle cache)
- **Java**: JDK 17 or higher
- **Gradle**: 8.6 (included via wrapper)

### Environment Variables (Optional)
```bash
# Set custom Java home if needed
set JAVA_HOME=C:\Program Files\Java\jdk-17

# Increase Gradle memory if experiencing issues
set GRADLE_OPTS=-Xmx2048m
```

## Troubleshooting

### Issue: "Java not found"
**Solution**: Install JDK 17 or higher
- Download from: https://adoptopenjdk.net/
- Add to PATH environment variable

### Issue: Build fails with "Out of memory"
**Solution**: Increase Gradle heap memory in `gradle.properties`
```properties
org.gradle.jvmargs=-Xmx2048m
```

### Issue: "SDK not found"
**Solution**: Install Android SDK
```bash
# Using Android Studio SDK Manager
# Or Android CLI: sdkmanager --install "platforms;android-34"
```

### Issue: Cannot install APK on device
**Possible causes & solutions**:
1. USB Debugging not enabled: Settings → Developer Options → USB Debugging
2. Device storage full: Free up space on device
3. App version mismatch: Uninstall previous version first: `adb uninstall com.naec.connect.debug`
4. Architecture mismatch: Check device architecture supports APK

## Build Variants

### Debug Build (Development)
```bash
./gradlew assembleDebug
```
- Contains debugging symbols
- Not optimized for size
- Debuggable via Android Studio

### Release Build (Production)
```bash
./gradlew assembleRelease
```
- Minified and obfuscated
- Optimized for size (~3-4 MB)
- Must be signed with release keystore

## Continuous Integration

### Building via CI/CD Pipeline
```yaml
# Example GitHub Actions
- name: Build APK
  run: |
    cd NAECConnect
    ./gradlew assembleDebug
    
- name: Upload to artifacts
  uses: actions/upload-artifact@v2
  with:
    name: naec-app-debug
    path: app/build/outputs/apk/debug/app-debug.apk
```

## Performance Testing

### Measure Build Time
```bash
./gradlew assembleDebug --profile
```
This generates a build report in `build/reports/profile/`.

### Optimize Build Speed
1. Enable Gradle daemon (already configured)
2. Increase JVM memory
3. Use parallel build: `org.gradle.parallel=true`
4. Enable incremental compilation

## Signing Release APK

### Generate Keystore
```bash
keytool -genkey -v -keystore naec-release.jks -keyalg RSA -keysize 2048 -validity 10000 -alias naec
```

### Sign Release APK
Create `signing.properties`:
```properties
storeFile=path/to/naec-release.jks
storePassword=your_password
keyAlias=naec
keyPassword=your_password
```

Update `app/build.gradle.kts` with signing configuration.

## Next Steps

1. **Test the app**: Install APK on device and test features
2. **Customize**: Modify branding, colors, and content
3. **Deploy**: Use release build for production
4. **Monitor**: Set up crash reporting and analytics

## Project Documentation

For more details, see:
- [README.md](./README.md) - Project overview
- [Android Documentation](https://developer.android.com/)
- [Jetpack Compose Guide](https://developer.android.com/jetpack/compose)
- [Material Design 3](https://m3.material.io/)

## Support

For build issues and questions:
1. Check [troubleshooting](#troubleshooting) section
2. Review Gradle output for specific errors
3. Check Android Studio logcat for runtime issues
4. Consult official documentation

---

**Last Updated**: 2024
**NAEC Connect Version**: 1.0.0
**Build Tool**: Gradle 8.6
**Java**: JDK 17+
**Android SDK**: API 34
