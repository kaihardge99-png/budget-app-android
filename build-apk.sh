#!/bin/bash
# Quick APK build and release script

cd ~/budget-app-android

echo "🔨 Building Budget App APK..."
./gradlew clean assembleRelease

APK_PATH="app/build/outputs/apk/release/app-release-unsigned.apk"

if [ -f "$APK_PATH" ]; then
    echo "✅ APK built successfully!"
    echo ""
    echo "📱 APK Location: $APK_PATH"
    echo ""
    echo "To share the app:"
    echo "1. Copy APK to your computer: scp <path>/app/build/outputs/apk/release/app-release-unsigned.apk"
    echo "2. Email or upload to your phone"
    echo "3. Or run: adb install $APK_PATH (if connected via USB)"
    echo ""
    ls -lh "$APK_PATH"
else
    echo "❌ Build failed. Check the error above."
    exit 1
fi
