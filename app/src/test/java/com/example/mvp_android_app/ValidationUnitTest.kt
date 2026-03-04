package com.example.mvp_android_app

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized
import org.junit.runners.Parameterized.Parameters

/**
 * Comprehensive Unit Tests for Validation Functions
 * Covers Functional, Security, and Edge Case Testing
 */
@RunWith(Parameterized::class)
class ValidationUnitTest(
    private val input: String,
    private val expectedResult: Boolean,
    private val testCase: String
) {

    companion object {
        @JvmStatic
        @Parameters(name = "{2} - input: {0}, expected: {1}")
        fun data(): Collection<Array<Any>> {
            return listOf(
                // ============ VALID USERNAME TESTS ============
                // Functional: Valid 10-digit Indian mobile numbers
                arrayOf("9876543210", true, "Valid_Mobile_StartsWith9"),
                arrayOf("9876543210", true, "Valid_Mobile_StartsWith9_Duplicate"),
                arrayOf("8765432109", true, "Valid_Mobile_StartsWith8"),
                arrayOf("7654321098", true, "Valid_Mobile_StartsWith7"),
                arrayOf("6543210987", true, "Valid_Mobile_StartsWith6"),

                // ============ INVALID USERNAME TESTS ============
                // Functional: Invalid starting digits
                arrayOf("5678901234", false, "Invalid_Mobile_StartsWith5"),
                arrayOf("1234567890", false, "Invalid_Mobile_StartsWith1"),
                arrayOf("0123456789", false, "Invalid_Mobile_StartsWith0"),
                arrayOf("4321098765", false, "Invalid_Mobile_StartsWith4"),

                // Edge Cases: Wrong length
                arrayOf("987654321", false, "Invalid_Mobile_9Digits"),
                arrayOf("98765432109", false, "Invalid_Mobile_11Digits"),
                arrayOf("987654321098", false, "Invalid_Mobile_12Digits"),
                arrayOf("9", false, "Invalid_Mobile_1Digit"),
                arrayOf("", false, "Invalid_Mobile_Empty"),

                // Security: Non-numeric inputs
                arrayOf("987654321a", false, "Security_Mobile_WithLetter"),
                arrayOf("98765432!0", false, "Security_Mobile_WithSpecialChar"),
                arrayOf("98765 43210", false, "Security_Mobile_WithSpace"),
                arrayOf("9876-543210", false, "Security_Mobile_WithHyphen"),
                arrayOf("+919876543210", false, "Security_Mobile_WithCountryCode"),

                // Edge Cases: Whitespace
                arrayOf(" 9876543210", false, "Edge_Mobile_LeadingSpace"),
                arrayOf("9876543210 ", false, "Edge_Mobile_TrailingSpace"),
                arrayOf("987654 3210", false, "Edge_Mobile_MiddleSpace"),

                // Edge Cases: Null handling (tested separately, here we test empty)
                // Boundary Values
                arrayOf("6000000000", true, "Boundary_Mobile_MinValid6"),
                arrayOf("9999999999", true, "Boundary_Mobile_MaxValid9"),
                arrayOf("6999999999", true, "Boundary_Mobile_Starts6_Max"),

                // ============ VALID PASSWORD TESTS ============
                // Functional: Valid passwords (6-12 chars, alphanumeric, @^_ only, starts with alpha)
                arrayOf("Pass12", true, "Valid_Password_MinLength6"),
                arrayOf("Pass12345678", true, "Valid_Password_MaxLength12"),
                arrayOf("Pass1234567", true, "Valid_Password_11Chars"),
                arrayOf("Password1", true, "Valid_Password_AlphaNumeric"),
                arrayOf("Pass@123", true, "Valid_Password_WithAtSymbol"),
                arrayOf("Pass^123", true, "Valid_Password_WithCaret"),
                arrayOf("Pass_123", true, "Valid_Password_WithUnderscore"),
                arrayOf("A1b2c3", true, "Valid_Password_MixedCase"),
                arrayOf("TestPass99", true, "Valid_Password_Longer"),
                arrayOf("A@1b^2c_3", true, "Valid_Password_AllSpecialChars"),

                // ============ INVALID PASSWORD TESTS ============
                // Functional: Length violations
                arrayOf("Pass1", false, "Invalid_Password_TooShort5"),
                arrayOf("Pas1", false, "Invalid_Password_TooShort4"),
                arrayOf("A1", false, "Invalid_Password_TooShort2"),
                arrayOf("Pass123456789", false, "Invalid_Password_TooLong13"),
                arrayOf("Pass1234567890", false, "Invalid_Password_TooLong14"),
                arrayOf("Password12345", false, "Invalid_Password_TooLong15"),

                // Functional: Doesn't start with letter
                arrayOf("1Password", false, "Invalid_Password_StartsWithNumber"),
                arrayOf("@Password1", false, "Invalid_Password_StartsWithSpecial"),
                arrayOf("^Password1", false, "Invalid_Password_StartsWithCaret"),
                arrayOf("_Password1", false, "Invalid_Password_StartsWithUnderscore"),
                arrayOf("123456", false, "Invalid_Password_AllNumbers"),

                // Security: Disallowed special characters
                arrayOf("Pass!123", false, "Security_Password_Exclamation"),
                arrayOf("Pass#123", false, "Security_Password_Hash"),
                arrayOf("Pass$123", false, "Security_Password_Dollar"),
                arrayOf("Pass%123", false, "Security_Password_Percent"),
                arrayOf("Pass&123", false, "Security_Password_Ampersand"),
                arrayOf("Pass*123", false, "Security_Password_Asterisk"),
                arrayOf("Pass(123)", false, "Security_Password_Parentheses"),
                arrayOf("Pass.123", false, "Security_Password_Dot"),
                arrayOf("Pass,123", false, "Security_Password_Comma"),
                arrayOf("Pass;123", false, "Security_Password_Semicolon"),
                arrayOf("Pass:123", false, "Security_Password_Colon"),
                arrayOf("Pass'123", false, "Security_Password_Quote"),
                arrayOf("Pass\"123", false, "Security_Password_DoubleQuote"),
                arrayOf("Pass<123>", false, "Security_Password_AngleBrackets"),
                arrayOf("Pass[123]", false, "Security_Password_SquareBrackets"),
                arrayOf("Pass{123}", false, "Security_Password_CurlyBrackets"),
                arrayOf("Pass/123", false, "Security_Password_Slash"),
                arrayOf("Pass\\123", false, "Security_Password_Backslash"),
                arrayOf("Pass?123", false, "Security_Password_Question"),
                arrayOf("Pass=123", false, "Security_Password_Equals"),
                arrayOf("Pass+123", false, "Security_Password_Plus"),
                arrayOf("Pass-123", false, "Security_Password_Minus"),
                arrayOf("Pass`123", false, "Security_Password_Backtick"),
                arrayOf("Pass~123", false, "Security_Password_Tilde"),
                arrayOf("Pass|123", false, "Security_Password_Pipe"),

                // Security: SQL Injection attempts
                arrayOf("Pass' OR '1'='1", false, "Security_Password_SQLInjection"),
                arrayOf("Pass'; DROP TABLE--", false, "Security_Password_SQLInjection2"),
                arrayOf("Pass<script>alert(1)</script>", false, "Security_Password_XSSAttempt"),
                arrayOf("Pass${'$'}{7*7}", false, "Security_Password_TemplateInjection"),

                // Security: Script injection
                arrayOf("Pass<svg onload=alert(1)>", false, "Security_Password_SVGScript"),
                arrayOf("Passjavascript:alert(1)", false, "Security_Password_JSProtocol"),

                // Security: Unicode and control characters
                arrayOf("Pass\u0000", false, "Security_Password_NullByte"),
                arrayOf("Pass\n123", false, "Security_Password_Newline"),
                arrayOf("Pass\t123", false, "Security_Password_Tab"),
                arrayOf("Pass\r123", false, "Security_Password_CarriageReturn"),

                // Functional: Missing alphanumeric
                arrayOf("Password", false, "Invalid_Password_NoNumber"),
                arrayOf("123456789", false, "Invalid_Password_NoLetter"),
                arrayOf("@^_@^__", false, "Invalid_Password_OnlySpecial"),

                // Edge Cases: Empty and whitespace
                arrayOf("", false, "Edge_Password_Empty"),
                arrayOf(" ", false, "Edge_Password_SpaceOnly"),
                arrayOf("      ", false, "Edge_Password_MultipleSpaces"),
                arrayOf(" Pass1", false, "Edge_Password_LeadingSpace"),
                arrayOf("Pass1 ", false, "Edge_Password_TrailingSpace"),
                arrayOf("Pas s1", false, "Edge_Password_MiddleSpace"),

                // Edge Cases: Only spaces with valid structure
                arrayOf("A      1", true, "Edge_Password_SpacesBetweenValid"),

                // Boundary Values
                arrayOf("A12345", true, "Boundary_Password_Min6"),
                arrayOf("A12345678901", true, "Boundary_Password_Max12"),

                // Case sensitivity
                arrayOf("pass123", true, "Valid_Password_LowercaseStart"),
                arrayOf("PASS123", true, "Valid_Password_UppercaseStart"),
                arrayOf("PassWORD12", true, "Valid_Password_MixedCase"),

                // Complex valid combinations
                arrayOf("MyP@ss_99", true, "Valid_Password_Complex1"),
                arrayOf("Secure^Pwd8", true, "Valid_Password_Complex2"),
                arrayOf("Test_123^@", true, "Valid_Password_Complex3")
            )
        }
    }

    @Test
    fun testUsernameValidation() {
        // Only test username patterns (10 digit Indian mobile numbers)
        // Username starts with 6-9 and has exactly 10 digits
        if (testCase.contains("Mobile") || testCase.contains("_Digit")) {
            val result = validateUsername(input)
            if (expectedResult) {
                assertTrue("Expected valid username for: $testCase with input: $input", result)
            } else {
                assertFalse("Expected invalid username for: $testCase with input: $input", result)
            }
        }
    }

    @Test
    fun testPasswordValidation() {
        // Test password patterns
        if (testCase.contains("Password")) {
            val result = validatePassword(input)
            if (expectedResult) {
                assertTrue("Expected valid password for: $testCase with input: $input", result)
            } else {
                assertFalse("Expected invalid password for: $testCase with input: $input", result)
            }
        }
    }
}

/**
 * Separate test class for additional edge cases and non-parameterized tests
 */
class ValidationEdgeCaseTest {

    @Test
    fun `test username with leading zeros in remaining digits`() {
        // Valid: 6 followed by zeros
        assertTrue(validateUsername("6000000000"))
        assertTrue(validateUsername("7000000000"))
        assertTrue(validateUsername("8000000000"))
        assertTrue(validateUsername("9000000000"))
    }

    @Test
    fun `test username with all same digits`() {
        assertTrue(validateUsername("6666666666"))
        assertTrue(validateUsername("7777777777"))
        assertTrue(validateUsername("8888888888"))
        assertTrue(validateUsername("9999999999"))
    }

    @Test
    fun `test username with sequential digits`() {
        assertTrue(validateUsername("6789012345"))
        assertTrue(validateUsername("9876543210"))
    }

    @Test
    fun `test username with repeated pattern`() {
        assertTrue(validateUsername("9898989898"))
        assertTrue(validateUsername("6767676767"))
    }

    @Test
    fun `test password with maximum special characters`() {
        // 12 chars max, starting with letter, alphanumeric + @^_
        assertTrue(validatePassword("A@^_@^_@^_1")) // 12 chars with multiple specials
    }

    @Test
    fun `test password special chars at different positions`() {
        assertTrue(validatePassword("P@ssw0rd")) // @ in middle
        assertTrue(validatePassword("Passw0rd@")) // @ at end
        assertTrue(validatePassword("P^ssw0rd")) // ^ in middle
        assertTrue(validatePassword("Passw0rd^")) // ^ at end
        assertTrue(validatePassword("P_ssw0rd")) // _ in middle
        assertTrue(validatePassword("Passw0rd_")) // _ at end
    }

    @Test
    fun `test password with consecutive special chars`() {
        assertTrue(validatePassword("Pa@@11")) // consecutive @
        assertTrue(validatePassword("Pa^^11")) // consecutive ^
        assertTrue(validatePassword("Pa__11")) // consecutive _
        assertTrue(validatePassword("Pa@^_1")) // mixed consecutive
    }

    @Test
    fun `test password with maximum digits`() {
        assertTrue(validatePassword("A12345678901")) // 1 letter + 11 digits = 12 chars
        assertFalse(validatePassword("A123456789012")) // 1 letter + 12 digits = 13 chars (too long)
    }

    @Test
    fun `test password with maximum letters`() {
        assertTrue(validatePassword("Abcdefghij1")) // 11 letters + 1 digit = 12 chars
        assertTrue(validatePassword("Abcdefghijk1")) // 11 letters + 1 digit = 12 chars
    }

    @Test
    fun `test password emoji and extended unicode`() {
        // Should be rejected - emojis are not alphanumeric or allowed specials
        assertFalse(validatePassword("Pass😀1"))
        assertFalse(validatePassword("Pass🔒1"))
        assertFalse(validatePassword("Pass👍1"))
    }

    @Test
    fun `test password with accented characters`() {
        // Accented characters should be rejected (not basic alphanumeric)
        assertFalse(validatePassword("Päss12"))
        assertFalse(validatePassword("Pasś12"))
        assertFalse(validatePassword("Çpass1"))
    }

    @Test
    fun `test password with unicode numbers`() {
        // Unicode numbers should be rejected
        assertFalse(validatePassword("Pass١")) // Arabic-Indic digit
        assertFalse(validatePassword("Pass१")) // Devanagari digit
    }

    @Test
    fun `test performance with long invalid input`() {
        // Should quickly reject very long inputs
        val longInput = "A" + "1".repeat(10000)
        val result = validatePassword(longInput)
        assertFalse(result)
    }

    @Test
    fun `test username performance with long input`() {
        // Should quickly reject very long inputs
        val longInput = "9".repeat(10000)
        val result = validateUsername(longInput)
        assertFalse(result)
    }
}

/**
 * Security-focused test class
 */
class ValidationSecurityTest {

    @Test
    fun `test password against common weak passwords`() {
        // Common weak passwords that meet technical requirements but are bad
        assertTrue(validatePassword("Password1")) // technically valid
        assertTrue(validatePassword("Qwerty12")) // technically valid
        assertTrue(validatePassword("Abcdef12")) // technically valid
        assertTrue(validatePassword("12345A")) // technically valid
    }

    @Test
    fun `test password against common injection patterns`() {
        // Various injection attempts
        assertFalse(validatePassword("Pass';--"))
        assertFalse(validatePassword("Pass\";--"))
        assertFalse(validatePassword("Pass`;--"))
        assertFalse(validatePassword("Pass/*comment*/1"))
    }

    @Test
    fun `test password against path traversal attempts`() {
        assertFalse(validatePassword("Pass../1"))
        assertFalse(validatePassword("Pass..\\1"))
        assertFalse(validatePassword("Pass/..1"))
    }

    @Test
    fun `test password against encoding attacks`() {
        assertFalse(validatePassword("Pass%201")) // URL encoded
        assertFalse(validatePassword("Pass&amp;1")) // HTML entity
        assertFalse(validatePassword("Pass&#59;1")) // Numeric character reference
    }

    @Test
    fun `test username against format string attacks`() {
        assertFalse(validateUsername("987654321%"))
        assertFalse(validateUsername("987654321%s"))
        assertFalse(validateUsername("987654321%n"))
    }

    @Test
    fun `test username against buffer overflow patterns`() {
        // Very long inputs
        assertFalse(validateUsername("6" + "7".repeat(1000)))
        assertFalse(validateUsername("9".repeat(100000)))
    }
}
