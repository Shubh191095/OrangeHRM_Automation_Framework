package com.orangehrm.practice;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

/*
==============================================================================
CLASS NAME : SoftAssertDemo
==============================================================================

PURPOSE

Learn Soft Assertion in TestNG.

WHAT IS SOFT ASSERT?

Soft Assert validates expected and actual values.

If Assertion FAILS

↓

Execution DOES NOT Stop.

Remaining statements continue.

At the end we must write:

softAssert.assertAll();

Otherwise Test will PASS even if assertions fail.

==============================================================================

INTERVIEW QUESTION

Q. Difference between Hard Assert and Soft Assert?

Hard Assert

✓ Stops execution immediately.

Soft Assert

✓ Continues execution.
✓ assertAll() is mandatory.

==============================================================================
*/

public class SoftAssertDemo {

    @Test

    public void testSoftAssert() {

        SoftAssert softAssert = new SoftAssert();

        System.out.println("Step 1");

        // PASS
        softAssert.assertEquals("Admin", "Admin");

        System.out.println("Step 2");

        // PASS
        softAssert.assertTrue(true);

        System.out.println("Step 3");

        // Mandatory
        softAssert.assertAll();

    }

}