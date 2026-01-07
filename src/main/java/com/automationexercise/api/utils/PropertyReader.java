package com.automationexercise.api.utils;

import java.io.InputStream;
import java.util.Properties;

public class PropertyReader {
    public static String getProperty(String key) {
        Properties prop = new Properties();
        try {
            InputStream input = PropertyReader.class
                    .getClassLoader()
                    .getResourceAsStream("application.properties");
            prop.load(input);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return prop.getProperty(key);
    }
}
