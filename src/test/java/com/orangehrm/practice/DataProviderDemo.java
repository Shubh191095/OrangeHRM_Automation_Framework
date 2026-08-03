package com.orangehrm.practice;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

/*
==============================================================================
CLASS NAME : DataProviderDemo
==============================================================================

PURPOSE

Learn DataProvider in TestNG.

WHAT IS DATAPROVIDER?

DataProvider executes the same test method
multiple times with different data.

==============================================================================

INTERVIEW QUESTION

Q. What is DataProvider?

Ans:

DataProvider is used to execute one test
multiple times with different test data.

==============================================================================
*/

public class DataProviderDemo {

    @DataProvider(name = "LoginData")

    public Object[][] loginData() {

        return new Object[][]{

                {"Admin", "admin123"},

                {"Admin", "admin"},

                {"User", "user123"}

        };

    }

    @Test(dataProvider = "LoginData")

    public void loginTest(String username, String password) {

        System.out.println("Username : " + username);

        System.out.println("Password : " + password);

        System.out.println("========================");

    }

}