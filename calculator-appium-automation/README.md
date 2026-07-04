# Calculator Appium Automation (Java + POM + TestNG)

Automates addition, subtraction, multiplication and division on an Android
calculator app, validating on-screen results against expected values.

This copy is already wired up for the exact environment set up on this
machine: Android SDK command-line tools (no full Android Studio GUI needed),
an AVD named `calc_test_avd` (API 34, arm64), and the open-source
"Open Calculator" app (`com.darkempire78.opencalculator`, from F-Droid)
installed on it. Google's Calculator isn't preinstalled on the plain AOSP
system image and requires a Play Store account to fetch, so this open-source
app was installed instead — swap it for a different app by re-running
Appium Inspector / `uiautomator dump` and updating `CalculatorPage.java`.

## Prerequisites (already installed on this Mac)
- JDK (Homebrew openjdk, `java -version` to check) and Maven 3.9+ (`mvn -version`)
- Android SDK command-line tools: `brew install --cask android-commandlinetools`
  - `ANDROID_HOME=/opt/homebrew/share/android-commandlinetools` (exported in `~/.zshrc`)
- Node 20 via `nvm` (`nvm use default`) and Appium 2: `npm i -g appium`
- UiAutomator2 driver: `appium driver install uiautomator2`

## Setup
1. Start the emulator (already created as `calc_test_avd`):
   ```
   emulator -avd calc_test_avd -no-window -no-audio -no-boot-anim -gpu swiftshader_indirect &
   ```
2. Verify it is visible: `adb devices` -> `emulator-5554  device`
3. The calculator APK is already installed. To reinstall from scratch:
   ```
   adb install /path/to/OpenCalculator.apk
   ```
4. Confirm package/activity and element ids if you swap calculators:
   ```
   adb shell cmd package resolve-activity --brief <package>
   adb shell uiautomator dump /sdcard/ui.xml && adb pull /sdcard/ui.xml
   ```
   Update the constants in `CalculatorPage.java` / `BaseTest.java` if they differ.

## Run
1. Start the Appium server: `appium`
2. In a second terminal: `mvn clean test`

## Reports & logs
- TestNG HTML report: `target/surefire-reports/index.html`
- Run log: `logs/test-run.log`

## Tests
| Test               | Operation | Input  | Expected |
|--------------------|-----------|--------|----------|
| testAddition       | +         | 7 + 3  | 10       |
| testSubtraction    | -         | 10 - 4 | 6        |
| testMultiplication | *         | 5 * 6  | 30       |
| testDivision       | /         | 20 / 4 | 5        |

## Design notes
- Page Object Model: all locators live in `CalculatorPage`; tests read as intent
  (`calc.add(7,3)`), so a UI change is fixed in one place.
- `BaseTest` owns driver setup/teardown for every test class.
- `CalculatorPage` clears the display before each operation since `noReset`
  keeps the app's state alive between test methods in the same session.
- Assertions carry descriptive messages for clear pass/fail reporting.
- Log4j2 logs each step; exceptions in setup fail fast with a clear message.
