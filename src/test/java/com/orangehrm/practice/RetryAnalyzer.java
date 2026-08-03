package com.orangehrm.practice;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

/*
==============================================================================
CLASS NAME : RetryAnalyzer
==============================================================================

PURPOSE

Automatically retry failed test cases.

==============================================================================

WHAT IS RETRY ANALYZER?

Retry Analyzer is a TestNG feature that automatically
re-executes failed test methods.

Instead of marking the test as FAILED immediately,

↓

Retry Analyzer executes the failed test again.

==============================================================================

WHY DO WE USE RETRY ANALYZER?

Sometimes test cases fail because of:

✓ Slow Network

✓ Browser Delay

✓ Synchronization Issue

✓ Temporary Application Issue

Instead of failing immediately,

Retry Analyzer retries the failed test automatically.

==============================================================================

FLOW

Execute Test

        ↓

Test Failed

        ↓

Retry Attempt 1

        ↓

Retry Attempt 2

        ↓

If Still Failed

        ↓

Final Result = FAILED

==============================================================================

REAL TIME EXAMPLE

Login Test

↓

Network Delay

↓

Retry Login

↓

Login Successful

==============================================================================

INTERVIEW QUESTIONS

Q1. What is Retry Analyzer?

Ans:

Retry Analyzer is used to automatically
re-execute failed test cases.

------------------------------------------------------------

Q2. Which Interface is implemented?

Ans:

IRetryAnalyzer

------------------------------------------------------------

Q3. Why do we use Retry Analyzer?

Ans:

To handle temporary failures caused by

• Network Delay

• Browser Delay

• Synchronization Issues

==============================================================================

*/

public class RetryAnalyzer implements IRetryAnalyzer {

    // Current Retry Count

    private int retryCount = 0;

    // Maximum Retry Attempts

    private static final int maxRetryCount = 2;

    @Override
    public boolean retry(ITestResult result) {

        // Retry until maximum retry limit

        if (retryCount < maxRetryCount) {

            retryCount++;

            System.out.println("Retry Attempt : " + retryCount);

            return true;

        }

        // Stop Retrying

        return false;

    }

}