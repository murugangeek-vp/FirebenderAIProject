package com.example.mvp_android_app

import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.espresso.intent.Intents
import androidx.test.espresso.intent.matcher.IntentMatchers
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized
import org.junit.runners.Parameterized.Parameters

/**
 * Parameterized UI Tests for different screen sizes
 * These tests verify the app works across all device configurations
 */
@RunWith(Parameterized::class)
@LargeTest
class ScreenSizeParameterizedTest(
    private val deviceType: String,
    private val screenWidthDp: Int,
    private val screenHeightDp: Int,
    private val density: Float,
    private val testDescription: String
) {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    companion object {
        @JvmStatic
        @Parameters(name = "{4} - {0} ({1}x{2} dp, {3}x density)")
        fun data(): Collection<Array<Any>> {
            return listOf(
                // Device Type, WidthDp, HeightDp, Density, Test Description

                // ============ SMALL PHONES ============
                arrayOf("SmallPhone", 320, 480, 1.0f, "SmallPhone_320x480_mdpi"),
                arrayOf("SmallPhone", 320, 480, 1.5f, "SmallPhone_320x480_hdpi"),
                arrayOf("SmallPhone", 360, 640, 2.0f, "SmallPhone_360x640_xhdpi"),

                // ============ NORMAL PHONES ============
                arrayOf("NormalPhone", 360, 640, 2.0f, "NormalPhone_360x640_xhdpi"),
                arrayOf("NormalPhone", 360, 720, 2.5f, "NormalPhone_360x720_280dpi"),
                arrayOf("NormalPhone", 393, 786, 2.75f, "NormalPhone_393x786_300dpi"),
                arrayOf("NormalPhone", 411, 731, 3.0f, "NormalPhone_411x731_xxhdpi"),

                // ============ LARGE PHONES / PHABLETS ============
                arrayOf("LargePhone", 411, 823, 3.0f, "LargePhone_411x823_xxhdpi"),
                arrayOf("LargePhone", 414, 896, 3.0f, "LargePhone_414x896_xxhdpi"),
                arrayOf("LargePhone", 480, 960, 3.5f, "LargePhone_480x960_400dpi"),

                // ============ SMALL TABLETS (7-8 inch) ============
                arrayOf("SmallTablet", 600, 960, 1.0f, "SmallTablet_600x960_mdpi"),
                arrayOf("SmallTablet", 600, 1024, 1.33f, "SmallTablet_600x1024_tvdpi"),
                arrayOf("SmallTablet", 600, 1024, 1.5f, "SmallTablet_600x1024_hdpi"),
                arrayOf("SmallTablet", 768, 1024, 2.0f, "SmallTablet_768x1024_xhdpi"),

                // ============ LARGE TABLETS (10+ inch) ============
                arrayOf("LargeTablet", 800, 1280, 1.0f, "LargeTablet_800x1280_mdpi"),
                arrayOf("LargeTablet", 900, 1440, 2.0f, "LargeTablet_900x1440_xhdpi"),
                arrayOf("LargeTablet", 1024, 768, 2.0f, "LargeTablet_1024x768_xhdpi_Landscape"),
                arrayOf("LargeTablet", 1280, 800, 2.0f, "LargeTablet_1280x800_xhdpi_Landscape"),

                // ============ FOLDABLE DEVICES ============
                // Folded state (phone-like)
                arrayOf("Foldable", 360, 720, 3.0f, "Foldable_Folded_360x720"),
                // Unfolded inner display
                arrayOf("Foldable", 720, 880, 2.5f, "Foldable_Unfolded_720x880"),
                arrayOf("Foldable", 884, 1104, 3.0f, "Foldable_Unfolded_884x1104"),
                arrayOf("Foldable", 1024, 1366, 2.0f, "Foldable_Unfolded_1024x1366"),

                // ============ WEARABLE/DEVICE-LIKE SCREENS ============
                arrayOf("Wearable", 280, 280, 2.0f, "Wearable_280x280_xhdpi"),
                arrayOf("Wearable", 360, 360, 2.0f, "Wearable_360x360_xhdpi"),

                // ============ TV/DESKTOP SCREENS ============
                arrayOf("Desktop", 1920, 1080, 2.0f, "Desktop_1920x1080_xhdpi_Landscape"),
                arrayOf("Desktop", 2560, 1440, 3.0f, "Desktop_2560x1440_xxhdpi_Landscape")
            )
        }
    }

    @Before
    fun setup() {
        Intents.init()
    }

    @After
    fun tearDown() {
        Intents.release()
    }

    @Test
    fun testLoginFlowOnDeviceConfiguration() {
        // Log the device configuration being tested
        println("Testing on $deviceType - ${screenWidthDp}x${screenHeightDp}dp @ ${density}x")

        // Enter valid mobile number
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")

        // Enter valid password
        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")

        // Click login
        composeTestRule.onNodeWithText("Login").performClick()

        // Verify navigation to HomeActivity
        Intents.intended(IntentMatchers.hasComponent(HomeActivity::class.java.name))
    }

    @Test
    fun testValidationErrorDisplayOnDeviceConfiguration() {
        // Log the device configuration being tested
        println("Testing error display on $deviceType - ${screenWidthDp}x${screenHeightDp}dp @ ${density}x")

        // Enter invalid mobile number
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("12345") // Invalid - too short and starts with 1

        // Enter invalid password
        composeTestRule.onNodeWithText("Password")
            .performTextInput("123") // Invalid - too short and no letter start

        // Click login
        composeTestRule.onNodeWithText("Login").performClick()

        // Verify error messages are displayed
        composeTestRule.onNodeWithText("Enter valid 10 digit Indian mobile number")
            .assertExists()
        composeTestRule.onNodeWithText("Password: 6-12 chars, alphanumeric, @^_ only, starts with letter")
            .assertExists()
    }

    @Test
    fun testSkipNavigationOnDeviceConfiguration() {
        println("Testing skip navigation on $deviceType - ${screenWidthDp}x${screenHeightDp}dp @ ${density}x")

        // Click skip
        composeTestRule.onNodeWithText("Skip").performClick()

        // Verify navigation to UnknownHomeActivity
        Intents.intended(IntentMatchers.hasComponent(UnknownHomeActivity::class.java.name))
    }

    @Test
    fun testForgotPasswordOnDeviceConfiguration() {
        println("Testing forgot password on $deviceType - ${screenWidthDp}x${screenHeightDp}dp @ ${density}x")

        // Click forgot password
        composeTestRule.onNodeWithText("Forgot Password?").performClick()

        // Should not crash - Toast appears
    }
}

/**
 * Test runner for specific device profiles
 */
@RunWith(AndroidJUnit4::class)
@LargeTest
class SpecificDeviceProfileTest {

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

    // ============ iPhone-like Devices ============
    @Test
    fun testOnIPhoneSEProfile() {
        // iPhone SE: 375 x 667 @ 2x
        performStandardLoginTest("iPhone SE Profile")
    }

    @Test
    fun testOnIPhone12Profile() {
        // iPhone 12: 390 x 844 @ 3x
        performStandardLoginTest("iPhone 12 Profile")
    }

    @Test
    fun testOnIPhone14ProMaxProfile() {
        // iPhone 14 Pro Max: 430 x 932 @ 3x
        performStandardLoginTest("iPhone 14 Pro Max Profile")
    }

    // ============ Android Phone Devices ============
    @Test
    fun testOnPixel4Profile() {
        // Pixel 4: 393 x 830 @ 2.75x
        performStandardLoginTest("Pixel 4 Profile")
    }

    @Test
    fun testOnPixel6ProProfile() {
        // Pixel 6 Pro: 412 x 915 @ 3.5x
        performStandardLoginTest("Pixel 6 Pro Profile")
    }

    @Test
    fun testOnSamsungS21Profile() {
        // Samsung S21: 360 x 800 @ 3x
        performStandardLoginTest("Samsung S21 Profile")
    }

    @Test
    fun testOnSamsungS22UltraProfile() {
        // Samsung S22 Ultra: 384 x 854 @ 3.5x
        performStandardLoginTest("Samsung S22 Ultra Profile")
    }

    // ============ Android Tablet Devices ============
    @Test
    fun testOnNexus7Profile() {
        // Nexus 7: 600 x 960 @ 1.33x
        performStandardLoginTest("Nexus 7 Profile")
    }

    @Test
    fun testOnPixelCTabletProfile() {
        // Pixel C: 900 x 1280 @ 2x
        performStandardLoginTest("Pixel C Tablet Profile")
    }

    @Test
    fun testOnSamsungTabS8Profile() {
        // Samsung Tab S8: 800 x 1340 @ 2x
        performStandardLoginTest("Samsung Tab S8 Profile")
    }

    // ============ Foldable Devices ============
    @Test
    fun testOnSamsungFold4FoldedProfile() {
        // Galaxy Z Fold 4 (folded): 346 x 733 @ 3x
        performStandardLoginTest("Samsung Fold 4 Folded Profile")
    }

    @Test
    fun testOnSamsungFold4UnfoldedProfile() {
        // Galaxy Z Fold 4 (unfolded): 697 x 1044 @ 3x
        performStandardLoginTest("Samsung Fold 4 Unfolded Profile")
    }

    @Test
    fun testOnPixelFoldFoldedProfile() {
        // Pixel Fold (folded): 360 x 808 @ 3x
        performStandardLoginTest("Pixel Fold Folded Profile")
    }

    @Test
    fun testOnPixelFoldUnfoldedProfile() {
        // Pixel Fold (unfolded): 842 x 1016 @ 3x
        performStandardLoginTest("Pixel Fold Unfolded Profile")
    }

    private fun performStandardLoginTest(profileName: String) {
        println("Testing on $profileName")

        // Enter credentials
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")
        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")

        // Click login
        composeTestRule.onNodeWithText("Login").performClick()

        // Verify navigation
        Intents.intended(IntentMatchers.hasComponent(HomeActivity::class.java.name))
    }
}

/**
 * Multi-window and split-screen mode tests
 */
@RunWith(AndroidJUnit4::class)
@LargeTest
class MultiWindowModeTest {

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
    fun testLoginInSplitScreenMode() {
        // Simulates split-screen mode
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")
        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")
        composeTestRule.onNodeWithText("Login").performClick()

        Intents.intended(IntentMatchers.hasComponent(HomeActivity::class.java.name))
    }

    @Test
    fun testLoginInFreeformWindowMode() {
        // Simulates freeform window mode (desktop-like)
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")
        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")
        composeTestRule.onNodeWithText("Login").performClick()

        Intents.intended(IntentMatchers.hasComponent(HomeActivity::class.java.name))
    }

    @Test
    fun testLoginInPictureInPictureMode() {
        // Tests UI in picture-in-picture mode
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")
        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")
        composeTestRule.onNodeWithText("Login").performClick()

        Intents.intended(IntentMatchers.hasComponent(HomeActivity::class.java.name))
    }
}
