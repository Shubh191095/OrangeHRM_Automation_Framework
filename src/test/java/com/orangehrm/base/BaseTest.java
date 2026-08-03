package com.orangehrm.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.orangehrm.driver.DriverFactory;

public class BaseTest {

    protected WebDriver driver;

    DriverFactory driverFactory = new DriverFactory();

    @BeforeMethod

    public void setup() {

        driver = driverFactory.initializeDriver();

        // Browser Maximize
        driver.manage().window().maximize();

        System.out.println("========================================");
        System.out.println("Browser Launched Successfully");
        System.out.println("========================================");

    }

    @AfterMethod

    public void tearDown() {

        if (driver != null) {

            driver.quit();

            System.out.println("========================================");
            System.out.println("Browser Closed Successfully");
            System.out.println("========================================");

        }

    }

}