package com.orangehrm.utilities;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

/*
==============================================================================
CLASS NAME : ExtentReportManager
==============================================================================

PURPOSE:
Creates and manages Extent HTML Reports.

------------------------------------------------------------------------------
WHAT IS EXTENT REPORT?

Extent Report is an HTML Report used in Selenium Automation.

It shows:

✓ Test Pass

✓ Test Fail

✓ Test Skip

✓ Execution Time

✓ Screenshot

✓ Exception

✓ System Information

------------------------------------------------------------------------------
REAL-TIME SCENARIO

Suppose 100 Test Cases execute.

Console:

PASS = 95

FAIL = 5

Console is difficult to read.

Extent Report generates a beautiful HTML Report.

------------------------------------------------------------------------------
JAVA CONCEPTS USED

1. Singleton Object

2. Static Variable

3. Static Method

4. File Handling

------------------------------------------------------------------------------
SELENIUM / TESTNG CONCEPTS

✓ Reporting

✓ Test Execution

✓ Screenshot Attachment

✓ Listener Integration

------------------------------------------------------------------------------
INTERVIEW QUESTIONS

Q1. What is Extent Report?

Ans:
Extent Report is a reporting library used to generate rich HTML reports
for Selenium Automation.

------------------------------------------------------------

Q2. Why Extent Report?

Ans:
It provides detailed execution reports including screenshots,
logs, execution time and test status.

==============================================================================

*/

public class ExtentReportManager {

    /*
    ==========================================================================
    Static ExtentReports Object

    Only one report should be created during execution.

    ==========================================================================
    */

    private static ExtentReports extent;

    /*
    ==========================================================================
    Create Report

    ==========================================================================
    */

    public static ExtentReports getReport() {

        if (extent == null) {

            String reportPath =
                    System.getProperty("user.dir")
                            + "/reports/OrangeHRM_Automation_Report.html";

            ExtentSparkReporter spark =
                    new ExtentSparkReporter(reportPath);

            spark.config().setReportName("OrangeHRM Automation Report");

            spark.config().setDocumentTitle("Automation Execution Report");

            extent = new ExtentReports();

            extent.attachReporter(spark);

            extent.setSystemInfo("Project", "OrangeHRM");

            extent.setSystemInfo("Framework", "Selenium + TestNG");

            extent.setSystemInfo("Language", "Java");

            extent.setSystemInfo("Tester", "Shubham");

        }

        return extent;

    }

    /*
    ==========================================================================
    Open Report Automatically

    ==========================================================================
    */

    public static void openReport() {

        try {

            File report = new File(

                    System.getProperty("user.dir")
                            + "/reports/OrangeHRM_Automation_Report.html"

            );

            Desktop.getDesktop().browse(report.toURI());

        }

        catch (IOException e) {

            e.printStackTrace();

        }

    }

}