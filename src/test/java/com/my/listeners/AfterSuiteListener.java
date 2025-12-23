package com.my.listeners;

import org.testng.IAlterSuiteListener;
import org.testng.xml.XmlSuite;

import java.util.List;

import static com.my.utils.properties.PropertyUtils.getEnvironmentVars;

public class AfterSuiteListener implements IAlterSuiteListener {

    @Override
    public void alter(List<XmlSuite> suites) {
        for (XmlSuite suite : suites) {
            suite.setParallel(XmlSuite.ParallelMode.METHODS);
            suite.setThreadCount(getEnvironmentVars().threadCount());
        }
    }
}
