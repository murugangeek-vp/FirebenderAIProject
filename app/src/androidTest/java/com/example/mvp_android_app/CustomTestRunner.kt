package com.example.mvp_android_app

import android.app.Application
import android.content.Context
import android.os.Bundle
import android.os.StrictMode
import androidx.test.runner.AndroidJUnitRunner

/**
 * Custom test runner for comprehensive testing setup
 * Handles performance monitoring, strict mode, and test initialization
 */
class CustomTestRunner : AndroidJUnitRunner() {

    override fun onCreate(arguments: Bundle?) {
        // Enable strict mode for catching performance issues during tests
        StrictMode.setThreadPolicy(
            StrictMode.ThreadPolicy.Builder()
                .detectAll()
                .penaltyLog()
                .build()
        )

        StrictMode.setVmPolicy(
            StrictMode.VmPolicy.Builder()
                .detectAll()
                .penaltyLog()
                .build()
        )

        super.onCreate(arguments)
    }

    override fun newApplication(cl: ClassLoader?, className: String?, context: Context?): Application {
        return super.newApplication(cl, TestApplication::class.java.name, context)
    }

    override fun finish(resultCode: Int, results: Bundle?) {
        // Cleanup and reporting
        super.finish(resultCode, results)
    }
}

/**
 * Test Application class for test environment setup
 */
class TestApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // Initialize test-specific configurations
    }
}
