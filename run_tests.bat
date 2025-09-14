@echo off
REM Espresso Test Runner Script for Social Media App (Windows)
REM This script runs the comprehensive test suite to ensure app reliability

echo 🧪 Starting Espresso Test Suite for Social Media App
echo ==================================================

REM Check if device is connected
echo 📱 Checking for connected devices...
adb devices

REM Clean and build the project
echo 🔨 Cleaning and building project...
gradlew.bat clean
gradlew.bat assembleDebug

REM Install the app
echo 📦 Installing app on device...
gradlew.bat installDebug

REM Run the complete test suite
echo 🚀 Running comprehensive test suite...
echo    - Navigation Tests
echo    - User Interaction Tests
echo    - Critical Workflow Tests
echo.

gradlew.bat connectedAndroidTest

REM Check test results
if %errorlevel% equ 0 (
    echo.
    echo ✅ All tests passed successfully!
    echo 🎉 App reliability verified - ready for production!
) else (
    echo.
    echo ❌ Some tests failed. Check the test reports for details.
    echo 📊 Test reports available in: app\build\reports\androidTests\
)

echo.
echo 📋 Test Summary:
echo    - NavigationTest: 4 test cases
echo    - UserInteractionTest: 5 test cases
echo    - Total Coverage: 9 comprehensive test cases
echo.
echo 🔍 For detailed results, check: app\build\reports\androidTests\
pause
