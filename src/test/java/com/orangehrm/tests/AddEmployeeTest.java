package com.orangehrm.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.pages.PIMPage;

/*
==============================================================================
CLASS NAME : AddEmployeeTest
==============================================================================

PURPOSE

Verify Add Employee functionality.

------------------------------------------------------------------------------
BUSINESS FLOW

Launch Browser

↓

Login

↓

Verify Dashboard

↓

Open PIM

↓

Open Add Employee

↓

Enter Employee Details

↓

Click Save

------------------------------------------------------------------------------
JAVA CONCEPTS

✓ Inheritance

✓ Object Creation

✓ Method Calling

✓ String Parameters

------------------------------------------------------------------------------
SELENIUM CONCEPTS

✓ Page Object Model

✓ TestNG

✓ Assertion

------------------------------------------------------------------------------
INTERVIEW QUESTIONS

Q1. Why extend BaseTest?

Ans:
To reuse browser setup and teardown.

------------------------------------------------------------

Q2. Why create Page Objects?

Ans:
To separate Page Locators from Test Logic.

------------------------------------------------------------

Q3. Why Assertion?

Ans:
To validate expected and actual results.

==============================================================================
*/

public class AddEmployeeTest extends BaseTest {

    @Test(priority = 1)

    public void verifyAddEmployee() {

        // Create Login Page Object
        LoginPage loginPage = new LoginPage(driver);

        // Login
        loginPage.login("Admin", "admin123");

        // Verify Dashboard
        DashboardPage dashboardPage = new DashboardPage(driver);

        Assert.assertTrue(
                dashboardPage.isDashboardDisplayed(),
                "Login Failed.");

        // Open PIM Module
        PIMPage pimPage = new PIMPage(driver);

        pimPage.openAddEmployeePage();

        // Add Employee
        pimPage.addEmployee(

                "Shubham",

                "E",

                "Rahate",

                "50001"

        );

    }

}