package com.orangehrm.utilities;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/*
==============================================================================
CLASS NAME : ConfigReader
==============================================================================

PURPOSE:
Reads configuration values from config.properties.

------------------------------------------------------------------------------
REAL-TIME SCENARIO

Instead of hardcoding Browser, URL, Username and Password,
all values are stored in config.properties.

QA Environment
browser=chrome

UAT Environment
browser=edge

Only config.properties changes.
No Java code modification is required.

------------------------------------------------------------------------------
JAVA CONCEPTS USED

1. Class
2. Object
3. Constructor
4. Encapsulation
5. Exception Handling
6. Properties Class
7. InputStream

------------------------------------------------------------------------------
INTERVIEW QUESTIONS

Q1. Why do we use ConfigReader?

Ans:
To centralize configuration and avoid hardcoding.

Q2. Why Properties class?

Ans:
To read key-value pairs from .properties file.

Q3. Why InputStream?

Ans:
To read resources from Maven classpath.

Q4. Why private variable?

Ans:
To achieve Encapsulation.

==============================================================================
*/

public class ConfigReader {

    private Properties prop;

    public ConfigReader() {

        try {

            InputStream input = getClass().getClassLoader()
                    .getResourceAsStream("config.properties");

            if (input == null) {

                throw new RuntimeException("config.properties file not found.");

            }

            prop = new Properties();

            prop.load(input);

        } catch (IOException e) {

            throw new RuntimeException("Failed to load config.properties", e);

        }

    }

    /*
    ==========================================================================
    GENERIC PROPERTY METHOD

    Instead of creating separate methods for every property,
    this method can read any key.

    Example:

    getProperty("browser");

    getProperty("url");

    getProperty("username");

    getProperty("password");

    ==========================================================================
    */

    public String getProperty(String key) {

        return prop.getProperty(key);

    }

    // Convenience Methods

    public String getBrowser() {

        return getProperty("browser");

    }

    public String getURL() {

        return getProperty("url");

    }

    public String getUsername() {

        return getProperty("username");

    }

    public String getPassword() {

        return getProperty("password");

    }

}