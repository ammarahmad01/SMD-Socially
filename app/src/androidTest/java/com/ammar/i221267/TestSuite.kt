package com.ammar.i221267

import org.junit.runner.RunWith
import org.junit.runners.Suite

/**
 * Test Suite for Social Media App
 * Runs all Espresso tests in a specific order to ensure reliability
 */
@RunWith(Suite::class)
@Suite.SuiteClasses(
    NavigationTest::class,
    UserInteractionTest::class
)
class TestSuite {
    // This class remains empty, it is used only as a holder for the above annotations
}
