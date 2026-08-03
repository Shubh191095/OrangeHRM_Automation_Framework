package com.orangehrm.base;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.orangehrm.utilities.WaitUtility;

/*
==============================================================================
CLASS NAME : BasePage
==============================================================================

PURPOSE:
BasePage contains common methods that are shared by all Page Object classes.

BENEFITS:

1. Avoids duplicate code.

2. Improves reusability.

3. Keeps page classes clean.

4. Follows OOP inheritance.

==============================================================================

*/

public class BasePage {

    protected WebDriver driver;
    protected WaitUtility waitUtility;

    // Constructor
    public BasePage(WebDriver driver) {

        this.driver = driver;
        this.waitUtility = new WaitUtility(driver);

    }

    // Common method to enter text
    protected void type(By locator, String text) {

        waitUtility.waitForVisibility(locator).clear();
        waitUtility.waitForVisibility(locator).sendKeys(text);

    }

    // Common method to click element
    protected void click(By locator) {

    	  waitUtility.waitForClickable(locator).click();

    }

    // Common method to check element visibility
    protected boolean isDisplayed(By locator) {

        WebElement element = waitUtility.waitForVisibility(locator);

        return element.isDisplayed();

    }

    /*
    ==========================================================================
    METHOD : pause()

    PURPOSE

    Pause execution for 2 seconds.

    WHY?

    Used only for Learning Mode so that each Selenium action
    is visible on the browser.

    NOTE

    Never use Thread.sleep() in Production Framework.

    Production projects use Explicit Wait instead.

    ==========================================================================
    */

    protected void pause() {

        try {

            Thread.sleep(2000);

        }

        catch (InterruptedException e) {

            e.printStackTrace();

        }

    }

}