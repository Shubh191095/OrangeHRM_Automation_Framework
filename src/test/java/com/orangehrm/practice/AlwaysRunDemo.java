package com.orangehrm.practice;

import org.testng.Assert;
import org.testng.annotations.Test;

/*
==============================================================================
CLASS NAME : AlwaysRunDemo
==============================================================================

PURPOSE

Learn alwaysRun attribute in TestNG.

WHAT IS alwaysRun?

alwaysRun = true

↓

The test method executes even if its dependent method fails.

WHY DO WE USE IT?

Sometimes an important method (like Logout, Close Browser,
Database Connection Close, Cleanup etc.) must execute even if
previous test cases fail.

==============================================================================

FLOW

login()

↓

addEmployee()

↓

logout()

Scenario 1

Login PASS

↓

Add Employee PASS

↓

Logout PASS

------------------------------------------------------------

Scenario 2

Login FAIL

↓

Add Employee SKIPPED

↓

Logout PASSED (because alwaysRun = true)

==============================================================================

INTERVIEW QUESTIONS

Q1. What is alwaysRun?

Ans:

alwaysRun is used to execute a test method even if
the dependent method fails.

------------------------------------------------------------

Q2. Why do we use alwaysRun?

Ans:

To execute mandatory cleanup methods like

• Logout

• Close Browser

• Close Database Connection

• Clear Session

even when previous test methods fail.

==============================================================================
*/

public class AlwaysRunDemo {

    // Parent Method

    @Test
    public void login() {

        System.out.println("Login");

        // Force Test Failure

        Assert.fail();

    }

    // Depends on Login

    @Test(dependsOnMethods = "login")
    public void addEmployee() {

        System.out.println("Add Employee");

    }

    // Depends on Login
    // But alwaysRun = true

    @Test(dependsOnMethods = "login", alwaysRun = true)
    public void logout() {

        System.out.println("Logout");

    }

}