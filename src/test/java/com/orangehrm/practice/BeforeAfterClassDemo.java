package com.orangehrm.practice;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/*
==============================================================================
CLASS NAME : BeforeAfterClassDemo
==============================================================================

PURPOSE

Learn @BeforeClass and @AfterClass annotations.

WHAT IS @BeforeClass?

@BeforeClass executes ONLY ONCE before all @Test methods.

Used for:

✓ Launch Browser
✓ Open Application
✓ Common Setup

------------------------------------------------------------------------------

WHAT IS @AfterClass?

@AfterClass executes ONLY ONCE after all @Test methods.

Used for:

✓ Close Browser
✓ Cleanup
✓ Release Resources

==============================================================================

FLOW

@BeforeClass

        ↓

@Test

@Test

@Test

        ↓

@AfterClass

==============================================================================

INTERVIEW QUESTION

Q. What is @BeforeClass?

Ans:

@BeforeClass executes once before all test methods.

------------------------------------------------------------

Q. What is @AfterClass?

Ans:

@AfterClass executes once after all test methods.

==============================================================================

*/

public class BeforeAfterClassDemo {

    @BeforeClass
    public void beforeClass() {

        System.out.println("Browser Launched");

    }

    @Test
    public void login() {

        System.out.println("Login");

    }

    @Test
    public void addEmployee() {

        System.out.println("Add Employee");

    }

    @Test
    public void logout() {

        System.out.println("Logout");

    }

    @AfterClass
    public void afterClass() {

        System.out.println("Browser Closed");

    }

}