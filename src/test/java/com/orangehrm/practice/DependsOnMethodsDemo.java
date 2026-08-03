package com.orangehrm.practice;

import org.testng.annotations.Test;

/*
==============================================================================
CLASS NAME : DependsOnMethodsDemo
==============================================================================

PURPOSE

Learn dependsOnMethods in TestNG.

WHAT IS dependsOnMethods?

One test method depends on another test method.

If Parent Method FAILS

↓

Dependent Method will be SKIPPED.

==============================================================================

INTERVIEW QUESTION

Q. What is dependsOnMethods?

Ans:

dependsOnMethods is used when one test depends on another test.

==============================================================================
*/

public class DependsOnMethodsDemo {

    @Test
    public void login() {

        System.out.println("Login Successful");

    }

    @Test(dependsOnMethods = "login")
    public void addEmployee() {

        System.out.println("Employee Added");

    }

    @Test(dependsOnMethods = "addEmployee")
    public void logout() {

        System.out.println("Logout Successful");

    }

}