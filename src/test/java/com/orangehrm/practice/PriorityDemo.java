package com.orangehrm.practice;

import org.testng.annotations.Test;

/*
==============================================================================
CLASS NAME : PriorityDemo
==============================================================================

PURPOSE

Learn Priority in TestNG.

WHAT IS PRIORITY?

Priority is used to control the execution order of test methods.

Lower Priority Value executes first.

Higher Priority Value executes later.

==============================================================================

FLOW

Priority = 1

↓

Priority = 2

↓

Priority = 3

==============================================================================

REAL TIME EXAMPLE

Login

↓

Add Employee

↓

Search Employee

↓

Edit Employee

↓

Delete Employee

↓

Logout

==============================================================================

INTERVIEW QUESTIONS

Q1. What is Priority in TestNG?

Ans:

Priority controls the execution order of test methods.

------------------------------------------------------------

Q2. Which priority executes first?

Ans:

Lower Priority Value.

Example:

priority = 1

executes before

priority = 2

------------------------------------------------------------

Q3. What is the default Priority?

Ans:

0

If Priority is not mentioned,
TestNG considers it as Priority = 0.

==============================================================================

*/

public class PriorityDemo {

    // Priority = 2
    // This method executes SECOND.

    @Test(priority = 2)

    public void editEmployee() {

        System.out.println("Edit Employee");

    }

    // Priority = 1
    // This method executes FIRST.

    @Test(priority = 1)

    public void login() {

        System.out.println("Login");

    }

    // Priority = 3
    // This method executes LAST.

    @Test(priority = 3)

    public void logout() {

        System.out.println("Logout");

    }

}