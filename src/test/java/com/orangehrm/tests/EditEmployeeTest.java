package com.orangehrm.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseTest;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.pages.PIMPage;

public class EditEmployeeTest extends BaseTest {

    @Test(priority = 1)

    public void verifyEditEmployee() {

        System.out.println("========================================");
        System.out.println("Edit Employee Test Started");
        System.out.println("========================================");

        // Login

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login("Admin", "admin123");

        // Dashboard Verification

        DashboardPage dashboardPage = new DashboardPage(driver);

        Assert.assertTrue(

                dashboardPage.isDashboardDisplayed(),

                "Login Failed."

        );

        // Open PIM

        PIMPage pimPage = new PIMPage(driver);

        // Search Employee

        pimPage.searchEmployeeById("12345678");

        // Click Edit Button

        pimPage.editEmployee();

        System.out.println("========================================");
        System.out.println("Edit Employee Test Completed");
        System.out.println("========================================");

    }

}