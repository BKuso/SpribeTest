package com.my.tests;

import com.my.listeners.AfterSuiteListener;
import com.my.listeners.TestExecutionLogger;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.Listeners;

import static com.my.utils.properties.PropertyUtils.getEnvironmentVars;
import static com.my.utils.properties.PropertyUtils.writeCurrentAllureProperties;

@Listeners({TestExecutionLogger.class, AfterSuiteListener.class})
public abstract class BaseTest {

    protected static final String EDITOR = getEnvironmentVars().editor();

    @AfterSuite(alwaysRun = true, description = "Write Allure Properties")
    public void prepareAllureProperties() {
        writeCurrentAllureProperties();
    }

}
