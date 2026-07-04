package com.qa.reports;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

/**
 * Owns the single ExtentReports instance for the whole run and hands each
 * thread its own "current test" node, so parallel TestNG execution never
 * mixes up which log lines belong to which test.
 */
public final class ExtentManager {

    private static final String REPORT_PATH = "target/ExtentReport/CalculatorRegressionReport.html";

    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> currentTest = new ThreadLocal<>();

    private ExtentManager() {
    }

    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter(REPORT_PATH);
            spark.config().setDocumentTitle("Calculator Regression Report");
            spark.config().setReportName("Calculator Appium Regression Suite");
            spark.config().setTheme(Theme.STANDARD);

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Application", "Open Calculator (com.darkempire78.opencalculator)");
            extent.setSystemInfo("Platform", "Android 14 (API 34, arm64 emulator)");
            extent.setSystemInfo("Automation", "Java + Appium + TestNG + Page Object Model");
        }
        return extent;
    }

    public static void setTest(ExtentTest test) {
        currentTest.set(test);
    }

    public static ExtentTest getTest() {
        return currentTest.get();
    }

    public static void unload() {
        currentTest.remove();
    }

    public static synchronized void flush() {
        if (extent != null) {
            extent.flush();
        }
    }
}
