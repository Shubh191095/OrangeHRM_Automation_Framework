package com.orangehrm.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseTest;
import com.orangehrm.dataprovider.LoginDataProvider;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;

/*
==============================================================================
CLASS NAME : LoginTest
==============================================================================

PURPOSE

This class verifies Login functionality of OrangeHRM.

Instead of using hardcoded username and password,
test data is supplied from Excel using TestNG DataProvider.

------------------------------------------------------------------------------
EXECUTION FLOW

LoginData.xlsx

        │

        ▼

ExcelUtility

        │

        ▼

LoginDataProvider

        │

        ▼

LoginTest

        │

        ▼

LoginPage

        │

        ▼

Dashboard Verification

------------------------------------------------------------------------------
WHY DATAPROVIDER?

Without DataProvider

login("Admin","admin123");

Only one execution.

------------------------------------------------------------

With DataProvider

Excel

↓

Admin

↓

Admin1

↓

Admin2

Same Test executes multiple times.

------------------------------------------------------------------------------
INTERVIEW QUESTIONS

Q1. Why DataProvider?

Ans:

To execute the same Test Method
using multiple sets of test data.

------------------------------------------------------------

Q2. Why LoginPage Object?

Ans:

To reuse Login related methods.

------------------------------------------------------------

Q3. Why DashboardPage?

Ans:

To verify successful Login.

==============================================================================

*/

public class LoginTest extends BaseTest {

    @Test(dataProvider = "loginData",
          dataProviderClass = LoginDataProvider.class)

    public void verifyLogin(String username, String password) {

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(username, password);

        DashboardPage dashboardPage = new DashboardPage(driver);
        /*
        ==========================================================
        VERIFY DASHBOARD

        After successful login,
        Dashboard page should be displayed.

        ==========================================================
        */

        Assert.assertTrue(

                dashboardPage.isDashboardDisplayed(),

                "Dashboard is not displayed. Login Failed."

        );

    }

    /*
    ==========================================================
    REAL TIME PROJECT FLOW

    Excel

        ↓

    Username

        ↓

    Password

        ↓

    Login Page

        ↓

    Dashboard

        ↓

    Validation

    ==========================================================
    */

    /*
    ==========================================================
    BEST PRACTICES

    ✓ Never hardcode Username & Password.

    ✓ Always use DataProvider.

    ✓ Keep Assertions meaningful.

    ✓ Verify Business Functionality.

    ✓ Separate Test Logic from Test Data.

    ==========================================================
    */

    /*
    ==========================================================
    COMMON MISTAKES

    ❌ Hardcoding Login Credentials.

    ❌ No Assertion.

    ❌ Mixing Test Data with Test Logic.

    ❌ Verifying URL instead of Business Screen.

    ==========================================================
    */

    /*
    ==========================================================
    MOST ASKED INTERVIEW QUESTIONS

    Q1. Why use DataProvider?

    Ans:
    To execute the same Test Method multiple
    times using different sets of test data.

    ----------------------------------------------------------

    Q2. Why use LoginPage?

    Ans:
    To follow Page Object Model (POM) and
    avoid duplicate Selenium code.

    ----------------------------------------------------------

    Q3. Why DashboardPage?

    Ans:
    To verify successful login by checking
    business functionality instead of only URL.

    ----------------------------------------------------------

    Q4. Why Assertion?

    Ans:
    Assertions compare expected and actual
    results and decide whether the Test Case
    is Pass or Fail.

    ----------------------------------------------------------

    Q5. Explain Login Automation Flow.

    LoginData.xlsx

          ↓

    ExcelUtility

          ↓

    LoginDataProvider

          ↓

    LoginTest

          ↓

    LoginPage

          ↓

    DashboardPage

          ↓

    Assertion

    ==========================================================
    */

}