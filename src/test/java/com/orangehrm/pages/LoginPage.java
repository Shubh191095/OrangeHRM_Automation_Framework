package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.base.BasePage;

/*
==============================================================================
CLASS NAME : LoginPage
==============================================================================

PURPOSE:
Represents the Login Page of OrangeHRM using Page Object Model (POM).

------------------------------------------------------------------------------
REAL-TIME SCENARIO

When a QA Automation Engineer creates a framework, every application page
should have its own Java class.

Example:

Login Page      -> LoginPage.java
Dashboard Page  -> DashboardPage.java
PIM Page        -> PIMPage.java
Admin Page      -> AdminPage.java

This follows the Page Object Model (POM).

------------------------------------------------------------------------------
JAVA CONCEPTS USED

1. Class
   -> LoginPage is a Java Class.

2. Inheritance
   -> LoginPage extends BasePage.
   -> It inherits common methods like type(), click(), isDisplayed().

3. Constructor
   -> Initializes the parent class using super(driver).

4. Encapsulation
   -> Locators are private to protect them from external access.

5. Method Reusability
   -> Common methods are reused from BasePage.

------------------------------------------------------------------------------
SELENIUM CONCEPTS USED

✓ Page Object Model (POM)

✓ By Locator

✓ WebDriver

✓ Explicit Wait

✓ Business Method

------------------------------------------------------------------------------
FRAMEWORK EXECUTION FLOW

TestNG
   │
   ▼
LoginTest
   │
   ▼
LoginPage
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

Q. Why LoginPage extends BasePage?

Ans:
To reuse common Selenium methods and avoid duplicate code.

Q. Why use POM?

Ans:
To improve maintainability, readability and reusability.

Q. Which Java concepts are used?

Ans:
Class
Object
Constructor
Inheritance
Encapsulation
Method

==============================================================================
*/

public class LoginPage extends BasePage {

    /*
    ==========================================================================
    LOCATORS

    Locators identify web elements.

    Interview Question:
    Q. Why are locators private?

    Ans:
    To achieve Encapsulation.
    Other classes should not directly modify page locators.
    ==========================================================================
    */

    private By username = By.name("username");

    private By password = By.name("password");

    private By loginButton = By.xpath("//button[@type='submit']");

    /*
    ==========================================================================
    CONSTRUCTOR

    Constructor executes automatically when object is created.

    LoginPage loginPage = new LoginPage(driver);

    Java Concept:
    Constructor
    Inheritance
    super()

    ==========================================================================
    */

    public LoginPage(WebDriver driver) {

        super(driver);

    }

    /*
    ==========================================================================
    ACTION METHOD

    PURPOSE:
    Enters username into Username textbox.

    Reuses BasePage.type()

    Interview:
    Why don't we write driver.findElement() here?

    Because BasePage already provides reusable methods.

    ==========================================================================
    */

    public void enterUsername(String user) {

        type(username, user);

    }

    /*
    ==========================================================================
    ACTION METHOD

    Enters Password.

    ==========================================================================
    */

    public void enterPassword(String pass) {

        type(password, pass);

    }

    /*
    ==========================================================================
    ACTION METHOD

    Click Login Button.

    ==========================================================================
    */

    public void clickLogin() {

        click(loginButton);

    }

    /*
    ==========================================================================
    BUSINESS METHOD

    Instead of calling

    enterUsername();
    enterPassword();
    clickLogin();

    individually,

    We combine everything into one reusable method.

    Java Concept:
    Method Abstraction

    Selenium Concept:
    Business Flow

    ==========================================================================
    */

    public void login(String user, String pass) {

        enterUsername(user);

        enterPassword(pass);

        clickLogin();

    }

}