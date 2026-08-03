package com.orangehrm.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.pagefactory.LoginPagePF;
import com.orangehrm.utilities.ConfigReader;

/*
==============================================================================
CLASS NAME : LoginTestPF
==============================================================================

PURPOSE:
Verify OrangeHRM Login using Selenium PageFactory.

------------------------------------------------------------------------------
REAL-TIME SCENARIO

This class demonstrates Login Automation using PageFactory instead of
traditional By locators.

Execution Flow:

TestNG
    │
    ▼
BaseTest
    │
    ▼
DriverFactory
    │
    ▼
Browser Launch
    │
    ▼
ConfigReader
    │
    ▼
LoginPagePF
    │
    ▼
DashboardPage
    │
    ▼
Assertion

------------------------------------------------------------------------------
JAVA CONCEPTS USED

✓ Class
✓ Object
✓ Inheritance
✓ Constructor
✓ Method Calling
✓ Encapsulation

------------------------------------------------------------------------------
SELENIUM CONCEPTS USED

✓ PageFactory

✓ @FindBy

✓ WebElement

✓ Assertion

✓ TestNG

✓ Config Driven Framework

------------------------------------------------------------------------------
INTERVIEW QUESTIONS

Q1. Why LoginTestPF?

Ans:
To demonstrate Selenium PageFactory implementation.

------------------------------------------------------------

Q2. Why ConfigReader?

Ans:
To avoid hardcoded credentials.

------------------------------------------------------------

Q3. Why Dashboard Assertion?

Ans:
To verify successful login.

------------------------------------------------------------

Q4. Why PageFactory?

Ans:
Cleaner code.
Readable.
Easy maintenance.

==============================================================================

*/

public class LoginTestPF extends BaseTest {

    @Test

    public void verifyLoginUsingPageFactory() {

        /*
        ==============================================================
        STEP 1

        Read configuration

        ==============================================================
        */

        ConfigReader config = new ConfigReader();

        /*
        ==============================================================
        STEP 2

        Create Login Page Object

        ==============================================================
        */

        LoginPagePF loginPage = new LoginPagePF(driver);

        /*
        ==============================================================
        STEP 3

        Login

        ==============================================================
        */

        loginPage.login(

                config.getUsername(),

                config.getPassword()

        );

        /*
        ==============================================================
        STEP 4

        Dashboard Verification

        ==============================================================
        */

        DashboardPage dashboardPage = new DashboardPage(driver);

        Assert.assertTrue(

                dashboardPage.isDashboardDisplayed(),

                "Dashboard is not displayed. Login Failed."

        );

    }

}