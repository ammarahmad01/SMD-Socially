package com.ammar.i221267

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Espresso test cases for critical user workflows in the Social Media App
 * Tests screen navigation and button clicks to ensure reliability
 */
@RunWith(AndroidJUnit4::class)
@LargeTest
class NavigationTest {

    /**
     * Test Rule that launches the MainActivity before each test
     */
    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    /**
     * Test Case 1: Complete User Login Flow
     * Tests the critical workflow from splash screen to home screen
     */
    @Test
    fun testCompleteLoginFlow() {
        // Wait for splash screen to complete and navigate to login
        Thread.sleep(2500) // Wait for splash screen delay (2000ms + buffer)
        
        // Verify we're on the login screen
        onView(withId(R.id.tvAppName))
            .check(matches(isDisplayed()))
            .check(matches(withText("Socially")))
        
        // Verify login button is visible and clickable
        onView(withId(R.id.loginButton))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .check(matches(withText("Log in")))
        
        // Click the login button
        onView(withId(R.id.loginButton))
            .perform(click())
        
        // Verify we've navigated to the home screen
        onView(withId(R.id.main))
            .check(matches(isDisplayed()))
        
        // Verify home screen elements are present
        onView(withId(R.id.camera))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
        
        onView(withId(R.id.home))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
        
        onView(withId(R.id.search))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
        
        onView(withId(R.id.add))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
        
        onView(withId(R.id.love))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
        
        onView(withId(R.id.pro))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
    }

    /**
     * Test Case 2: Bottom Navigation Workflow
     * Tests navigation between different screens using bottom navigation
     */
    @Test
    fun testBottomNavigationWorkflow() {
        // Wait for splash screen and login flow
        Thread.sleep(2500)
        onView(withId(R.id.loginButton)).perform(click())
        
        // Test Search Navigation
        onView(withId(R.id.search))
            .check(matches(isDisplayed()))
            .perform(click())
        
        // Verify we're on search screen
        onView(withId(R.id.main))
            .check(matches(isDisplayed()))
        
        // Verify search screen elements
        onView(withId(R.id.tv_clear))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .check(matches(withText("Clear")))
        
        onView(withId(R.id.tab_top))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .check(matches(withText("Top")))
        
        onView(withId(R.id.tab_accounts))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .check(matches(withText("Accounts")))
        
        // Test search result interaction
        onView(withId(R.id.first))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .perform(click())
        
        // Navigate back to home (using back button)
        onView(withId(R.id.btnBack))
            .check(matches(isDisplayed()))
            .perform(click())
        
        // Test Profile Navigation
        onView(withId(R.id.pro))
            .check(matches(isDisplayed()))
            .perform(click())
        
        // Verify we're on profile screen
        onView(withId(R.id.main))
            .check(matches(isDisplayed()))
        
        // Verify profile screen elements
        onView(withId(R.id.title))
            .check(matches(isDisplayed()))
            .check(matches(withText("Socially")))
        
        onView(withId(R.id.btnLogin))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .check(matches(withText("Log in")))
        
        onView(withId(R.id.tvSwitchAccount))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .check(matches(withText("Switch accounts")))
        
        onView(withId(R.id.tvSignup))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
        
        // Test profile navigation back to login
        onView(withId(R.id.btnLogin))
            .perform(click())
        
        // Verify we're back on login screen
        onView(withId(R.id.tvAppName))
            .check(matches(isDisplayed()))
            .check(matches(withText("Socially")))
    }

    /**
     * Test Case 3: Sign Up Navigation Flow
     * Tests the sign up navigation from login screen
     */
    @Test
    fun testSignUpNavigationFlow() {
        // Wait for splash screen and navigate to login
        Thread.sleep(2500)
        
        // Verify we're on login screen
        onView(withId(R.id.tvAppName))
            .check(matches(isDisplayed()))
        
        // Test sign up navigation
        onView(withId(R.id.signUp))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .perform(click())
        
        // Verify we're on sign up screen
        onView(withId(R.id.main))
            .check(matches(isDisplayed()))
        
        // Navigate back to login
        onView(withId(R.id.btnBack))
            .check(matches(isDisplayed()))
            .perform(click())
        
        // Verify we're back on login screen
        onView(withId(R.id.tvAppName))
            .check(matches(isDisplayed()))
            .check(matches(withText("Socially")))
    }

    /**
     * Test Case 4: Camera Navigation Flow
     * Tests camera button navigation from home screen
     */
    @Test
    fun testCameraNavigationFlow() {
        // Wait for splash screen and login
        Thread.sleep(2500)
        onView(withId(R.id.loginButton)).perform(click())
        
        // Test camera navigation
        onView(withId(R.id.camera))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .perform(click())
        
        // Verify we're on camera screen
        onView(withId(R.id.main))
            .check(matches(isDisplayed()))
        
        // Navigate back to home
        onView(withId(R.id.btnBack))
            .check(matches(isDisplayed()))
            .perform(click())
        
        // Verify we're back on home screen
        onView(withId(R.id.camera))
            .check(matches(isDisplayed()))
    }
}
