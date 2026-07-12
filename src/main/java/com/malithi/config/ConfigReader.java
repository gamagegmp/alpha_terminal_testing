package com.malithi.config;

import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties properties = new Properties();

    static {

        try {

            InputStream input = ConfigReader.class
                    .getClassLoader()
                    .getResourceAsStream("config.properties");

            if (input == null) {

                throw new RuntimeException("config.properties not found.");

            }

            properties.load(input);

        } catch (Exception e) {

            throw new RuntimeException(e);

        }

    }

    private ConfigReader() {

    }

    public static String get(String key) {

        return properties.getProperty(key);

    }

}