package com.my.api.clients;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.config.LogConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.io.IoBuilder;

import java.io.PrintStream;

import static com.my.utils.properties.PropertyUtils.getEnvironmentVars;

/**
 * Abstract class for API clients.
 */
public abstract class BaseApiClient {

    private final Logger logger = LogManager.getLogger(this.getClass().getName());

    /**
     * Returns request specification for engine.
     *
     * @return Request specification.
     */
    protected RequestSpecification getEngineRequestSpecification() {
        return requestSpecification(getEnvironmentVars().baseUrl());
    }

    /**
     * Method for creating a request specification with RestAssured logging filters (for Allure report and
     * logging network data).
     *
     * @param url Base URL for API.
     * @return Request specification.
     */
    protected RequestSpecification requestSpecification(String url) {
        PrintStream logStream = IoBuilder.forLogger(logger).setLevel(Level.DEBUG).buildPrintStream();

        RestAssuredConfig restAssuredConfig = new RestAssuredConfig();
        LogConfig logConfig = restAssuredConfig.getLogConfig();
        logConfig
                .defaultStream(logStream)
                .enablePrettyPrinting(true);

        return new RequestSpecBuilder()
                .setBaseUri(url)
                .setContentType(ContentType.JSON)
                .addFilter(new AllureRestAssured())
                .addFilter(new RequestLoggingFilter(logStream))
                .addFilter(new ResponseLoggingFilter(logStream))
                .setConfig(restAssuredConfig)
                .build();
    }
}
