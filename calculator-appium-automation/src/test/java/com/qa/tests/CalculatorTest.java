package com.qa.tests;

import com.aventstack.extentreports.Status;
import com.qa.base.BaseTest;
import com.qa.pages.CalculatorPage;
import com.qa.reports.ExtentManager;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/**
 * One test method per arithmetic operation, each with a descriptive
 * assertion message for clear pass/fail reporting. Every step (input,
 * expected, actual) is also logged into the Extent regression report via
 * ExtentTestListener, which opens a node for each @Test method.
 */
public class CalculatorTest extends BaseTest {

    private CalculatorPage calc;

    @BeforeClass(dependsOnMethods = "setUp")
    public void initPage() {
        calc = new CalculatorPage(driver);
    }

    private void report(String message) {
        ExtentManager.getTest().log(Status.INFO, message);
    }

    private void verify(String operationName, String actual, String expected) {
        report("Actual result on screen: " + actual);
        report("Expected result: " + expected);
        Assert.assertEquals(actual, expected,
                operationName + " failed: expected " + expected + " but calculator showed " + actual);
        report(operationName + " verified successfully.");
    }

    @Test(priority = 1, description = "Addition: 7 + 3 should equal 10")
    public void testAddition() {
        report("Input: 7 + 3");
        String actual = calc.add(7, 3);
        log.info("Addition result on screen: {}", actual);
        verify("Addition", actual, "10");
    }

    @Test(priority = 2, description = "Subtraction: 10 - 4 should equal 6")
    public void testSubtraction() {
        report("Input: 10 - 4");
        String actual = calc.subtract(10, 4);
        log.info("Subtraction result on screen: {}", actual);
        verify("Subtraction", actual, "6");
    }

    @Test(priority = 3, description = "Multiplication: 5 * 6 should equal 30")
    public void testMultiplication() {
        report("Input: 5 * 6");
        String actual = calc.multiply(5, 6);
        log.info("Multiplication result on screen: {}", actual);
        verify("Multiplication", actual, "30");
    }

    @Test(priority = 4, description = "Division: 20 / 4 should equal 5")
    public void testDivision() {
        report("Input: 20 / 4");
        String actual = calc.divide(20, 4);
        log.info("Division result on screen: {}", actual);
        verify("Division", actual, "5");
    }
}
