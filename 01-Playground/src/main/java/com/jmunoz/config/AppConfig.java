package com.jmunoz.config;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

// Esta clase se usa desde sec10 en adelante, para obtener los valores de las properties y del fichero secrets.env
public class AppConfig {
    private final Properties properties = new Properties();

    public AppConfig(String section) {
        Properties secrets = loadSecrets();
        Properties application = loadResource(section + "/application.properties");

        application.forEach((key, value) -> {
            String resolvedValue = resolve(value.toString(), secrets);
            properties.setProperty(key.toString(), resolvedValue);
        });
    }

    public String getRequired(String key) {
        String value = properties.getProperty(key);

        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Falta la propiedad obligatoria: " + key);
        }

        return value;
    }

    private Properties loadSecrets() {
        Properties secrets = new Properties();

        try (InputStream input = Files.newInputStream(Path.of("secrets.env"))) {

            secrets.load(input);
            return secrets;

        } catch (IOException exception) {
            throw new IllegalStateException("No se ha podido leer secrets.env", exception);
        }
    }

    private Properties loadResource(String resourcePath) {
        Properties resourceProperties = new Properties();

        try (InputStream input = getClass()
                .getClassLoader()
                .getResourceAsStream(resourcePath)) {

            if (input == null) {
                throw new IllegalArgumentException("No se encuentra: " + resourcePath);
            }

            resourceProperties.load(input);
            return resourceProperties;

        } catch (IOException exception) {
            throw new IllegalStateException("No se ha podido leer: " + resourcePath, exception);
        }
    }

    private String resolve(String value, Properties secrets) {
        if (!value.startsWith("${") || !value.endsWith("}")) {
            return value;
        }

        String secretKey = value.substring(2, value.length() - 1);

        return System.getenv().getOrDefault(
                secretKey,
                secrets.getProperty(secretKey)
        );
    }
}
