package com.orangehrm.dataprovider;

import org.testng.annotations.DataProvider;

import com.orangehrm.utilities.ExcelUtility;

/*
==============================================================================
CLASS NAME : LoginDataProvider
==============================================================================

PURPOSE

This class provides Login Test Data from Excel file
using TestNG @DataProvider.

Instead of hardcoding Username and Password inside Java code,
test data is read dynamically from Excel.

------------------------------------------------------------------------------
WHAT IS @DataProvider?

@DataProvider is a TestNG Annotation.

It is used to execute the SAME Test Method
multiple times using DIFFERENT sets of test data.

------------------------------------------------------------------------------
EXECUTION FLOW

LoginData.xlsx
       │
       ▼
ExcelUtility
       │
       ▼
LoginDataProvider
       │
       ▼
@DataProvider
       │
       ▼
LoginTest
       │
       ▼
LoginPage
       │
       ▼
Browser Execution

------------------------------------------------------------------------------
REAL TIME EXAMPLE

Excel

Username     Password

Admin        admin123

Admin1       admin123

Admin2       admin123

↓

TestNG executes

Run 1 → Admin

Run 2 → Admin1

Run 3 → Admin2

------------------------------------------------------------------------------
JAVA CONCEPTS USED

✓ Class

✓ Object

✓ Two-Dimensional Array (Object[][])

✓ Loop

✓ Reusability

------------------------------------------------------------------------------
INTERVIEW QUESTIONS

Q1. What is @DataProvider?

Ans:
@DataProvider is a TestNG annotation used to provide
multiple sets of data to a single Test Method.

------------------------------------------------------------

Q2. Why do we use DataProvider?

Ans:
To separate Test Data from Test Logic and
support Data Driven Testing.

------------------------------------------------------------

Q3. Why Object[][] ?

Ans:
Because TestNG accepts multiple test data sets
in the form of a Two-Dimensional Object Array.

==============================================================================
*/

public class LoginDataProvider {

    /*
    ==========================================================================
    DATA PROVIDER METHOD

    This method reads complete Login Data
    from Excel and returns Object[][].

    ==========================================================================
    */

    @DataProvider(name = "loginData")

    public Object[][] getLoginData() {

        /*
        ----------------------------------------------------------------------

        Excel File Path

        user.dir

        Returns current project location.

        Example

        C:/Users/Shubham/eclipse-workspace/
        OrangeHRM_Automation_Framework

        ----------------------------------------------------------------------
        */

        String excelPath = System.getProperty("user.dir")
                + "/src/main/resources/testdata/LoginData.xlsx";

        /*
        ----------------------------------------------------------------------

        Open Excel

        LoginData.xlsx

        Sheet

        LoginData

        ----------------------------------------------------------------------
        */

        ExcelUtility excel = new ExcelUtility(excelPath, "LoginData");

        /*
        ----------------------------------------------------------------------

        Read Row Count

        Example

        Username Password

        Admin admin123

        Admin1 admin123

        Admin2 admin123

        Header Row = 0

        Data Rows = 3

        ----------------------------------------------------------------------
        */

        int rows = excel.getRowCount();

        /*
        ----------------------------------------------------------------------

        Read Total Columns

        Username

        Password

        Total = 2

        ----------------------------------------------------------------------
        */

        int cols = excel.getCellCount();

        /*
        ----------------------------------------------------------------------

        Create Two-Dimensional Array

        Object[][]

        {

          {"Admin","admin123"},

          {"Admin1","admin123"},

          {"Admin2","admin123"}

        }

        ----------------------------------------------------------------------
        */

        Object[][] data = new Object[rows][cols];

        /*
        ----------------------------------------------------------------------

        Read Complete Excel Data

        Why loop starts from Row 1?

        Because

        Row 0

        ↓

        Header

        Actual Test Data starts from Row 1.

        ----------------------------------------------------------------------
        */

        for (int i = 1; i <= rows; i++) {

            for (int j = 0; j < cols; j++) {

                data[i - 1][j] = excel.getCellData(i, j);

            }

        }

        /*
        ----------------------------------------------------------------------

        Always close Workbook.

        Best Practice

        Avoids

        ✓ Memory Leak

        ✓ File Lock

        ✓ Performance Issues

        ----------------------------------------------------------------------
        */

        excel.closeWorkbook();

        /*
        Return all Login Data
        to LoginTest.

        */

        return data;

    }

    /*
    ==========================================================================
    ADVANTAGES

    ✓ Data Driven Testing

    ✓ Reusable

    ✓ No Hardcoding

    ✓ Easy Maintenance

    ✓ Enterprise Framework Standard

    ==========================================================================
    */

    /*
    ==========================================================================
    MOST ASKED INTERVIEW QUESTIONS

    Q1. What is Data Driven Testing?

    Ans:
    Executing the same Test Case
    multiple times using different test data.

    ------------------------------------------------------------

    Q2. Why DataProvider?

    Ans:
    To execute one Test Method
    with multiple sets of test data.

    ------------------------------------------------------------

    Q3. Why Object[][]?

    Ans:
    TestNG accepts data in
    Two-Dimensional Object Array format.

    ------------------------------------------------------------

    Q4. Why ExcelUtility?

    Ans:
    To centralize Excel reading logic
    into one reusable class.

    ------------------------------------------------------------

    Q5. Why user.dir?

    Ans:
    It automatically gets the project path,
    so hardcoding file locations is avoided.

    ------------------------------------------------------------

    Q6. Why loop starts from Row 1?

    Ans:
    Because Row 0 contains Header,
    while actual test data starts from Row 1.

    ------------------------------------------------------------

    Q7. Explain the Data Driven Framework Flow.

    LoginData.xlsx

          ↓

    ExcelUtility

          ↓

    LoginDataProvider

          ↓

    @DataProvider

          ↓

    LoginTest

          ↓

    Browser Execution

    ==========================================================================
    */

}