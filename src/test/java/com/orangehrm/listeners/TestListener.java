package com.orangehrm.listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.orangehrm.utilities.ExtentReportManager;
import com.orangehrm.utilities.ScreenshotUtility;

/*
==============================================================================
CLASS NAME : TestListener
==============================================================================

PURPOSE

Listen to TestNG execution events and update Extent Report.

------------------------------------------------------------------------------
WHAT IS A LISTENER?

ITestListener is a TestNG interface used to listen to different
test execution events.

Example:

Test Started

↓

Test Passed

↓

Test Failed

↓

Test Skipped

↓

Report Generated

------------------------------------------------------------------------------
REAL TIME SCENARIO

Instead of writing reporting code inside every Test Class,

we write it once inside Listener.

Benefits

✓ Centralized Reporting

✓ Screenshot on Failure

✓ Easy Maintenance

✓ Cleaner Framework

------------------------------------------------------------------------------
JAVA CONCEPTS USED

✓ Interface

✓ Method Overriding

✓ Polymorphism

------------------------------------------------------------------------------
TESTNG CONCEPTS

✓ ITestListener

✓ Test Events

✓ Reporting

------------------------------------------------------------------------------
INTERVIEW QUESTIONS

Q1. What is ITestListener?

Ans:

ITestListener is a TestNG interface used to listen
to different test execution events.

------------------------------------------------------------

Q2. Why use Listener?

Ans:

To perform common actions like reporting,
logging and screenshots without writing
duplicate code in every test class.

------------------------------------------------------------

Q3. What happens in onTestFailure()?

Ans:

When a test fails,

• Failure is logged

• Screenshot is captured

• Screenshot is attached to Extent Report

------------------------------------------------------------

Q4. Why extent.flush()?

Ans:

extent.flush() writes all execution details
to the HTML Report.

==============================================================================
*/

public class TestListener implements ITestListener {

    // Extent Report Object

    private ExtentReports extent = ExtentReportManager.getReport();

    // Extent Test Object

    private ExtentTest test;

    /*
    ==========================================================================
    EXECUTES BEFORE TEST STARTS
    ==========================================================================
    */

    @Override
    public void onTestStart(ITestResult result) {

        test = extent.createTest(result.getMethod().getMethodName());

    }

    /*
    ==========================================================================
    EXECUTES WHEN TEST PASSES
    ==========================================================================
    */

    @Override
    public void onTestSuccess(ITestResult result) {

        test.pass("Test Passed");

    }

    /*
    ==========================================================================
    EXECUTES WHEN TEST FAILS
    ==========================================================================
    */

    @Override
    public void onTestFailure(ITestResult result) {

        // Mark Test as Failed

        test.fail(result.getThrowable());

        try {

            // Get Driver Object from BaseTest

            Object currentClass = result.getInstance();

            WebDriver driver = (WebDriver) currentClass.getClass()
                    .getSuperclass()
                    .getDeclaredField("driver")
                    .get(currentClass);

            // Capture Screenshot

            String screenshotPath =
                    ScreenshotUtility.captureScreenshot(
                            driver,
                            result.getMethod().getMethodName());

            // Attach Screenshot to Report

            test.addScreenCaptureFromPath(screenshotPath);

        }

        catch (Exception e) {

            e.printStackTrace();

        }

    }

    /*
    ==========================================================================
    EXECUTES WHEN TEST IS SKIPPED
    ==========================================================================
    */

    @Override
    public void onTestSkipped(ITestResult result) {

        test.skip("Test Skipped");

    }

    /*
    ==========================================================================
    EXECUTES AFTER SUITE COMPLETES
    ==========================================================================
    */

    @Override
    public void onFinish(ITestContext context) {

        // Save Report

        extent.flush();

        // Open Report Automatically

        ExtentReportManager.openReport();

    }

}