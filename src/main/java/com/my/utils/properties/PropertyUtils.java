package com.my.utils.properties;

import com.my.utils.properties.interfaces.EnvironmentPropertiesI;
import org.aeonbits.owner.ConfigFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import static java.nio.file.StandardCopyOption.REPLACE_EXISTING;

/**
 * Class for working with properties.
 */
public class PropertyUtils {

    private static final Logger LOG = LogManager.getLogger(PropertyUtils.class.getName());
    private static final File TARGET_DIR = new File(PropertyUtils.class
            .getProtectionDomain()
            .getCodeSource()
            .getLocation()
            .getPath())
            .getParentFile();
    private static final File TEMP_DIR = new File(TARGET_DIR, "/tmp");

    /**
     * Loads environment variables from properties file.
     * @return Object with environment variables.
     */
    public static EnvironmentPropertiesI getEnvironmentVars() {
        LOG.debug("Loading environment variables");
        return ConfigFactory.create(EnvironmentPropertiesI.class);
    }

    /**
     * Prepares environment properties for allure report.
     */
    public static void writeCurrentAllureProperties() {
        LOG.debug("Preparing environment properties for allure report");
        String timeMark = new SimpleDateFormat("ssmmHH_ddMMyyyy").format(new Date());
        String baseUrl = getEnvironmentVars().baseUrl();
        String threadCount = getEnvironmentVars().threadCount().toString();
        String editor = getEnvironmentVars().editor();

        Map<String, String> props = new HashMap<>(Map.of(
                "base.url", baseUrl,
                "thread.count", threadCount,
                "editor", editor));

        File environmentProps = new File(TEMP_DIR, timeMark + "_environment.properties");
        createTmpIfNotExist();
        try {
            environmentProps.createNewFile();
            Properties properties = new Properties();
            props.forEach(properties::setProperty);
            try (OutputStream out = new FileOutputStream(environmentProps.getPath())) {
                properties.store(out, null);
            } finally {
                Files.copy(environmentProps.toPath(),
                        new File(TARGET_DIR + "/allure-results", "environment.properties").toPath(),
                        REPLACE_EXISTING);
            }
            LOG.debug("Environment properties saved to {}", environmentProps.getPath());
        } catch (IOException i) {
            throw new RuntimeException(i);
        }
    }

    /**
     * Creates a temp folder if it does not exist.
     */
    private static void createTmpIfNotExist() {
        LOG.debug("Checking if temp folder exist...");
        if (!TEMP_DIR.exists()) {
            LOG.debug("Creating folder...");
            TEMP_DIR.mkdirs();
        }
        LOG.debug("Done.");
    }
}
