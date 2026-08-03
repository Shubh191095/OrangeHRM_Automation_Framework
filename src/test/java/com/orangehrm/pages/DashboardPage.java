package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.base.BasePage;

/*
==============================================================================
CLASS NAME : DashboardPage
==============================================================================

PURPOSE:
Represents the Dashboard Page after successful login.

------------------------------------------------------------------------------
REAL-TIME SCENARIO

Once a user logs in successfully, OrangeHRM redirects to Dashboard.

This class is responsible for validating that login was successful.

------------------------------------------------------------------------------
JAVA CONCEPTS USED

1. Class
   -> DashboardPage is a Java Class.

2. Inheritance
   -> DashboardPage extends BasePage.

3. Constructor
   -> Calls parent constructor using super(driver).

4. Encapsulation
   -> Dashboard locator is private.

------------------------------------------------------------------------------
SELENIUM CONCEPTS USED

✓ Page Object Model (POM)

✓ Explicit Wait

✓ By Locator

✓ Assertion Support

------------------------------------------------------------------------------
FRAMEWORK EXECUTION FLOW

LoginTest
      │
      ▼
DashboardPage
      │
      ▼
BasePage
      │
      ▼
WaitUtility
      │
      ▼
WebDriver

------------------------------------------------------------------------------
INTERVIEW QUESTIONS

Q1. Why create DashboardPage?

Ans:
Each application page should have its own Page Object class.

------------------------------------------------------

Q2. Why verify Dashboard after Login?

Ans:
Because Dashboard is the landing page after successful login.

------------------------------------------------------

Q3. Why extend BasePage?

Ans:
To reuse common Selenium methods like click(), type() and isDisplayed().

==============================================================================
*/

public class DashboardPage extends BasePage {

    /*
    ==========================================================================
    LOCATOR

    Dashboard Heading

    HTML:

    <h6>Dashboard</h6>

    We identify it using XPath.

    ==========================================================================
    */

    private By dashboardHeading = By.xpath("//h6[text()='Dashboard']");

    /*
    ==========================================================================
    CONSTRUCTOR

    Java Concept:
    Constructor
    Inheritance
    super()

    ==========================================================================
    */

    public DashboardPage(WebDriver driver) {

        super(driver);

    }

    /*
    ==========================================================================
    BUSINESS METHOD

    PURPOSE:
    Verify Dashboard page is displayed.

    RETURN TYPE:
    boolean

    Why boolean?

    Because Dashboard can either be displayed
    or not displayed.

    Used in Assertion.

    ==========================================================================
    */

    public boolean isDashboardDisplayed() {

        return isDisplayed(dashboardHeading);

    }

}