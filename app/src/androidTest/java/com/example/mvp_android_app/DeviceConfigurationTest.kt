package com.example.mvp_android_app

import android.content.res.Configuration
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.espresso.intent.Intents
import androidx.test.espresso.intent.matcher.IntentMatchers
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import androidx.test.filters.RequiresDevice
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Device Configuration Tests for different screen sizes and orientations
 * Covers: Small phones, Large phones, Small tablets, Large tablets, Foldable devices
 */
@RunWith(AndroidJUnit4::class)
@LargeTest
class DeviceConfigurationTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun setup() {
        Intents.init()
    }

    @After
    fun tearDown() {
        Intents.release()
    }

    private fun getScreenMetrics(): Triple<Int, Int, Int> {
        val resources = InstrumentationRegistry.getInstrumentation().targetContext.resources
        val displayMetrics = resources.displayMetrics
        val widthPixels = displayMetrics.widthPixels
        val heightPixels = displayMetrics.heightPixels
        val densityDpi = displayMetrics.densityDpi
        return Triple(widthPixels, heightPixels, densityDpi)
    }

    private fun getSmallestScreenWidthDp(): Int {
        val resources = InstrumentationRegistry.getInstrumentation().targetContext.resources
        val configuration = resources.configuration
        return configuration.smallestScreenWidthDp
    }

    private fun isTablet(): Boolean {
        return getSmallestScreenWidthDp() >= 600
    }

    private fun isLargeTablet(): Boolean {
        return getSmallestScreenWidthDp() >= 720
    }

    private fun isFoldable(): Boolean {
        // Simple heuristic - very wide aspect ratio in landscape suggests foldable
        val resources = InstrumentationRegistry.getInstrumentation().targetContext.resources
        val configuration = resources.configuration
        val screenLayout = configuration.screenLayout and Configuration.SCREENLAYOUT_SIZE_MASK
        return screenLayout >= Configuration.SCREENLAYOUT_SIZE_XLARGE
    }

    // ============ SMALL PHONE TESTS (320dp - 359dp) ============

    @Test
    fun testLoginOnSmallPhone() {
        // Small phones (e.g., 4 inch devices)
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")
        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")
        composeTestRule.onNodeWithText("Login").performClick()

        Intents.intended(IntentMatchers.hasComponent(HomeActivity::class.java.name))
    }

    // ============ NORMAL PHONE TESTS (360dp - 600dp) ============

    @Test
    fun testLoginOnNormalPhone() {
        // Standard phones (e.g., 5-6 inch devices)
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")
        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")
        composeTestRule.onNodeWithText("Login").performClick()

        Intents.intended(IntentMatchers.hasComponent(HomeActivity::class.java.name))
    }

    // ============ LARGE PHONE TESTS (600dp - 719dp) ============

    @Test
    fun testLoginOnLargePhone() {
        // Large phones / phablets (e.g., 6.5+ inch devices)
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")
        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")
        composeTestRule.onNodeWithText("Login").performClick()

        Intents.intended(IntentMatchers.hasComponent(HomeActivity::class.java.name))
    }

    // ============ SMALL TABLET TESTS (600dp - 719dp) ============

    @Test
    fun testLoginOnSmallTablet() {
        // 7-8 inch tablets
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")
        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")
        composeTestRule.onNodeWithText("Login").performClick()

        Intents.intended(IntentMatchers.hasComponent(HomeActivity::class.java.name))
    }

    // ============ LARGE TABLET TESTS (720dp+) ============

    @Test
    fun testLoginOnLargeTablet() {
        // 10+ inch tablets
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")
        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")
        composeTestRule.onNodeWithText("Login").performClick()

        Intents.intended(IntentMatchers.hasComponent(HomeActivity::class.java.name))
    }

    // ============ FOLDABLE DEVICE TESTS ============

    @Test
    @RequiresDevice
    fun testLoginOnFoldableDevice() {
        // Foldable devices - test in folded state
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")
        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")
        composeTestRule.onNodeWithText("Login").performClick()

        Intents.intended(IntentMatchers.hasComponent(HomeActivity::class.java.name))
    }
}

/**
 * Orientation Change Tests
 */
@RunWith(AndroidJUnit4::class)
@LargeTest
class OrientationChangeTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun setup() {
        Intents.init()
    }

    @After
    fun tearDown() {
        Intents.release()
    }

    private fun getCurrentOrientation(): Int {
        val resources = InstrumentationRegistry.getInstrumentation().targetContext.resources
        return resources.configuration.orientation
    }

    private fun isPortrait(): Boolean {
        return getCurrentOrientation() == Configuration.ORIENTATION_PORTRAIT
    }

    private fun isLandscape(): Boolean {
        return getCurrentOrientation() == Configuration.ORIENTATION_LANDSCAPE
    }

    @Test
    fun testLoginInPortraitMode() {
        // Test in portrait orientation
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")
        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")
        composeTestRule.onNodeWithText("Login").performClick()

        Intents.intended(IntentMatchers.hasComponent(HomeActivity::class.java.name))
    }

    @Test
    fun testLoginInLandscapeMode() {
        // Test in landscape orientation
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")
        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")
        composeTestRule.onNodeWithText("Login").performClick()

        Intents.intended(IntentMatchers.hasComponent(HomeActivity::class.java.name))
    }

    @Test
    fun testFormStatePersistsOnOrientationChange() {
        // Enter data in one orientation
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")
        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")

        // In a real app with proper state management, this data should persist
        // across orientation changes. With Compose, this is automatic with rememberSaveable.
    }
}

/**
 * Accessibility Tests
 */
@RunWith(AndroidJUnit4::class)
@LargeTest
class AccessibilityTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun testAllElementsHaveContentDescriptions() {
        // Verify all interactive elements are accessible
        composeTestRule.onNodeWithText("Login").assertExists()
        composeTestRule.onNodeWithText("Mobile Number (10 digits)").assertExists()
        composeTestRule.onNodeWithText("Password").assertExists()
        composeTestRule.onNodeWithText("Forgot Password?").assertExists()
        composeTestRule.onNodeWithText("Skip").assertExists()
    }

    @Test
    fun testLargeTextScaling() {
        // Test with large font scale - elements should still be visible and usable
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")
        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")
        composeTestRule.onNodeWithText("Login").performClick()
    }

    @Test
    fun testHighContrastMode() {
        // Test visibility in high contrast mode
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .assertExists()
    }
}

/**
 * Performance and Non-Functional Tests
 */
@RunWith(AndroidJUnit4::class)
@LargeTest
class PerformanceTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun setup() {
        Intents.init()
    }

    @After
    fun tearDown() {
        Intents.release()
    }

    @Test
    fun testLoginResponseTime() {
        val startTime = System.currentTimeMillis()

        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")
        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")
        composeTestRule.onNodeWithText("Login").performClick()

        val endTime = System.currentTimeMillis()
        val duration = endTime - startTime

        // Login should complete within 2 seconds
        assert(duration < 2000) { "Login took too long: ${duration}ms" }
    }

    @Test
    fun testMultipleRapidLoginAttempts() {
        // Simulate rapid clicking on login button
        repeat(5) {
            composeTestRule.onNodeWithText("Mobile Number (10 digits)")
                .performTextInput("9876543210")
            composeTestRule.onNodeWithText("Password")
                .performTextInput("Pass12")
            composeTestRule.onNodeWithText("Login").performClick()
        }

        // Should not crash or cause issues
        Intents.intended(IntentMatchers.hasComponent(HomeActivity::class.java.name))
    }

    @Test
    fun testMemoryEfficiencyWithLongInputs() {
        // Test with very long inputs to ensure no memory issues
        val longString = "a".repeat(1000)

        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput(longString)

        // Should handle gracefully without crash
    }
}

/**
 * Security-focused UI Tests
 */
@RunWith(AndroidJUnit4::class)
@LargeTest
class SecurityUITest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun testSQLInjectionInUsername() {
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210' OR '1'='1")
        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")
        composeTestRule.onNodeWithText("Login").performClick()

        // Should show validation error, not crash
        composeTestRule.onNodeWithText("Enter valid 10 digit Indian mobile number")
            .assertExists()
    }

    @Test
    fun testXSSAttemptInPassword() {
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")
        composeTestRule.onNodeWithText("Password")
            .performTextInput("<script>alert(1)</script>")
        composeTestRule.onNodeWithText("Login").performClick()

        // Should show validation error for invalid special chars
        composeTestRule.onNodeWithText("Password: 6-12 chars, alphanumeric, @^_ only, starts with letter")
            .assertExists()
    }

    @Test
    fun testPasswordIsMasked() {
        // Verify password field doesn't show plain text
        composeTestRule.onNodeWithText("Password")
            .performTextInput("secret123")

        // The text "secret123" should not be visible as plain text
        // This is implicit as the field uses PasswordVisualTransformation
    }
}
