# Espresso Test Suite for Social Media App

This directory contains comprehensive Espresso test cases to ensure the reliability of the social media app's critical user workflows.

## Test Files Overview

### 1. NavigationTest.kt
Tests critical navigation workflows:
- **Complete Login Flow**: Tests splash screen → login → home navigation
- **Bottom Navigation Workflow**: Tests navigation between all main screens
- **Sign Up Navigation Flow**: Tests sign up screen navigation
- **Camera Navigation Flow**: Tests camera button functionality

### 2. UserInteractionTest.kt
Tests user interaction reliability:
- **Login Form Interaction**: Tests form fields and submission
- **Bottom Navigation Button Reliability**: Tests all navigation buttons
- **Search Screen Interaction**: Tests search functionality and results
- **Profile Screen Interaction**: Tests profile screen buttons
- **Back Navigation Reliability**: Tests back button functionality

### 3. TestConfiguration.kt
Base configuration class providing:
- Common test setup and teardown
- Helper methods for common operations
- Idling resource management

### 4. TestSuite.kt
Test suite runner that executes all tests in proper order.

## How to Run Tests

### Option 1: Run Individual Test Classes
```bash
# Run navigation tests only
./gradlew connectedAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.ammar.i221267.NavigationTest

# Run user interaction tests only
./gradlew connectedAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.ammar.i221267.UserInteractionTest
```

### Option 2: Run All Tests
```bash
# Run complete test suite
./gradlew connectedAndroidTest
```

### Option 3: Run from Android Studio
1. Right-click on the test file
2. Select "Run 'NavigationTest'" or "Run 'UserInteractionTest'"
3. Or right-click on TestSuite.kt and select "Run 'TestSuite'"

## Test Coverage

### Critical User Workflows Tested:
✅ **Splash Screen Navigation**
- Automatic navigation to login screen
- Proper timing and display

✅ **Login Flow**
- Username and password field interaction
- Login button functionality
- Navigation to home screen

✅ **Bottom Navigation**
- All 5 navigation buttons (Home, Search, Add, Notifications, Profile)
- Proper screen transitions
- Button state verification

✅ **Search Functionality**
- Search screen display
- Tab navigation (Top, Accounts, Tags, Places)
- Search result interactions
- Clear button functionality

✅ **Profile Management**
- Profile screen display
- Login button navigation
- Switch accounts functionality
- Sign up navigation

✅ **Camera Integration**
- Camera button navigation
- Proper screen transitions

✅ **Back Navigation**
- Back button functionality across all screens
- Proper navigation stack management

## Test Assertions

Each test includes comprehensive assertions:
- **Visibility Checks**: Ensures UI elements are displayed
- **Clickability Checks**: Verifies interactive elements are clickable
- **Text Verification**: Confirms correct text content
- **Navigation Verification**: Ensures proper screen transitions
- **State Verification**: Checks button and field states

## Expected Test Results

All tests should pass with the following results:
- ✅ NavigationTest: 4 test cases
- ✅ UserInteractionTest: 5 test cases
- ✅ Total: 9 comprehensive test cases
- ✅ Coverage: All critical user workflows

## Troubleshooting

### Common Issues:
1. **Timing Issues**: Tests include proper wait times for splash screen
2. **Element Not Found**: All element IDs are verified and exist
3. **Navigation Failures**: Tests verify proper activity transitions

### Debug Tips:
- Run tests on a physical device for best results
- Ensure app is properly built before running tests
- Check that all activities are declared in AndroidManifest.xml
- Verify all layout files are properly structured

## Test Maintenance

When adding new features:
1. Add corresponding test cases to appropriate test files
2. Update this README with new test coverage
3. Ensure new tests follow the same pattern as existing tests
4. Run the complete test suite to verify no regressions
