package com.orangehrm.practice;

import org.testng.annotations.Test;

/*
==============================================================================
CLASS NAME : ExpectedExceptionsDemo
==============================================================================

PURPOSE

Learn expectedExceptions in TestNG.

WHAT IS expectedExceptions?

If the expected exception occurs,
the test is considered PASSED.

If no exception or a different exception occurs,
the test FAILS.

==============================================================================

INTERVIEW QUESTION

Q. What is expectedExceptions?

Ans:

expectedExceptions is used to verify that a test method
throws the expected exception.

==============================================================================
*/

public class ExpectedExceptionsDemo {

    @Test(expectedExceptions = ArithmeticException.class)

    public void divideNumbers() {

        System.out.println("Division Started");

        int result = 10 / 0;

        System.out.println(result);

    }

}