#!/bin/bash

# Espresso Test Runner Script for Social Media App
# This script runs the comprehensive test suite to ensure app reliability

echo "🧪 Starting Espresso Test Suite for Social Media App"
echo "=================================================="

# Check if device is connected
echo "📱 Checking for connected devices..."
adb devices

# Clean and build the project
echo "🔨 Cleaning and building project..."
./gradlew clean
./gradlew assembleDebug

# Install the app
echo "📦 Installing app on device..."
./gradlew installDebug

# Run the complete test suite
echo "🚀 Running comprehensive test suite..."
echo "   - Navigation Tests"
echo "   - User Interaction Tests"
echo "   - Critical Workflow Tests"
echo ""

./gradlew connectedAndroidTest

# Check test results
if [ $? -eq 0 ]; then
    echo ""
    echo "✅ All tests passed successfully!"
    echo "🎉 App reliability verified - ready for production!"
else
    echo ""
    echo "❌ Some tests failed. Check the test reports for details."
    echo "📊 Test reports available in: app/build/reports/androidTests/"
fi

echo ""
echo "📋 Test Summary:"
echo "   - NavigationTest: 4 test cases"
echo "   - UserInteractionTest: 5 test cases"
echo "   - Total Coverage: 9 comprehensive test cases"
echo ""
echo "🔍 For detailed results, check: app/build/reports/androidTests/"
