package com.orangehrm.practice;

import org.testng.annotations.Test;

/*
==============================================================================
CLASS NAME : EnabledDemo
==============================================================================

PURPOSE

Learn enabled attribute in TestNG.

WHAT IS ENABLED?

enabled = false

↓

Test Method will NOT execute.

enabled = true

↓

Test Method will execute.

(Default value = true)

==============================================================================

INTERVIEW QUESTION

Q. Why use enabled = false?

Ans:

To temporarily skip a test method without deleting the code.

==============================================================================
*/

public class EnabledDemo {

    @Test(enabled = true)
    public void login() {

        System.out.println("Login");

    }

    @Test(enabled = false)
    public void addEmployee() {

        System.out.println("Add Employee");

    }

    @Test(enabled = true)
    public void logout() {

        System.out.println("Logout");

    }

}