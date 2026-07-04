package com.qa.pages;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import java.time.Duration;

/**
 * Page Object for the Calculator screen.
 * All locators live here; test classes only call intent-revealing methods
 * like add(7, 3). If a resource-id changes, we fix it in ONE place.
 *
 * Locators below were confirmed with `adb shell uiautomator dump` against
 * "Open Calculator" (com.darkempire78.opencalculator, F-Droid) running on
 * the calc_test_avd emulator (API 34). If you swap in a different calculator
 * app, re-discover ids with Appium Inspector and update the constants here.
 */
public class CalculatorPage {

    private static final Logger log = LogManager.getLogger(CalculatorPage.class);
    private static final String PKG = "com.darkempire78.opencalculator";

    @AndroidFindBy(id = PKG + ":id/zeroButton")  private WebElement d0;
    @AndroidFindBy(id = PKG + ":id/oneButton")   private WebElement d1;
    @AndroidFindBy(id = PKG + ":id/twoButton")   private WebElement d2;
    @AndroidFindBy(id = PKG + ":id/threeButton") private WebElement d3;
    @AndroidFindBy(id = PKG + ":id/fourButton")  private WebElement d4;
    @AndroidFindBy(id = PKG + ":id/fiveButton")  private WebElement d5;
    @AndroidFindBy(id = PKG + ":id/sixButton")   private WebElement d6;
    @AndroidFindBy(id = PKG + ":id/sevenButton") private WebElement d7;
    @AndroidFindBy(id = PKG + ":id/eightButton") private WebElement d8;
    @AndroidFindBy(id = PKG + ":id/nineButton")  private WebElement d9;

    @AndroidFindBy(id = PKG + ":id/addButton")      private WebElement plus;
    @AndroidFindBy(id = PKG + ":id/subtractButton") private WebElement minus;
    @AndroidFindBy(id = PKG + ":id/multiplyButton") private WebElement multiply;
    @AndroidFindBy(id = PKG + ":id/divideButton")   private WebElement divide;
    @AndroidFindBy(id = PKG + ":id/equalsButton")   private WebElement equals;
    @AndroidFindBy(id = PKG + ":id/clearButton")    private WebElement clear;

    // Final result is written back into the same EditText used for input.
    @AndroidFindBy(id = PKG + ":id/input") private WebElement inputField;

    private WebElement[] digits;

    public CalculatorPage(AndroidDriver driver) {
        PageFactory.initElements(
                new AppiumFieldDecorator(driver, Duration.ofSeconds(10)), this);
        digits = new WebElement[]{d0, d1, d2, d3, d4, d5, d6, d7, d8, d9};
    }

    /** Clears any expression/result left over from a previous computation. */
    private void clear() {
        clear.click();
    }

    /** Types a whole non-negative number digit by digit. */
    private void enterNumber(int number) {
        for (char ch : String.valueOf(number).toCharArray()) {
            digits[ch - '0'].click();
        }
    }

    private String readResult() {
        return inputField.getText().trim();
    }

    public String add(int a, int b) {
        log.info("Computing {} + {}", a, b);
        clear();
        enterNumber(a); plus.click(); enterNumber(b); equals.click();
        return readResult();
    }

    public String subtract(int a, int b) {
        log.info("Computing {} - {}", a, b);
        clear();
        enterNumber(a); minus.click(); enterNumber(b); equals.click();
        return readResult();
    }

    public String multiply(int a, int b) {
        log.info("Computing {} * {}", a, b);
        clear();
        enterNumber(a); multiply.click(); enterNumber(b); equals.click();
        return readResult();
    }

    public String divide(int a, int b) {
        log.info("Computing {} / {}", a, b);
        clear();
        enterNumber(a); divide.click(); enterNumber(b); equals.click();
        return readResult();
    }
}
