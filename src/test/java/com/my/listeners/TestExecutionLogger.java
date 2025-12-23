package com.my.listeners;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import static java.lang.String.format;

public class TestExecutionLogger implements ITestListener {

    private static final Logger LOGGER = LogManager.getLogger(TestExecutionLogger.class);

    @Override
    public void onStart(ITestContext context) {
        LOGGER.info("Test execution started");
    }

    @Override
    public void onTestStart(ITestResult result) {
        LOGGER.info("{}: STARTED", format("%s.%s", result.getTestClass().getName(), result.getName()));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        LOGGER.info("{}: SUCCESS", format("%s.%s", result.getTestClass().getName(), result.getName()));
    }

    @Override
    public void onTestFailure(ITestResult result) {
        LOGGER.error("{}: FAILED", format("%s.%s", result.getTestClass().getName(), result.getName()));
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        LOGGER.info("{}: SKIPPED", format("%s.%s", result.getTestClass().getName(), result.getName()));
    }

    @Override
    public void onFinish(ITestContext context) {
        LOGGER.info("Test execution finished");
    }
}
