#!/bin/bash

# Build script for NAEC Connect APK

echo "Building NAEC Connect Debug APK..."
echo ""

# Change to project directory
cd "$(dirname "$0")"

# Clean previous builds
echo "Cleaning previous builds..."
./gradlew clean

# Build debug APK
echo "Building debug APK..."
./gradlew assembleDebug

if [ $? -eq 0 ]; then
    echo ""
    echo "============================================"
    echo "BUILD SUCCESSFUL!"
    echo "============================================"
    echo ""
    echo "Debug APK generated at:"
    echo "$(pwd)/app/build/outputs/apk/debug/app-debug.apk"
    echo ""
    echo "To install on device:"
    echo "  1. Connect Android device via USB"
    echo "  2. Enable USB Debugging on the device"
    echo "  3. Run: adb install app/build/outputs/apk/debug/app-debug.apk"
    echo ""
else
    echo ""
    echo "============================================"
    echo "BUILD FAILED!"
    echo "============================================"
    echo "Check the error messages above."
    echo ""
fi
