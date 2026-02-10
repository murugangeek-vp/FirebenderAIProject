# Comprehensive Testing Guide

This document outlines the complete testing strategy for the MVP Android App, covering unit tests, UI tests, and device configuration tests.

## Test Categories

### 1. Unit Tests (`src/test/`)

Located in: `app/src/test/java/com/example/mvp_android_app/`

#### ValidationUnitTest.kt
**Parameterized tests** covering:
- **Valid Username Tests**: 10-digit Indian mobile numbers starting with 6, 7, 8, 9
- **Invalid Username Tests**: Wrong starting digits, wrong length, non-numeric input
- **Security Username Tests**: SQL injection attempts, special characters, spaces
- **Valid Password Tests**: 6-12 chars, alphanumeric, @^_ special chars allowed, starts with letter
- **Invalid Password Tests**: Length violations, wrong starting char, disallowed special chars
- **Security Password Tests**: Script injection, format string attacks, path traversal, encoding attacks

#### ValidationEdgeCaseTest.kt
Non-parameterized edge case tests:
- Leading zeros
- All same digits
- Sequential digits
- Unicode and control characters
- Performance with long inputs
- Password with accented characters

#### ValidationSecurityTest.kt
Security-focused tests:
- Common weak passwords
- SQL injection patterns
- XSS attempts
- Buffer overflow patterns

**Run Unit Tests:**
```bash
./gradlew test
```

### 2. UI Tests (`src/androidTest/`)

Located in: `app/src/androidTest/java/com/example/mvp_android_app/`

#### LoginScreenTest.kt
Core functional UI tests:
- UI element visibility
- Valid input scenarios (different mobile starting digits)
- Invalid input scenarios (wrong length, wrong format)
- Error message display
- Skip navigation
- Forgot password functionality
- Keyboard interactions

#### LoginScreenApiLevelTest.kt
Android API level specific tests:
- API 24-28 (Android 7.0 - 9.0)
- API 29-30 (Android 10 - 11)
- API 31-33 (Android 12 - 13)
- API 34+ (Android 14+)

#### DeviceConfigurationTest.kt
Device-specific tests:
- Small phones (320dp - 359dp)
- Normal phones (360dp - 600dp)
- Large phones (600dp - 719dp)
- Small tablets (600dp - 719dp)
- Large tablets (720dp+)
- Foldable devices

#### ScreenSizeParameterizedTest.kt
**Parameterized tests** for 25+ device configurations:
- Various screen resolutions and densities
- Specific device profiles (iPhone, Pixel, Samsung)
- Multi-window and split-screen modes

#### OrientationChangeTest.kt
Orientation handling:
- Portrait mode
- Landscape mode
- State persistence across rotation

#### AccessibilityTest.kt
Accessibility compliance:
- Content descriptions
- Large text scaling
- High contrast mode

#### PerformanceTest.kt
Non-functional requirements:
- Response time (< 2 seconds)
- Multiple rapid login attempts
- Memory efficiency

#### SecurityUITest.kt
Security at UI layer:
- SQL injection in fields
- XSS attempts
- Password masking

**Run UI Tests:**
```bash
# All UI tests on connected device
./gradlew connectedAndroidTest

# Specific test class
./gradlew connectedAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.example.mvp_android_app.LoginScreenTest
```

### 3. Managed Device Tests

Configured in `build.gradle.kts`:
- `smallPhone`: Pixel 2 (API 33)
- `normalPhone`: Pixel 6 (API 33)
- `largePhone`: Pixel 6 Pro (API 33)
- `smallTablet`: Nexus 7 (API 30)
- `largeTablet`: Pixel C (API 30)
- `foldable`: Pixel Fold (API 34)

**Run on Managed Devices:**
```bash
# All managed devices
./gradlew allDevicesCheck

# Specific device
./gradlew deviceSmallPhoneCheck
./gradlew deviceNormalPhoneCheck
./gradlew deviceLargePhoneCheck
./gradlew deviceSmallTabletCheck
./gradlew deviceLargeTabletCheck
./gradlew deviceFoldableCheck
```

## Test Execution Matrix

| Device Type | Screen Size | API Level | Test Class |
|------------|-------------|-----------|------------|
| Small Phone | 320-360dp | 24-34 | ScreenSizeParameterizedTest, DeviceConfigurationTest |
| Normal Phone | 360-480dp | 24-34 | ScreenSizeParameterizedTest, DeviceConfigurationTest |
| Large Phone | 480-600dp | 24-34 | ScreenSizeParameterizedTest, DeviceConfigurationTest |
| Small Tablet | 600-720dp | 24-34 | ScreenSizeParameterizedTest, DeviceConfigurationTest |
| Large Tablet | 720dp+ | 24-34 | ScreenSizeParameterizedTest, DeviceConfigurationTest |
| Foldable | Variable | 30-34 | ScreenSizeParameterizedTest, DeviceConfigurationTest |

## Running Tests with Different Configurations

### 1. Run All Tests
```bash
./gradlew clean test connectedAndroidTest
```

### 2. Run Only Unit Tests
```bash
./gradlew test
```

### 3. Run Tests with Coverage
```bash
./gradlew testDebugUnitTestCoverage
```

### 4. Run Tests on Specific Device Profile
```bash
# Small phone
./gradlew deviceSmallPhoneDebugAndroidTest

# Large tablet
./gradlew deviceLargeTabletDebugAndroidTest

# Foldable
./gradlew deviceFoldableDebugAndroidTest
```

### 5. Run with Test Orchestrator (for isolation)
```bash
./gradlew connectedAndroidTest -Pandroid.testoptions.manageddevices.emulator.gpu=swiftshader_indirect
```

## Firebase Test Lab Integration

Create `app/firebase-test-lab.yml` for cloud testing:

```yaml
test_lab:
  devices:
    # Physical devices
    - model: redfin  # Pixel 5
      version: 30
      locale: en
      orientation: portrait
    - model: panther # Pixel 7
      version: 33
      locale: en
    - model: tangorpro # Pixel Tablet
      version: 33
      locale: en
    - model: felix # Pixel Fold
      version: 34
      locale: en

    # Virtual devices
    - model: SmallPhone
      version: 30
      locale: en
    - model: MediumPhone
      version: 33
      locale: en
    - model: LargePhone
      version: 33
      locale: en
    - model: SmallTablet
      version: 30
      locale: en
    - model: LargeTablet
      version: 33
      locale: en

  test_targets:
    - package com.example.mvp_android_app
```

**Run Firebase Test Lab:**
```bash
gcloud firebase test android run \
  --type instrumentation \
  --app app/build/outputs/apk/debug/app-debug.apk \
  --test app/build/outputs/apk/androidTest/debug/app-debug-androidTest.apk \
  --device model=redfin,version=30,locale=en,orientation=portrait \
  --device model=panther,version=33,locale=en,orientation=portrait
```

## Test Validation Summary

### Functional Testing
- ✅ Username validation (10-digit Indian mobile)
- ✅ Password validation (6-12 chars, alphanumeric, @^_ only)
- ✅ Login button functionality
- ✅ Skip button functionality
- ✅ Forgot password functionality
- ✅ Navigation to HomeActivity
- ✅ Navigation to UnknownHomeActivity

### Non-Functional Testing
- ✅ Performance (< 2 second response)
- ✅ Memory efficiency
- ✅ Rapid click handling
- ✅ Screen rotation handling

### Security Testing
- ✅ SQL injection prevention
- ✅ XSS prevention
- ✅ Input validation
- ✅ Password masking

### UI/UX Testing
- ✅ Multiple screen sizes (320dp - 2560dp)
- ✅ Multiple densities (mdpi to xxxhdpi)
- ✅ Multiple orientations
- ✅ Accessibility compliance

## Coverage Report

Generate coverage report:
```bash
./gradlew testDebugUnitTestCoverage
```

Reports available at:
- Unit tests: `app/build/reports/tests/testDebugUnitTest/index.html`
- Coverage: `app/build/reports/jacoco/testDebugUnitTestCoverage/html/index.html`

## Continuous Integration

### GitHub Actions Example
```yaml
name: Android CI

on: [push, pull_request]

jobs:
  test:
    runs-on: macos-latest
    strategy:
      matrix:
        api-level: [24, 28, 30, 33, 34]
        device: [pixel2, pixel6, nexus7, pixel_c]

    steps:
      - uses: actions/checkout@v3

      - name: Set up JDK
        uses: actions/setup-java@v3
        with:
          java-version: '17'
          distribution: 'temurin'

      - name: Grant execute permission for gradlew
        run: chmod +x gradlew

      - name: Unit tests
        run: ./gradlew test

      - name: UI tests on emulator
        uses: reactivecircus/android-emulator-runner@v2
        with:
          api-level: ${{ matrix.api-level }}
          device: ${{ matrix.device }}
          script: ./gradlew connectedAndroidTest
```

## Troubleshooting

### Tests failing on specific devices
1. Check device configuration in `build.gradle.kts`
2. Verify API level compatibility
3. Check screen density settings

### Screenshot tests failing
1. Verify screenshot permissions
2. Check external storage is available
3. Review pixel differences tolerance

### Flaky tests
1. Add retry logic using `TestUtils.retry()`
2. Increase wait timeouts
3. Check for race conditions

## Contributing

When adding new tests:
1. Follow existing naming conventions
2. Use parameterized tests for multiple variations
3. Include both positive and negative test cases
4. Add security test cases for input fields
5. Test on multiple device configurations
