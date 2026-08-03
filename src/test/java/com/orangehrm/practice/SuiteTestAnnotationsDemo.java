package com.orangehrm.practice;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

/*
==============================================================================
CLASS NAME : SuiteTestAnnotationsDemo
==============================================================================

PURPOSE

Learn @BeforeSuite, @AfterSuite,
@BeforeTest and @AfterTest annotations.

==============================================================================

WHAT IS @BeforeSuite?

Runs ONLY ONCE before the entire Test Suite starts.

Used for:

✓ Report Initialization
✓ Database Connection
✓ Global Setup

------------------------------------------------------------------------------

WHAT IS @AfterSuite?

Runs ONLY ONCE after the entire Test Suite finishes.

Used for:

✓ Flush Report
✓ Close Database
✓ Global Cleanup

------------------------------------------------------------------------------

WHAT IS @BeforeTest?

Runs before every <test> tag in testng.xml.

Used for:

✓ Environment Setup
✓ Read Config File

------------------------------------------------------------------------------

WHAT IS @AfterTest?

Runs after every <test> tag in testng.xml.

Used for:

✓ Cleanup
✓ Generate Report

==============================================================================

FLOW

@BeforeSuite

↓

@BeforeTest

↓

@Test

↓

@AfterTest

↓

@AfterSuite

==============================================================================

INTERVIEW QUESTIONS

Q1. What is @BeforeSuite?

Ans:

Runs once before the complete suite execution.

------------------------------------------------------------

Q2. What is @AfterSuite?

Ans:

Runs once after the complete suite execution.

------------------------------------------------------------

Q3. What is @BeforeTest?

Ans:

Runs before every <test> tag in testng.xml.

------------------------------------------------------------

Q4. What is @AfterTest?

Ans:

Runs after every <test> tag in testng.xml.

==============================================================================

*/

public class SuiteTestAnnotationsDemo {

    @BeforeSuite
    public void beforeSuite() {

        System.out.println("Before Suite");

    }

    @BeforeTest
    public void beforeTest() {

        System.out.println("Before Test");

    }

    @Test
    public void login() {

        System.out.println("Login Test");

    }

    @AfterTest
    public void afterTest() {

        System.out.println("After Test");

    }

    @AfterSuite
    public void afterSuite() {

        System.out.println("After Suite");

    }

}