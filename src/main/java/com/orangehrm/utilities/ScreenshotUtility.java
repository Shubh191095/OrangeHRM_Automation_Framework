package com.orangehrm.utilities;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

/*
==============================================================================
CLASS NAME : ScreenshotUtility
==============================================================================

PURPOSE

Capture screenshots automatically whenever a Test Case fails.

------------------------------------------------------------------------------
WHAT IS SCREENSHOT?

A Screenshot captures the current browser screen
during test execution.

Screenshots are mainly captured when a test fails
to help identify the exact reason for failure.

------------------------------------------------------------------------------
REAL TIME SCENARIO

Test Execution

↓

Test Failed

↓

Capture Screenshot

↓

Save Screenshot

↓

Attach Screenshot to Extent Report

------------------------------------------------------------------------------
WHY DO WE USE SCREENSHOT?

✓ Easy Debugging

✓ Failure Analysis

✓ Evidence for Defects

✓ Better Automation Reports

------------------------------------------------------------------------------
JAVA CONCEPTS USED

✓ Static Method

✓ Exception Handling

✓ File Handling

------------------------------------------------------------------------------
SELENIUM CONCEPTS

✓ TakesScreenshot

✓ OutputType

✓ FileUtils

------------------------------------------------------------------------------
INTERVIEW QUESTIONS

Q1. Why do we capture screenshots?

Ans:

Screenshots help identify the exact application state
when the test fails.

------------------------------------------------------------

Q2. Which Selenium Interface is used?

Ans:

TakesScreenshot

------------------------------------------------------------

Q3. Which Apache Commons Class is used?

Ans:

FileUtils

==============================================================================

*/

public class ScreenshotUtility {

    /*
    ==========================================================================
    METHOD NAME : captureScreenshot()

    PURPOSE

    Capture Screenshot

            ↓

    Save Screenshot

            ↓

    Return Screenshot Path

    ==========================================================================
    */

    public static String captureScreenshot(WebDriver driver,
                                           String testName) {

        File sourceFile = ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        String destination =
                System.getProperty("user.dir")
                        + "/screenshots/"
                        + testName
                        + ".png";

        File destinationFile = new File(destination);

        try {

            FileUtils.copyFile(sourceFile, destinationFile);

        }

        catch (IOException e) {

            e.printStackTrace();

        }

        return destination;

    }

}