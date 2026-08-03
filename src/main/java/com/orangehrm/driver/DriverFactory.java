package com.orangehrm.driver;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.orangehrm.constants.Constants;
import com.orangehrm.utilities.ConfigReader;

import io.github.bonigarcia.wdm.WebDriverManager;

/*
==============================================================================
CLASS NAME : DriverFactory
==============================================================================

PURPOSE

DriverFactory is responsible for creating and managing the WebDriver
instance. It centralizes browser initialization so browser launch code
is written only once and reused across the framework.

------------------------------------------------------------------------------
EXECUTION FLOW

config.properties
        ↓
ConfigReader
        ↓
DriverFactory
        ↓
BaseTest
        ↓
Test Class
        ↓
Page Object

------------------------------------------------------------------------------
SUPPORTED BROWSERS

✓ Chrome
✓ Edge
✓ Firefox

------------------------------------------------------------------------------
REAL TIME SCENARIO

If execution needs to switch from Chrome to Edge,
only change the browser value inside config.properties.

Example:

browser=chrome

↓

browser=edge

No Java code changes required.

------------------------------------------------------------------------------
INTERVIEW QUESTIONS

Q1. Why DriverFactory?

Ans:
To centralize browser initialization and avoid duplicate code.

------------------------------------------------------------

Q2. Why WebDriver instead of ChromeDriver?

Ans:
WebDriver is an interface, making the framework browser-independent.

------------------------------------------------------------

Q3. Why ConfigReader?

Ans:
To read browser name and URL from config.properties instead of hardcoding.

------------------------------------------------------------

Q4. How do you support Cross Browser Testing?

Ans:
DriverFactory reads the browser name from config.properties
and launches Chrome, Edge or Firefox accordingly.

------------------------------------------------------------

Q5. Why Selenium Manager?

Ans:
Selenium 4.x includes Selenium Manager which automatically
downloads and manages browser drivers, reducing manual setup.

==============================================================================
*/

public class DriverFactory {

    // WebDriver Reference
    private WebDriver driver;

    // Read configuration values
    private ConfigReader config = new ConfigReader();

    /*
    ==========================================================================
    METHOD NAME : initializeDriver()

    PURPOSE

    1. Read Browser Name
    2. Launch Browser
    3. Maximize Browser
    4. Apply Implicit Wait
    5. Open Application URL
    6. Return WebDriver

    ==========================================================================
    */

    public WebDriver initializeDriver() {

        // Read Browser Name
        String browser = config.getBrowser();

        /*
        ----------------------------------------------------------------------
        Launch Browser

        Chrome  -> WebDriverManager
        Edge    -> Selenium Manager
        Firefox -> Selenium Manager

        ----------------------------------------------------------------------
        */

        if (browser.equalsIgnoreCase("chrome")) {

            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();

        }

        else if (browser.equalsIgnoreCase("edge")) {

            driver = new EdgeDriver();

        }

        else if (browser.equalsIgnoreCase("firefox")) {

            driver = new FirefoxDriver();

        }

        else {

            throw new RuntimeException(
                    "Browser Not Supported : " + browser);

        }

        // Maximize Browser
        driver.manage().window().maximize();

        // Apply Implicit Wait
        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(Constants.IMPLICIT_WAIT));

        // Launch Application
        driver.get(config.getURL());

        // Return Driver
        return driver;

    }

}