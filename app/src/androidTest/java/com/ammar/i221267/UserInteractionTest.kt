package com.ammar.i221267

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.Espresso.pressBack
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
 * Espresso test cases for user interaction reliability
 * Tests button clicks, form interactions, and UI responsiveness
 */
@RunWith(AndroidJUnit4::class)
@LargeTest
class UserInteractionTest {

    /**
     * Test Rule that launches the MainActivity before each test
     */
    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    /**
     * Test Case 1: Login Form Interaction and Validation
     * Tests user input fields and form submission
     */
    @Test
    fun testLoginFormInteraction() {
        // Wait for splash screen to complete
        Thread.sleep(2500)
        
        // Verify login screen is displayed
        onView(withId(R.id.tvAppName))
            .check(matches(isDisplayed()))
            .check(matches(withText("Socially")))
        
        // Test username field interaction
        onView(withId(R.id.username))
            .check(matches(isDisplayed()))
            .check(matches(isEnabled()))
            .check(matches(withText("asad_khasanov"))) // Verify pre-filled text
        
        // Test password field interaction
        onView(withId(R.id.etPassword))
            .check(matches(isDisplayed()))
            .check(matches(isEnabled()))
            .check(matches(withHint("Password")))
        
        // Test forgot password link
        onView(withId(R.id.tvForgotPassword))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .check(matches(withText("Forgot password?")))
        
        // Test login button interaction
        onView(withId(R.id.loginButton))
            .check(matches(isDisplayed()))
            .check(matches(isEnabled()))
            .check(matches(isClickable()))
            .check(matches(withText("Log in")))
            .perform(click())
        
        // Verify successful navigation to home screen
        onView(withId(R.id.main))
            .check(matches(isDisplayed()))
        
        // Verify home screen title
        onView(withText("Socially"))
            .check(matches(isDisplayed()))
    }

    /**
     * Test Case 2: Bottom Navigation Button Reliability
     * Tests all bottom navigation buttons for proper functionality
     */
    @Test
    fun testBottomNavigationButtonReliability() {
        // Navigate to home screen
        Thread.sleep(2500)
        onView(withId(R.id.loginButton)).perform(click())
        
        // Test Home button (should stay on current screen)
        onView(withId(R.id.home))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .perform(click())
        
        // Verify we're still on home screen
        onView(withId(R.id.camera))
            .check(matches(isDisplayed()))
        
        // Test Search button navigation
        onView(withId(R.id.search))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .perform(click())
        
        // Verify search screen elements
        onView(withId(R.id.tv_clear))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
        
        onView(withId(R.id.tab_top))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
        
        // Test tab switching functionality
        onView(withId(R.id.tab_accounts))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .perform(click())
        
        onView(withId(R.id.tab_tags))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .perform(click())
        
        onView(withId(R.id.tab_places))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .perform(click())
        
        // Navigate back to home
        pressBack()
        
        // Test Add button navigation
        onView(withId(R.id.add))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .perform(click())
        
        // Verify upload screen
        onView(withId(R.id.main))
            .check(matches(isDisplayed()))
        
        // Navigate back to home
        pressBack()
        
        // Test Love/Notifications button navigation
        onView(withId(R.id.love))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .perform(click())
        
        // Verify notifications screen
        onView(withId(R.id.main))
            .check(matches(isDisplayed()))
        
        // Navigate back to home
        pressBack()
        
        // Test Profile button navigation
        onView(withId(R.id.pro))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .perform(click())
        
        // Verify profile screen
        onView(withId(R.id.title))
            .check(matches(isDisplayed()))
            .check(matches(withText("Socially")))
    }

    /**
     * Test Case 3: Search Screen Interaction Reliability
     * Tests search functionality and result interactions
     */
    @Test
    fun testSearchScreenInteractionReliability() {
        // Navigate to search screen
        Thread.sleep(2500)
        onView(withId(R.id.loginButton)).perform(click())
        onView(withId(R.id.search)).perform(click())
        
        // Test search bar interaction
        onView(withId(R.id.tv_clear))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .check(matches(withText("Clear")))
            .perform(click())
        
        // Test search result interactions
        onView(withId(R.id.first))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .perform(click())
        
        // Verify navigation to other profile
        onView(withId(R.id.main))
            .check(matches(isDisplayed()))
        
        // Navigate back to search
        pressBack()
        
        // Test second search result
        onView(withId(R.id.second))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .perform(click())
        
        // Navigate back to search
        pressBack()
        
        // Test third search result
        onView(withId(R.id.third))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .perform(click())
        
        // Navigate back to search
        pressBack()
        
        // Test fourth search result
        onView(withId(R.id.fourth))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .perform(click())
        
        // Navigate back to search
        pressBack()
        
        // Test fifth search result
        onView(withId(R.id.fifth))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .perform(click())
        
        // Navigate back to search
        pressBack()
        
        // Test sixth search result
        onView(withId(R.id.six))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .perform(click())
    }

    /**
     * Test Case 4: Profile Screen Interaction Reliability
     * Tests profile screen buttons and navigation
     */
    @Test
    fun testProfileScreenInteractionReliability() {
        // Navigate to profile screen
        Thread.sleep(2500)
        onView(withId(R.id.loginButton)).perform(click())
        onView(withId(R.id.pro)).perform(click())
        
        // Test profile screen elements
        onView(withId(R.id.title))
            .check(matches(isDisplayed()))
            .check(matches(withText("Socially")))
        
        onView(withId(R.id.imgProfile))
            .check(matches(isDisplayed()))
        
        onView(withId(R.id.tvUsername))
            .check(matches(isDisplayed()))
            .check(matches(withText("jacob_w")))
        
        // Test login button interaction
        onView(withId(R.id.btnLogin))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .check(matches(withText("Log in")))
            .perform(click())
        
        // Verify navigation to login screen
        onView(withId(R.id.tvAppName))
            .check(matches(isDisplayed()))
            .check(matches(withText("Socially")))
        
        // Navigate back to profile
        onView(withId(R.id.loginButton)).perform(click())
        onView(withId(R.id.pro)).perform(click())
        
        // Test switch accounts interaction
        onView(withId(R.id.tvSwitchAccount))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .check(matches(withText("Switch accounts")))
            .perform(click())
        
        // Verify navigation to login screen
        onView(withId(R.id.tvAppName))
            .check(matches(isDisplayed()))
        
        // Navigate back to profile
        onView(withId(R.id.loginButton)).perform(click())
        onView(withId(R.id.pro)).perform(click())
        
        // Test sign up interaction
        onView(withId(R.id.tvSignup))
            .check(matches(isDisplayed()))
            .check(matches(isClickable()))
            .perform(click())
        
        // Verify navigation to sign up screen
        onView(withId(R.id.main))
            .check(matches(isDisplayed()))
    }

    /**
     * Test Case 5: Back Navigation Reliability
     * Tests back button functionality across different screens
     */
    @Test
    fun testBackNavigationReliability() {
        // Navigate through multiple screens and test back navigation
        Thread.sleep(2500)
        onView(withId(R.id.loginButton)).perform(click())
        
        // Test back navigation from search
        onView(withId(R.id.search)).perform(click())
        pressBack()
        onView(withId(R.id.camera)).check(matches(isDisplayed())) // Back to home
        
        // Test back navigation from add/upload
        onView(withId(R.id.add)).perform(click())
        pressBack()
        onView(withId(R.id.camera)).check(matches(isDisplayed())) // Back to home
        
        // Test back navigation from notifications
        onView(withId(R.id.love)).perform(click())
        pressBack()
        onView(withId(R.id.camera)).check(matches(isDisplayed())) // Back to home
        
        // Test back navigation from profile
        onView(withId(R.id.pro)).perform(click())
        pressBack()
        onView(withId(R.id.camera)).check(matches(isDisplayed())) // Back to home
        
        // Test back navigation from camera
        onView(withId(R.id.camera)).perform(click())
        pressBack()
        onView(withId(R.id.camera)).check(matches(isDisplayed())) // Back to home
    }
}
