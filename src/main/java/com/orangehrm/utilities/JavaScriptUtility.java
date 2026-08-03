package com.orangehrm.utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/*
==============================================================================
CLASS NAME : JavaScriptUtility
==============================================================================

PURPOSE:
Provides reusable JavaScript methods for Selenium Automation Framework.

------------------------------------------------------------------------------
REAL-TIME SCENARIO

Sometimes Selenium cannot interact with an element because of:

✓ Hidden Element
✓ Overlay
✓ Animation
✓ Dynamic Web Page
✓ Scroll Required

In such situations, JavaScriptExecutor is used.

------------------------------------------------------------------------------
JAVA CONCEPTS USED

1. Class
2. Constructor
3. Object
4. Type Casting
5. Method Reusability

------------------------------------------------------------------------------
SELENIUM CONCEPTS USED

✓ JavaScriptExecutor

✓ JavaScript Click

✓ Scroll

✓ Highlight Element

✓ DOM Manipulation

------------------------------------------------------------------------------
FRAMEWORK EXECUTION FLOW

Test Class
      │
      ▼
Page Class
      │
      ▼
JavaScriptUtility
      │
      ▼
Browser DOM

------------------------------------------------------------------------------
INTERVIEW QUESTIONS

Q1. What is JavaScriptExecutor?

Ans:
JavaScriptExecutor is an interface used to execute JavaScript commands
inside the browser.

------------------------------------------------------------

Q2. Why JavaScriptExecutor?

Ans:
When Selenium click() fails because of overlays, hidden elements,
or dynamic pages, JavaScriptExecutor is used.

------------------------------------------------------------

Q3. Why Type Casting?

Ans:
WebDriver interface does not contain executeScript() method.

So we cast:

(JavascriptExecutor) driver;

==============================================================================
*/

public class JavaScriptUtility {

    private WebDriver driver;

    private JavascriptExecutor js;

    /*
    ==========================================================================
    CONSTRUCTOR

    Initializes JavaScriptExecutor.

    ==========================================================================
    */

    public JavaScriptUtility(WebDriver driver) {

        this.driver = driver;

        this.js = (JavascriptExecutor) driver;

    }

    /*
    ==========================================================================
    JAVASCRIPT CLICK

    Used when normal Selenium click() fails.

    ==========================================================================
    */

    public void click(WebElement element) {

        js.executeScript("arguments[0].click();", element);

    }

    /*
    ==========================================================================
    SCROLL INTO VIEW

    Scrolls until the element becomes visible.

    ==========================================================================
    */

    public void scrollIntoView(WebElement element) {

        js.executeScript("arguments[0].scrollIntoView(true);", element);

    }

    /*
    ==========================================================================
    SCROLL TO BOTTOM

    ==========================================================================
    */

    public void scrollToBottom() {

        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

    }

    /*
    ==========================================================================
    SCROLL TO TOP

    ==========================================================================
    */

    public void scrollToTop() {

        js.executeScript("window.scrollTo(0,0);");

    }

    /*
    ==========================================================================
    HIGHLIGHT ELEMENT

    Useful while debugging automation.

    ==========================================================================
    */

    public void highlight(WebElement element) {

        js.executeScript(
                "arguments[0].style.border='3px solid red';",
                element);

    }

}