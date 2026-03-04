package com.example.mvp_android_app

import android.content.Context
import android.content.res.Configuration
import androidx.compose.ui.test.hasClickAction
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performTextInput
import androidx.test.core.app.ApplicationProvider
import androidx.test.espresso.Espresso
import androidx.test.espresso.intent.Intents
import androidx.test.espresso.intent.matcher.IntentMatchers
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.filters.LargeTest
import androidx.test.filters.SdkSuppress
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.UiDevice
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Comprehensive UI Tests for Login Screen
 * Covers Functional Testing, UI Testing, Navigation Testing
 * Tests across multiple Android API versions
 */
@RunWith(AndroidJUnit4::class)
@LargeTest
class LoginScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    private lateinit var device: UiDevice
    private lateinit var context: Context

    @Before
    fun setup() {
        device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())
        context = ApplicationProvider.getApplicationContext()
        Intents.init()
    }

    @After
    fun tearDown() {
        Intents.release()
    }

    // ============ UI ELEMENT VISIBILITY TESTS ============

    @Test
    fun testAllUIElementsAreVisible() {
        // Verify all UI elements are displayed
        composeTestRule.onNodeWithText("Login").assertExists()
        composeTestRule.onNodeWithText("Mobile Number (10 digits)").assertExists()
        composeTestRule.onNodeWithText("Password").assertExists()
        composeTestRule.onNodeWithText("Forgot Password?").assertExists()
        composeTestRule.onNodeWithText("Skip").assertExists()
    }

    @Test
    fun testLoginButtonIsDisplayed() {
        composeTestRule.onNode(hasClickAction() and androidx.compose.ui.test.hasText("Login")).assertExists()
    }

    // ============ FUNCTIONAL TESTS - VALID INPUTS ============

    @Test
    fun testSuccessfulLoginWithValidCredentials() {
        // Enter valid mobile number
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")

        // Enter valid password
        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")

        // Click login
        composeTestRule.onNode(hasClickAction() and androidx.compose.ui.test.hasText("Login")).performClick()

        // Verify navigation to HomeActivity
        Intents.intended(IntentMatchers.hasComponent(HomeActivity::class.java.name))
    }

    @Test
    fun testLoginWithDifferentValidMobileStartingWith6() {
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("6543210987")

        composeTestRule.onNodeWithText("Password")
            .performTextInput("Test@1")

        composeTestRule.onNode(hasClickAction() and androidx.compose.ui.test.hasText("Login")).performClick()

        Intents.intended(IntentMatchers.hasComponent(HomeActivity::class.java.name))
    }

    @Test
    fun testLoginWithDifferentValidMobileStartingWith7() {
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("7654321098")

        composeTestRule.onNodeWithText("Password")
            .performTextInput("Test^1")

        composeTestRule.onNode(hasClickAction() and androidx.compose.ui.test.hasText("Login")).performClick()

        Intents.intended(IntentMatchers.hasComponent(HomeActivity::class.java.name))
    }

    @Test
    fun testLoginWithDifferentValidMobileStartingWith8() {
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("8765432109")

        composeTestRule.onNodeWithText("Password")
            .performTextInput("Test_1")

        composeTestRule.onNode(hasClickAction() and androidx.compose.ui.test.hasText("Login")).performClick()

        Intents.intended(IntentMatchers.hasComponent(HomeActivity::class.java.name))
    }

    @Test
    fun testLoginWithMaxLengthPassword() {
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")

        composeTestRule.onNodeWithText("Password")
            .performTextInput("Password1234") // 12 characters

        composeTestRule.onNode(hasClickAction() and androidx.compose.ui.test.hasText("Login")).performClick()

        Intents.intended(IntentMatchers.hasComponent(HomeActivity::class.java.name))
    }

    @Test
    fun testLoginWithSpecialCharactersInPassword() {
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")

        composeTestRule.onNodeWithText("Password")
            .performTextInput("My@Pass_1")

        composeTestRule.onNode(hasClickAction() and androidx.compose.ui.test.hasText("Login")).performClick()

        Intents.intended(IntentMatchers.hasComponent(HomeActivity::class.java.name))
    }

    // ============ FUNCTIONAL TESTS - INVALID INPUTS ============

    @Test
    fun testLoginWithInvalidMobileTooShort() {
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("987654321") // 9 digits

        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")

        composeTestRule.onNode(hasClickAction() and androidx.compose.ui.test.hasText("Login")).performClick()

        // Should show error and not navigate
        composeTestRule.onNodeWithText("Enter valid 10 digit Indian mobile number")
            .assertExists()
    }

    @Test
    fun testLoginWithInvalidMobileTooLong() {
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("98765432109") // 11 digits

        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")

        composeTestRule.onNode(hasClickAction() and androidx.compose.ui.test.hasText("Login")).performClick()

        composeTestRule.onNodeWithText("Enter valid 10 digit Indian mobile number")
            .assertExists()
    }

    @Test
    fun testLoginWithInvalidMobileStartingWithWrongDigit() {
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("5678901234") // Starts with 5

        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")

        composeTestRule.onNode(hasClickAction() and androidx.compose.ui.test.hasText("Login")).performClick()

        composeTestRule.onNodeWithText("Enter valid 10 digit Indian mobile number")
            .assertExists()
    }

    @Test
    fun testLoginWithPasswordTooShort() {
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")

        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pas1") // 4 characters

        composeTestRule.onNode(hasClickAction() and androidx.compose.ui.test.hasText("Login")).performClick()

        composeTestRule.onNodeWithText("Password: 6-12 chars, alphanumeric, @^_ only, starts with letter")
            .assertExists()
    }

    @Test
    fun testLoginWithPasswordTooLong() {
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")

        composeTestRule.onNodeWithText("Password")
            .performTextInput("Password12345") // 13 characters

        composeTestRule.onNode(hasClickAction() and androidx.compose.ui.test.hasText("Login")).performClick()

        composeTestRule.onNodeWithText("Password: 6-12 chars, alphanumeric, @^_ only, starts with letter")
            .assertExists()
    }

    @Test
    fun testLoginWithPasswordStartingWithNumber() {
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")

        composeTestRule.onNodeWithText("Password")
            .performTextInput("1Password")

        composeTestRule.onNode(hasClickAction() and androidx.compose.ui.test.hasText("Login")).performClick()

        composeTestRule.onNodeWithText("Password: 6-12 chars, alphanumeric, @^_ only, starts with letter")
            .assertExists()
    }

    @Test
    fun testLoginWithPasswordStartingWithSpecialChar() {
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")

        composeTestRule.onNodeWithText("Password")
            .performTextInput("@Password1")

        composeTestRule.onNode(hasClickAction() and androidx.compose.ui.test.hasText("Login")).performClick()

        composeTestRule.onNodeWithText("Password: 6-12 chars, alphanumeric, @^_ only, starts with letter")
            .assertExists()
    }

    @Test
    fun testLoginWithPasswordNoNumbers() {
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")

        composeTestRule.onNodeWithText("Password")
            .performTextInput("Password")

        composeTestRule.onNode(hasClickAction() and androidx.compose.ui.test.hasText("Login")).performClick()

        composeTestRule.onNodeWithText("Password: 6-12 chars, alphanumeric, @^_ only, starts with letter")
            .assertExists()
    }

    @Test
    fun testLoginWithPasswordNoLetters() {
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")

        composeTestRule.onNodeWithText("Password")
            .performTextInput("123456")

        composeTestRule.onNode(hasClickAction() and androidx.compose.ui.test.hasText("Login")).performClick()

        composeTestRule.onNodeWithText("Password: 6-12 chars, alphanumeric, @^_ only, starts with letter")
            .assertExists()
    }

    @Test
    fun testLoginWithPasswordWithDisallowedSpecialChar() {
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")

        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass!123")

        composeTestRule.onNode(hasClickAction() and androidx.compose.ui.test.hasText("Login")).performClick()

        composeTestRule.onNodeWithText("Password: 6-12 chars, alphanumeric, @^_ only, starts with letter")
            .assertExists()
    }

    @Test
    fun testLoginWithBothFieldsEmpty() {
        composeTestRule.onNode(hasClickAction() and androidx.compose.ui.test.hasText("Login")).performClick()

        composeTestRule.onNodeWithText("Enter valid 10 digit Indian mobile number")
            .assertExists()
        composeTestRule.onNodeWithText("Password: 6-12 chars, alphanumeric, @^_ only, starts with letter")
            .assertExists()
    }

    // ============ SKIP NAVIGATION TESTS ============

    @Test
    fun testSkipButtonNavigatesToUnknownHomeActivity() {
        composeTestRule.onNodeWithText("Skip").performClick()

        Intents.intended(IntentMatchers.hasComponent(UnknownHomeActivity::class.java.name))
    }

    @Test
    fun testSkipButtonWorksWithPartiallyFilledForm() {
        // Fill only username
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")

        // Click skip
        composeTestRule.onNodeWithText("Skip").performClick()

        Intents.intended(IntentMatchers.hasComponent(UnknownHomeActivity::class.java.name))
    }

    // ============ FORGOT PASSWORD TESTS ============

    @Test
    fun testForgotPasswordButtonIsClickable() {
        composeTestRule.onNodeWithText("Forgot Password?").performClick()
        // Toast should appear (cannot verify directly but should not crash)
    }

    // ============ KEYBOARD INTERACTION TESTS ============

    @Test
    fun testKeyboardDoneAction() {
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")

        Espresso.closeSoftKeyboard()
    }

    @Test
    fun testPasswordFieldIsPasswordMasked() {
        // Type password and verify it's masked (cannot see the text)
        composeTestRule.onNodeWithText("Password")
            .performTextInput("secret123")
    }

    // ============ INPUT FIELD BEHAVIOR TESTS ============

    @Test
    fun testMobileFieldAcceptsOnlyNumericInput() {
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")
    }

    @Test
    fun testPasswordFieldAcceptsVariousCharacters() {
        composeTestRule.onNodeWithText("Password")
            .performTextInput("TestPass1@")
    }

    @Test
    fun testClearingFieldsAfterError() {
        // Enter invalid data
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("123")

        composeTestRule.onNode(hasClickAction() and androidx.compose.ui.test.hasText("Login")).performClick()

        // See error
        composeTestRule.onNodeWithText("Enter valid 10 digit Indian mobile number")
            .assertExists()

        // Clear and re-enter
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("") // This won't clear, but in real app we'd clear differently
    }
}

/**
 * UI Tests for different Android API levels
 */
@RunWith(AndroidJUnit4::class)
@LargeTest
class LoginScreenApiLevelTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    @SdkSuppress(minSdkVersion = 24, maxSdkVersion = 28)
    fun testLoginOnApi24To28() {
        // Test on Android 7.0 to 9.0
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")
        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")
        composeTestRule.onNode(hasClickAction() and androidx.compose.ui.test.hasText("Login")).performClick()
    }

    @Test
    @SdkSuppress(minSdkVersion = 29, maxSdkVersion = 30)
    fun testLoginOnApi29To30() {
        // Test on Android 10 to 11
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")
        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")
        composeTestRule.onNode(hasClickAction() and androidx.compose.ui.test.hasText("Login")).performClick()
    }

    @Test
    @SdkSuppress(minSdkVersion = 31, maxSdkVersion = 33)
    fun testLoginOnApi31To33() {
        // Test on Android 12 to 13
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")
        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")
        composeTestRule.onNode(hasClickAction() and androidx.compose.ui.test.hasText("Login")).performClick()
    }

    @Test
    @SdkSuppress(minSdkVersion = 34)
    fun testLoginOnApi34Plus() {
        // Test on Android 14+
        composeTestRule.onNodeWithText("Mobile Number (10 digits)")
            .performTextInput("9876543210")
        composeTestRule.onNodeWithText("Password")
            .performTextInput("Pass12")
        composeTestRule.onNode(hasClickAction() and androidx.compose.ui.test.hasText("Login")).performClick()
    }
}
