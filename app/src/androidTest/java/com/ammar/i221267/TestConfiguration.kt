package com.ammar.i221267

import androidx.test.espresso.Espresso
import androidx.test.espresso.IdlingRegistry
import androidx.test.espresso.IdlingResource
import androidx.test.ext.junit.rules.ActivityScenarioRule
import org.junit.After
import org.junit.Before
import org.junit.Rule

/**
 * Base test configuration for Espresso tests
 * Provides common setup and teardown for all test classes
 */
abstract class TestConfiguration {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    private var idlingResource: IdlingResource? = null

    @Before
    fun setUp() {
        // Register any idling resources if needed
        // This helps Espresso wait for async operations
    }

    @After
    fun tearDown() {
        // Unregister idling resources
        idlingResource?.let { IdlingRegistry.getInstance().unregister(it) }
        
        // Clear any pending actions
        Espresso.closeSoftKeyboard()
    }

    /**
     * Helper method to wait for splash screen completion
     * Adjusts timing based on splash screen duration
     */
    protected fun waitForSplashScreen() {
        Thread.sleep(2500) // 2000ms splash + 500ms buffer
    }

    /**
     * Helper method to perform login navigation
     * Navigates from splash screen to home screen
     */
    protected fun performLogin() {
        waitForSplashScreen()
        // Login button click will be handled by individual tests
    }
}
