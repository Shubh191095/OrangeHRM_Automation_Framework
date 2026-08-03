package com.orangehrm.practice;

import org.testng.Assert;
import org.testng.annotations.Test;

/*
==============================================================================
CLASS NAME : HardAssertDemo
==============================================================================

PURPOSE

Understand how Hard Assert behaves when validation fails.

CONCEPT

PASS Case

Expected = Actual

↓

Execution Continues

------------------------------------------------------------

FAIL Case

Expected ≠ Actual

↓

Execution Stops Immediately

Remaining Statements are NOT Executed.

==============================================================================

INTERVIEW QUESTION

Q. What happens when Hard Assert fails?

Ans:

Current test method stops immediately.

Remaining code is skipped.

==============================================================================

*/

public class HardAssertDemo {

    @Test

    public void testHardAssert() {

        System.out.println("Step 1");

        // PASS

        Assert.assertEquals("Admin", "Admin");

        System.out.println("Step 2");

        // FAIL

        Assert.assertEquals("Admin", "Admin");

        System.out.println("Step 3");

    }

}