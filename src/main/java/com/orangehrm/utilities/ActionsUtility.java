package com.orangehrm.utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

/*
==============================================================================
CLASS NAME : ActionsUtility
==============================================================================

PURPOSE:
Provides reusable mouse and keyboard actions for Selenium automation.

------------------------------------------------------------------------------
REAL-TIME SCENARIO

Many web applications require advanced user interactions such as:

✓ Mouse Hover
✓ Right Click
✓ Double Click
✓ Drag and Drop
✓ Keyboard Operations

Instead of writing Actions class code in every Page,
we keep everything inside one reusable utility class.

------------------------------------------------------------------------------
JAVA CONCEPTS USED

1. Class
2. Constructor
3. Object
4. Method Reusability
5. Encapsulation

------------------------------------------------------------------------------
SELENIUM CONCEPTS USED

✓ Actions Class

✓ Mouse Hover

✓ Right Click

✓ Double Click

✓ Drag and Drop

✓ Keyboard Actions

------------------------------------------------------------------------------
INTERVIEW QUESTIONS

Q1. What is Actions Class?

Ans:
Actions class is used to perform advanced mouse and keyboard operations.

------------------------------------------------------------

Q2. Why ActionsUtility?

Ans:
To avoid duplicate Actions code and improve framework reusability.

------------------------------------------------------------

Q3. Difference between click() and Actions click()?

driver.click()
→ Normal click

Actions.click()
→ Advanced user interaction

==============================================================================
*/

public class ActionsUtility {

    private WebDriver driver;

    private Actions actions;

    /*
    ==========================================================================
    CONSTRUCTOR

    Initializes Actions class.

    ==========================================================================
    */

    public ActionsUtility(WebDriver driver) {

        this.driver = driver;

        this.actions = new Actions(driver);

    }

    /*
    ==========================================================================
    MOUSE HOVER

    ==========================================================================
    */

    public void mouseHover(WebElement element) {

        actions.moveToElement(element).perform();

    }

    /*
    ==========================================================================
    DOUBLE CLICK

    ==========================================================================
    */

    public void doubleClick(WebElement element) {

        actions.doubleClick(element).perform();

    }

    /*
    ==========================================================================
    RIGHT CLICK

    ==========================================================================
    */

    public void rightClick(WebElement element) {

        actions.contextClick(element).perform();

    }

}	