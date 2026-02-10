package com.example.mvp_android_app

import android.content.res.Configuration
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.UiDevice
import java.io.File

/**
 * Utility class for test operations
 */
object TestUtils {

    /**
     * Get detailed device information for logging
     */
    fun getDeviceInfo(): String {
        val resources = InstrumentationRegistry.getInstrumentation().targetContext.resources
        val displayMetrics = resources.displayMetrics
        val configuration = resources.configuration

        val widthPixels = displayMetrics.widthPixels
        val heightPixels = displayMetrics.heightPixels
        val densityDpi = displayMetrics.densityDpi
        val density = displayMetrics.density

        val smallestScreenWidthDp = configuration.smallestScreenWidthDp
        val screenWidthDp = (widthPixels / density).toInt()
        val screenHeightDp = (heightPixels / density).toInt()

        val orientation = when (configuration.orientation) {
            Configuration.ORIENTATION_PORTRAIT -> "Portrait"
            Configuration.ORIENTATION_LANDSCAPE -> "Landscape"
            else -> "Undefined"
        }

        return buildString {
            appendLine("=== Device Information ===")
            appendLine("Screen Resolution: ${widthPixels}x${heightPixels} pixels")
            appendLine("Screen Size: ${screenWidthDp}x${screenHeightDp} dp")
            appendLine("Smallest Screen Width: ${smallestScreenWidthDp}dp")
            appendLine("Density DPI: $densityDpi")
            appendLine("Density Factor: ${density}x")
            appendLine("Orientation: $orientation")
            appendLine("Screen Layout Size: ${getScreenLayoutSize(configuration)}")
            appendLine("=========================")
        }
    }

    /**
     * Get screen layout size description
     */
    private fun getScreenLayoutSize(configuration: Configuration): String {
        val screenLayoutSize = configuration.screenLayout and Configuration.SCREENLAYOUT_SIZE_MASK
        return when (screenLayoutSize) {
            Configuration.SCREENLAYOUT_SIZE_SMALL -> "Small"
            Configuration.SCREENLAYOUT_SIZE_NORMAL -> "Normal"
            Configuration.SCREENLAYOUT_SIZE_LARGE -> "Large"
            Configuration.SCREENLAYOUT_SIZE_XLARGE -> "X-Large"
            else -> "Undefined"
        }
    }

    /**
     * Check if running on a tablet
     */
    fun isTablet(): Boolean {
        val resources = InstrumentationRegistry.getInstrumentation().targetContext.resources
        val configuration = resources.configuration
        return configuration.smallestScreenWidthDp >= 600
    }

    /**
     * Check if running on a large tablet
     */
    fun isLargeTablet(): Boolean {
        val resources = InstrumentationRegistry.getInstrumentation().targetContext.resources
        val configuration = resources.configuration
        return configuration.smallestScreenWidthDp >= 720
    }

    /**
     * Check if device is in landscape mode
     */
    fun isLandscape(): Boolean {
        val resources = InstrumentationRegistry.getInstrumentation().targetContext.resources
        return resources.configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
    }

    /**
     * Get device type category
     */
    fun getDeviceType(): DeviceType {
        val resources = InstrumentationRegistry.getInstrumentation().targetContext.resources
        val configuration = resources.configuration
        val smallestScreenWidthDp = configuration.smallestScreenWidthDp

        return when {
            smallestScreenWidthDp >= 960 -> DeviceType.LARGE_TABLET
            smallestScreenWidthDp >= 720 -> DeviceType.TABLET
            smallestScreenWidthDp >= 600 -> DeviceType.SMALL_TABLET
            smallestScreenWidthDp >= 480 -> DeviceType.LARGE_PHONE
            else -> DeviceType.PHONE
        }
    }

    /**
     * Take a screenshot and save to test outputs
     */
    fun takeScreenshot(name: String) {
        val device = androidx.test.uiautomator.UiDevice.getInstance(
            InstrumentationRegistry.getInstrumentation()
        )
        val screenshotDir = File(
            InstrumentationRegistry.getInstrumentation().targetContext.getExternalFilesDir(null),
            "screenshots"
        )
        screenshotDir.mkdirs()
        device.takeScreenshot(File(screenshotDir, "$name.png"))
    }

    /**
     * Wait for idle with timeout
     */
    fun waitForIdle(timeoutMs: Long = 10000) {
        androidx.test.uiautomator.UiDevice.getInstance(
            InstrumentationRegistry.getInstrumentation()
        ).waitForIdle(timeoutMs)
    }

    /**
     * Check if foldable device
     */
    fun isFoldable(): Boolean {
        val resources = InstrumentationRegistry.getInstrumentation().targetContext.resources
        val configuration = resources.configuration
        val screenLayout = configuration.screenLayout and Configuration.SCREENLAYOUT_SIZE_MASK
        return screenLayout >= Configuration.SCREENLAYOUT_SIZE_LARGE &&
                configuration.smallestScreenWidthDp >= 600 &&
                configuration.smallestScreenWidthDp < 960
    }

    /**
     * Device type categories
     */
    enum class DeviceType {
        PHONE,
        LARGE_PHONE,
        SMALL_TABLET,
        TABLET,
        LARGE_TABLET
    }
}

/**
 * Extension function to log device info before test
 */
fun logDeviceInfo() {
    println(TestUtils.getDeviceInfo())
}

/**
 * Retry block with exponential backoff
 */
inline fun retry(maxAttempts: Int = 3, block: (attempt: Int) -> Unit) {
    var lastException: Exception? = null
    for (attempt in 1..maxAttempts) {
        try {
            block(attempt)
            return
        } catch (e: Exception) {
            lastException = e
            if (attempt < maxAttempts) {
                Thread.sleep(500L * attempt) // Exponential backoff
            }
        }
    }
    throw lastException ?: RuntimeException("Retry failed after $maxAttempts attempts")
}

/**
 * Measure execution time of a block
 */
inline fun measureTime(name: String = "Operation", block: () -> Unit): Long {
    val startTime = System.currentTimeMillis()
    block()
    val endTime = System.currentTimeMillis()
    val duration = endTime - startTime
    println("$name took ${duration}ms")
    return duration
}
