package com.orangehrm.practice;

import org.testng.annotations.Test;

/*
==============================================================================
CLASS NAME : TimeoutDemo
==============================================================================

PURPOSE

Learn timeout in TestNG.

WHAT IS TIMEOUT?

timeout specifies the maximum execution time for a test method.

If the test exceeds the specified time,

↓

Test FAILS.

==============================================================================

INTERVIEW QUESTION

Q. What is timeout?

Ans:

timeout defines the maximum time allowed
for a test method to execute.

==============================================================================
*/

public class TimeoutDemo {

    @Test(timeOut = 3000)

    public void login() throws InterruptedException {

        System.out.println("Login Started");

        Thread.sleep(2000);

        System.out.println("Login Completed");

    }

}