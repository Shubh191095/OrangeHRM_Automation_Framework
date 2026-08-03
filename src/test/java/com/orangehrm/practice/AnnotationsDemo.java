package com.orangehrm.practice;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/*
==============================================================================
CLASS NAME : AnnotationsDemo
==============================================================================

PURPOSE

Learn @BeforeMethod and @AfterMethod annotations in TestNG.

WHAT IS @BeforeMethod?

@BeforeMethod executes BEFORE every @Test method.

It is mainly used for:

✓ Browser Launch
✓ Login
✓ Database Connection
✓ Common Setup

------------------------------------------------------------------------------

WHAT IS @AfterMethod?

@AfterMethod executes AFTER every @Test method.

It is mainly used for:

✓ Logout
✓ Browser Close
✓ Screenshot on Failure
✓ Cleanup Activities

==============================================================================

FLOW

@BeforeMethod

        ↓

@Test

        ↓

@AfterMethod

==============================================================================

REAL TIME EXAMPLE

@BeforeMethod

↓

Open Browser

↓

Login

↓

@Test

↓

Execute Test Case

↓

@AfterMethod

↓

Logout

↓

Close Browser

==============================================================================

INTERVIEW QUESTIONS

Q1. What is @BeforeMethod?

Ans:

@BeforeMethod executes before every @Test method.

------------------------------------------------------------

Q2. Why use @BeforeMethod?

Ans:

To avoid writing common setup code
like Login and Browser Launch
inside every test.

------------------------------------------------------------

Q3. What is @AfterMethod?

Ans:

@AfterMethod executes after every @Test method.

------------------------------------------------------------

Q4. Why use @AfterMethod?

Ans:

To perform cleanup activities like

• Logout

• Browser Close

• Screenshot

==============================================================================

*/

public class AnnotationsDemo {

    // Executes before every @Test method

    @BeforeMethod

    public void beforeMethod() {

        System.out.println("Login");

    }

    // First Test

    @Test

    public void addEmployee() {

        System.out.println("Add Employee");

    }

    // Second Test

    @Test

    public void deleteEmployee() {

        System.out.println("Delete Employee");

    }

    // Executes after every @Test method

    @AfterMethod

    public void afterMethod() {

        System.out.println("Logout");

    }

}