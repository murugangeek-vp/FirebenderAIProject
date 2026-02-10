package com.example.mvp_android_app

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.mvp_android_app.ui.theme.MVP_Android_AppTheme
import java.util.regex.Pattern

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MVP_Android_AppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LoginScreen(
                        modifier = Modifier.padding(innerPadding),
                        onLoginSuccess = { navigateToHomeActivity() },
                        onSkip = { navigateToUnknownHomeActivity() },
                        onForgotPassword = { showForgotPasswordMessage() }
                    )
                }
            }
        }
    }

    private fun navigateToHomeActivity() {
        val intent = Intent(this, HomeActivity::class.java)
        startActivity(intent)
    }

    private fun navigateToUnknownHomeActivity() {
        val intent = Intent(this, UnknownHomeActivity::class.java)
        startActivity(intent)
    }

    private fun showForgotPasswordMessage() {
        Toast.makeText(this, "Forgot Password clicked. Please contact support.", Toast.LENGTH_LONG).show()
    }
}

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    onLoginSuccess: () -> Unit,
    onSkip: () -> Unit,
    onForgotPassword: () -> Unit
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var usernameError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Login",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        // Username field (10 digit Indian mobile number)
        OutlinedTextField(
            value = username,
            onValueChange = {
                username = it
                usernameError = null
            },
            label = { Text("Mobile Number (10 digits)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            isError = usernameError != null,
            supportingText = {
                if (usernameError != null) {
                    Text(text = usernameError!!, color = MaterialTheme.colorScheme.error)
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Password field
        OutlinedTextField(
            value = password,
            onValueChange = {
                password = it
                passwordError = null
            },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            isError = passwordError != null,
            supportingText = {
                if (passwordError != null) {
                    Text(text = passwordError!!, color = MaterialTheme.colorScheme.error)
                }
            },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Forgot Password button
        TextButton(
            onClick = onForgotPassword,
            modifier = Modifier.align(Alignment.End)
        ) {
            Text("Forgot Password?")
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Login Button
        Button(
            onClick = {
                val isUsernameValid = validateUsername(username)
                val isPasswordValid = validatePassword(password)

                usernameError = if (isUsernameValid) null else "Enter valid 10 digit Indian mobile number"
                passwordError = if (isPasswordValid) null else "Password: 6-12 chars, alphanumeric, @^_ only, starts with letter"

                if (isUsernameValid && isPasswordValid) {
                    onLoginSuccess()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Login")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Skip Button
        TextButton(
            onClick = onSkip,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Skip")
        }
    }
}

/**
 * Validates username as 10 digit Indian mobile number
 * Indian mobile numbers: 10 digits, starting with 6, 7, 8, or 9
 */
fun validateUsername(username: String): Boolean {
    val indianMobilePattern = "^[6-9]\\d{9}$"
    return Pattern.matches(indianMobilePattern, username)
}

/**
 * Validates password with the following rules:
 * - Alphanumeric (letters and numbers)
 * - 6 to 12 characters only
 * - Only @^_ special characters allowed
 * - First character must be alphabetic (a-z, A-Z)
 */
fun validatePassword(password: String): Boolean {
    // Password must be 6-12 characters
    if (password.length !in 6..12) {
        return false
    }

    // First character must be alphabetic
    if (password.isEmpty() || !password[0].isLetter()) {
        return false
    }

    // Check each character is alphanumeric or one of the allowed special chars
    val allowedSpecialChars = setOf('@', '^', '_')
    for (char in password) {
        if (!char.isLetterOrDigit() && char !in allowedSpecialChars) {
            return false
        }
    }

    // Must contain at least one letter and one number (alphanumeric requirement)
    var hasLetter = false
    var hasDigit = false
    for (char in password) {
        if (char.isLetter()) hasLetter = true
        if (char.isDigit()) hasDigit = true
    }

    return hasLetter && hasDigit
}
