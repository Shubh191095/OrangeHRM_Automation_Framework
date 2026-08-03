package com.orangehrm.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.pages.PIMPage;

/*
==============================================================================
CLASS NAME : SearchEmployeeTest
==============================================================================

PURPOSE

Verify Employee Search functionality using Employee ID.

------------------------------------------------------------------------------
BUSINESS FLOW

Launch Browser

↓

Login

↓

Verify Dashboard

↓

Open PIM Module

↓

Open Employee List

↓

Enter Employee ID

↓

Click Search

------------------------------------------------------------------------------
JAVA CONCEPTS

✓ Class

✓ Object Creation

✓ Inheritance

✓ Method Calling

✓ String Parameter

------------------------------------------------------------------------------
SELENIUM CONCEPTS

✓ Page Object Model (POM)

✓ TestNG

✓ Assertion

✓ XPath

✓ WebDriver

------------------------------------------------------------------------------
INTERVIEW QUESTIONS

Q1. Why SearchEmployeeTest extends BaseTest?

Ans:
To reuse browser setup() and tearDown() methods.

------------------------------------------------------------

Q2. Why create LoginPage object?

Ans:
To reuse Login methods instead of writing Selenium code again.

------------------------------------------------------------

Q3. Why Assertion?

Ans:
To verify Login is successful before continuing the test.

==============================================================================
*/

public class SearchEmployeeTest extends BaseTest {

    @Test(priority = 1)

    public void verifySearchEmployee() {

        System.out.println("========================================");
        System.out.println("Search Employee Test Started");
        System.out.println("========================================");

        // Login

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("Admin", "admin123");

        // Verify Dashboard

        DashboardPage dashboardPage = new DashboardPage(driver);

        Assert.assertTrue(

                dashboardPage.isDashboardDisplayed(),

                "Login Failed."

        );

        System.out.println("Login Successful.");

        // Search Employee

        PIMPage pimPage = new PIMPage(driver);

        pimPage.searchEmployeeById("12345678");

        System.out.println("========================================");
        System.out.println("Search Employee Test Completed");
        System.out.println("========================================");

    }

}