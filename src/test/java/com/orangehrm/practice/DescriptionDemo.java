package com.orangehrm.practice;

import org.testng.annotations.Test;

/*
==============================================================================
CLASS NAME : DescriptionDemo
==============================================================================

PURPOSE

Learn description attribute in TestNG.

WHAT IS DESCRIPTION?

description is used to provide information about
the test method.

It improves report readability.

==============================================================================

INTERVIEW QUESTION

Q. Why use description?

Ans:

To provide a meaningful description of the test case
in TestNG reports.

==============================================================================
*/

public class DescriptionDemo {

    @Test(description = "Verify Login Functionality")

    public void login() {

        System.out.println("Login Successful");

    }

    @Test(description = "Verify Add Employee Functionality")

    public void addEmployee() {

        System.out.println("Employee Added Successfully");

    }

}