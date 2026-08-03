package com.orangehrm.utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/*
==============================================================================
CLASS NAME : ExcelUtility
==============================================================================

PURPOSE

This utility class is responsible for reading Excel (.xlsx) files
using Apache POI.

Instead of hardcoding test data inside Java code,
we store data inside Excel files.

This class provides reusable methods for reading:

✓ Row Count
✓ Column Count
✓ Cell Data

------------------------------------------------------------------------------
WHY DO WE USE EXCEL?

Without Excel

login("Admin","admin123");

Only one test data.

------------------------------------------------------------

With Excel

Username      Password

Admin         admin123

Admin1        admin123

Admin2        admin123

Unlimited test data can be executed without changing Java code.

------------------------------------------------------------------------------
WHAT IS DATA DRIVEN TESTING?

Data Driven Testing means executing the same Test Case
multiple times using different input data.

The Test Logic remains same.

Only Test Data changes.

------------------------------------------------------------------------------
EXECUTION FLOW

LoginData.xlsx

        │

        ▼

ExcelUtility

        │

        ▼

@DataProvider

        │

        ▼

LoginTest

        │

        ▼

Browser Execution

------------------------------------------------------------------------------
REAL TIME PROJECT SCENARIO

Business Team

        │

        ▼

Provides Excel File

        │

        ▼

QA Team

        │

        ▼

Automation Framework

        │

        ▼

Reads Excel Data

        │

        ▼

Executes Hundreds of Test Cases

------------------------------------------------------------------------------
JAVA CONCEPTS USED

✓ Class

✓ Object

✓ Constructor

✓ File Handling

✓ Exception Handling

✓ Reusability

✓ Encapsulation

------------------------------------------------------------------------------
APACHE POI ARCHITECTURE

Workbook

    │

    ├── Sheet

    │      │

    │      ├── Row

    │      │      │

    │      │      └── Cell

------------------------------------------------------------

Workbook

↓

LoginData.xlsx

Sheet

↓

LoginData

Row

↓

Admin    admin123

Cell

↓

Admin

------------------------------------------------------------------------------
APACHE POI CLASSES USED

✓ XSSFWorkbook

✓ XSSFSheet

✓ Row

✓ Cell

✓ DataFormatter

------------------------------------------------------------------------------
INTERVIEW QUESTIONS

Q1. What is Apache POI?

Ans:

Apache POI is a Java Library used to read and write
Microsoft Excel files.

------------------------------------------------------------

Q2. Why Apache POI?

Ans:

Because Selenium itself cannot read Excel files.

Apache POI provides Excel support.

------------------------------------------------------------

Q3. Difference between HSSF and XSSF?

HSSF

↓

.xls

Old Excel

----------------------------

XSSF

↓

.xlsx

New Excel

Our framework uses XSSF because
we use .xlsx files.

==============================================================================
*/

public class ExcelUtility {

    private XSSFWorkbook workbook;

    private XSSFSheet sheet;

    /*
    ==========================================================================
    CONSTRUCTOR

    PURPOSE

    Automatically opens the Excel file
    whenever an ExcelUtility object is created.

    ==========================================================================
    */

    public ExcelUtility(String excelPath, String sheetName) {

        try {

            FileInputStream fis = new FileInputStream(excelPath);

            workbook = new XSSFWorkbook(fis);

            sheet = workbook.getSheet(sheetName);

        }

        catch (IOException e) {

            throw new RuntimeException("Unable to read Excel File.", e);

        }

    }

    /*
    ==========================================================================
    GET ROW COUNT

    PURPOSE

    Returns total number of data rows.

    Header Row is Row 0.

    Example

    Username    Password

    Row 0

    Admin       admin123

    Row 1

    Admin1      admin123

    Row 2

    getLastRowNum()

    Returns

    2

    ==========================================================================
    */

    public int getRowCount() {

        return sheet.getLastRowNum();

    }

    /*
    ==========================================================================
    GET CELL COUNT

    PURPOSE

    Returns total number of columns
    present inside Header Row.

    Example

    Username

    Password

    Total Columns

    2

    ==========================================================================
    */

    public int getCellCount() {

        return sheet.getRow(0).getLastCellNum();

    }
    
    /*
    ==========================================================================
    GET CELL DATA

    PURPOSE

    Reads a particular cell value from Excel.

    Example

    Excel

    Username      Password

    Admin         admin123

    If

    row = 1

    column = 0

    Output

    Admin

    ==========================================================================
    */

    public String getCellData(int rowNum, int cellNum) {

        Row row = sheet.getRow(rowNum);

        Cell cell = row.getCell(cellNum);

        /*
        ------------------------------------------------------------

        WHY DATAFORMATTER?

        Without DataFormatter

        Excel Value

        100

        Java Reads

        100.0

        ----------------------------

        With DataFormatter

        100

        Works for

        ✓ Text

        ✓ Number

        ✓ Date

        ✓ Boolean

        ------------------------------------------------------------
        */

        DataFormatter formatter = new DataFormatter();

        return formatter.formatCellValue(cell);

    }

    /*
    ==========================================================================
    CLOSE WORKBOOK

    PURPOSE

    Releases memory and closes the Excel file.

    ==========================================================================
    */

    public void closeWorkbook() {

        try {

            workbook.close();

        }

        catch (IOException e) {

            e.printStackTrace();

        }

    }

    /*
    ==========================================================================
    BEST PRACTICES

    ✓ Keep test data separate from Java code.

    ✓ Always close Workbook after execution.

    ✓ Store Excel inside src/main/resources/testdata.

    ✓ Never hardcode usernames and passwords inside test methods.

    ✓ Use DataProvider to supply Excel data to TestNG.

    ==========================================================================
    */

    /*
    ==========================================================================
    COMMON MISTAKES

    ❌ Forgetting to close Workbook.

    ❌ Wrong Sheet Name.

    ❌ Wrong File Path.

    ❌ Reading Header Row as Test Data.

    ❌ Hardcoding Excel Paths.

    ==========================================================================
    */

    /*
    ==========================================================================
    REAL-TIME PROJECT USAGE

    Excel Files generally contain:

    ✓ Login Data

    ✓ Employee Details

    ✓ Customer Details

    ✓ Payment Data

    ✓ Search Data

    ✓ Negative Test Data

    Business Team updates Excel.

    Automation Framework reads it automatically.

    No Java code changes are required.

    ==========================================================================
    */

    /*
    ==========================================================================
    MOST ASKED INTERVIEW QUESTIONS

    Q1. What is Apache POI?

    Ans:
    Apache POI is a Java library used to read and write Microsoft Excel files.

    ------------------------------------------------------------

    Q2. Why Data Driven Testing?

    Ans:
    To execute the same test with multiple sets of test data.

    ------------------------------------------------------------

    Q3. Why DataFormatter?

    Ans:
    It converts every Excel cell value into String format
    irrespective of the original data type.

    ------------------------------------------------------------

    Q4. Why FileInputStream?

    Ans:
    To open and read the physical Excel file from disk.

    ------------------------------------------------------------

    Q5. Difference between Workbook and Sheet?

    Workbook
    → Entire Excel file.

    Sheet
    → One page inside the Workbook.

    ------------------------------------------------------------

    Q6. Difference between Row and Cell?

    Row
    → Horizontal data.

    Cell
    → Individual value.

    ------------------------------------------------------------

    Q7. Why close Workbook?

    Ans:
    To avoid memory leaks and file locking issues.

    ------------------------------------------------------------

    Q8. Why ExcelUtility?

    Ans:
    To centralize all Excel operations into one reusable class.

    ------------------------------------------------------------

    Q9. Why not hardcode test data?

    Ans:
    Hardcoded data is difficult to maintain.
    Excel makes maintenance easy.

    ------------------------------------------------------------

    Q10. Explain Data Driven Framework.

    Ans:

    Excel

       ↓

    ExcelUtility

       ↓

    DataProvider

       ↓

    TestNG

       ↓

    LoginTest

       ↓

    Browser Execution

    ==========================================================================
    */

}