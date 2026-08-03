package com.orangehrm.practice;

import org.testng.annotations.Test;

/*
==============================================================================
CLASS NAME : GroupsDemo
==============================================================================

PURPOSE

Learn Groups in TestNG.

WHAT IS GROUP?

Groups are used to execute related test methods together.

==============================================================================

INTERVIEW QUESTION

Q. Why Groups?

Ans:

Groups are used to execute a specific set of test cases.

==============================================================================
*/

public class GroupsDemo {

    @Test(groups = "Smoke")
    public void login() {

        System.out.println("Login");

    }

    @Test(groups = "Smoke")
    public void searchEmployee() {

        System.out.println("Search Employee");

    }

    @Test(groups = "Regression")
    public void addEmployee() {

        System.out.println("Add Employee");

    }

    @Test(groups = "Regression")
    public void deleteEmployee() {

        System.out.println("Delete Employee");

    }

}