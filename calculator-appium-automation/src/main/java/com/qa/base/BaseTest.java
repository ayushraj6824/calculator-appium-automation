package com.qa.base;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.net.URL;
import java.time.Duration;

/**
 * BaseTest owns the driver lifecycle so every test class inherits a ready
 * AndroidDriver and never duplicates setup / teardown logic.
 */
public class BaseTest {

    protected static final Logger log = LogManager.getLogger(BaseTest.class);
    protected AndroidDriver driver;

    @BeforeClass
    public void setUp() throws Exception {
        log.info("Configuring UiAutomator2 capabilities...");

        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName("Android")
                .setAutomationName("UiAutomator2")
                // Emulator device name from `adb devices`
                .setDeviceName("emulator-5554")
                // Open Calculator (F-Droid, open source) installed on the AVD.
                .setAppPackage("com.darkempire78.opencalculator")
                .setAppActivity("com.darkempire78.opencalculator.activities.MainActivity")
                .setNoReset(true)
                .setNewCommandTimeout(Duration.ofSeconds(120));

        try {
            driver = new AndroidDriver(
                    new URL("http://127.0.0.1:4723/"), options);
            driver.manage().timeouts()
                  .implicitlyWait(Duration.ofSeconds(10));
            log.info("Driver started; Calculator launched.");
        } catch (Exception e) {
            log.error("Failed to start AndroidDriver. Is Appium running "
                     + "and the emulator booted?", e);
            throw e;    // fail fast — no point running tests without a driver
        }
    }

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            log.info("Driver quit; session closed.");
        }
    }
}
