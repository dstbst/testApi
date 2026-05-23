package com.mycompany.booking.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class TestConfig {
    private static final Properties properties = new Properties();
    private static TestConfig instance;

    private TestConfig() {
        loadProperties();
    }

    public static TestConfig getInstance() {
        if (instance == null) {
            instance = new TestConfig();
        }
        return instance;
    }

    private void loadProperties() {
        try (InputStream input = getClass().getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("config.properties not found in resources folder");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public String getBaseUrl() {
        return properties.getProperty("api.base.url");
    }

    public String getAuthUsername() {
        return properties.getProperty("auth.username");
    }

    public String getAuthPassword() {
        return properties.getProperty("auth.password");
    }

    public int getTimeout() {
        return Integer.parseInt(properties.getProperty("api.timeout"));
    }

    // Добавляем этот метод для получения свойств с значением по умолчанию
    public String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }
}
