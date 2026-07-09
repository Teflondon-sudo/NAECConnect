# NAEC Connect - Enterprise Mobile Application

## Overview
NAEC Connect is a secure, professional enterprise-grade mobile application designed for the Nigeria Atomic Energy Commission. It provides a digital workplace and collaboration platform for scientists, engineers, researchers, administrators, executives, and government officials.

## Project Structure

```
NAECConnect/
├── app/                                    # Main application module
│   ├── src/
│   │   ├── main/
│   │   │   ├── kotlin/com/naec/connect/
│   │   │   │   ├── MainActivity.kt         # Main entry point
│   │   │   │   ├── NAECConnectApplication.kt
│   │   │   │   ├── ui/
│   │   │   │   │   ├── screens/           # Feature screens
│   │   │   │   │   ├── components/        # Reusable UI components
│   │   │   │   │   └── theme/             # Material Design 3 theme
│   │   │   │   ├── viewmodels/            # MVVM ViewModels
│   │   │   │   ├── data/                  # Data models & repositories
│   │   │   │   └── navigation/            # Navigation setup
│   │   │   ├── AndroidManifest.xml
│   │   │   └── res/                       # Resources
│   │   └── test/
│   └── build.gradle.kts
├── gradle/
│   └── wrapper/                           # Gradle wrapper
├── build.gradle.kts                       # Root build config
├── settings.gradle.kts
└── gradle.properties

```

## Features

### Authentication & Security
- Email/Password Login
- Biometric Authentication (Fingerprint/Face ID)
- Two-Factor Authentication
- OTP Verification
- Session Management

### Core Modules
- **Home Dashboard** - Personalized workspace with quick actions
- **Messages** - Enterprise chat similar to Microsoft Teams
- **Projects** - Kanban board, task lists, and progress tracking
- **Notifications** - Grouped alerts and announcements
- **Profile** - Professional profile management

### Design System
- Material Design 3 implementation
- Deep Navy Blue (#0A2540) primary color
- Premium card-based UI
- Enterprise-grade typography
- Professional iconography
- Smooth animations

### Architecture
- **MVVM Pattern** - Clean separation of concerns
- **Hilt Dependency Injection** - Modern DI framework
- **Jetpack Compose** - Declarative UI
- **StateFlow** - Reactive state management
- **Material Design 3** - Modern design system

## Build Instructions

### Prerequisites
- JDK 17 or higher
- Gradle 8.6
- Android SDK (API 34)
- Minimum SDK: API 24

### Build Debug APK
```bash
cd NAECConnect
./gradlew assembleDebug
```

The debug APK will be generated at:
```
app/build/outputs/apk/debug/app-debug.apk
```

### Build Release APK
```bash
./gradlew assembleRelease
```

### Clean Build
```bash
./gradlew clean assembleDebug
```

## Dependencies

### Core Android
- AndroidX Core KTX
- Jetpack Compose
- Material Design 3
- Lifecycle Management

### Networking
- Retrofit 2
- OkHttp
- Kotlinx Serialization

### Database
- Room Database
- DataStore Preferences

### Dependency Injection
- Hilt Android

### Navigation
- Jetpack Navigation Compose

### UI Components
- Lottie Animations
- Material Design Icons

### Security
- AndroidX Biometric
- Encrypted Local Storage

### Additional
- QR Code Scanning
- Camera Integration

## Color Palette

| Color | Hex | Usage |
|-------|-----|-------|
| Deep Navy Blue | #0A2540 | Primary |
| Atomic Blue | #0066CC | Secondary |
| Energy Cyan | #00BCD4 | Accent |
| Emerald Green | #16A34A | Success |
| Amber | #F59E0B | Warning |
| Crimson Red | #DC2626 | Error |
| Background | #F5F7FA | Light Background |
| Card White | #FFFFFF | Surfaces |

## Typography

| Style | Size | Weight | Usage |
|-------|------|--------|-------|
| Large Title | 32sp | Bold | Page headers |
| Heading | 26sp | Bold | Section headers |
| Subheading | 22sp | Bold | Subsection headers |
| Body | 16sp | Normal | Content text |
| Caption | 13sp | Normal | Secondary text |

## Installation on Device

### Via APK File
1. Download the APK from `app/build/outputs/apk/debug/app-debug.apk`
2. Transfer to your Android device
3. Open file manager and tap the APK
4. Grant installation permissions
5. Tap "Install"

### Via Android Studio
1. Open project in Android Studio
2. Connect Android device via USB
3. Click "Run" or press Shift+F10
4. Select target device

## Development Guidelines

### Code Style
- Follow Kotlin style guide
- Use meaningful variable names
- Write self-documenting code
- Add comments for complex logic

### Component Structure
- Create reusable Compose functions
- Keep screen size <= 500 lines
- Separate UI logic from business logic
- Use MVVM pattern consistently

### State Management
- Use StateFlow for reactive updates
- Implement proper state handling
- Avoid mutable state in Composables
- Use ViewModel for screen state

## Security Considerations

- All network traffic uses HTTPS
- Biometric data is handled by Android OS
- Local data is encrypted
- Session tokens are managed securely
- API keys are not hardcoded
- Regular security audits recommended

## Performance Optimization

- Lazy loading of images
- Offline mode support
- Background synchronization
- Minimal battery usage
- Fast app startup time

## Future Enhancements

- Voice messaging and video calls
- Advanced document management
- AI assistant integration
- Real-time collaboration tools
- Advanced analytics
- Offline-first synchronization

## Support & Maintenance

For issues and feature requests, contact the development team.

## License

© 2024 Nigeria Atomic Energy Commission. All rights reserved.
