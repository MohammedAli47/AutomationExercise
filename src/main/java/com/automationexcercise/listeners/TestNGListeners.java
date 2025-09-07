package com.automationexcercise.listeners;

import com.automationexcercise.utils.*;
import org.testng.*;

public class TestNGListeners implements ITestListener, IInvokedMethodListener, IExecutionListener {
    public TestNGListeners() {
        // Private constructor to prevent instantiation
    }

    @Override
    public void onExecutionStart() {
        LogUtils.info("TestNG execution started.");
        PropertiesUtils.loadProperties();
        FileUtils.deleteFiles(AllureUtils.ALLURE_RESULTS_PATH);
        FileUtils.deleteFiles(LogUtils.LOGS_PATH);
        FileUtils.deleteFiles(ScreenshotUtils.SCREENSHOTS_PATH);
    }

    @Override
    public void onExecutionFinish() {
        LogUtils.info("TestNG execution finished.");
    }

    @Override
    public void beforeInvocation(IInvokedMethod method, ITestResult testResult) {
        LogUtils.info("Before invocation of method: " + method.getTestMethod().getMethodName());
    }

    @Override
    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {
        if (method.isTestMethod()) {
            LogUtils.info("After invocation of test method: " + method.getTestMethod().getMethodName());
            switch (testResult.getStatus()) {
                case ITestResult.SUCCESS -> ScreenshotUtils.takeScreenshot(testResult.getName() + "_SUCCESS");
                case ITestResult.FAILURE -> ScreenshotUtils.takeScreenshot(testResult.getName() + "_FAILURE");
                case ITestResult.SKIP -> ScreenshotUtils.takeScreenshot(testResult.getName() + "_SKIP");
            }
            AllureUtils.attachLogsToAllureReport();
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        LogUtils.info("Test passed: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        LogUtils.error("Test failed: " + result.getName() + " - " + result.getThrowable().getMessage());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        LogUtils.warn("Test skipped: " + result.getName() + " - " + result.getThrowable().getMessage());
    }
}
