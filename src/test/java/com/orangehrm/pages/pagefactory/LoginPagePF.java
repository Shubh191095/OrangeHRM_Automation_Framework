package com.orangehrm.pages.pagefactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.orangehrm.base.BasePage;

/*
==============================================================================
CLASS NAME : LoginPagePF
==============================================================================

PURPOSE:
Represents the Login Page using Selenium PageFactory Design Pattern.

------------------------------------------------------------------------------
WHAT IS PAGEFACTORY?

PageFactory is an advanced implementation of the Page Object Model (POM).

Instead of locating elements using:

driver.findElement(By.name("username"));

PageFactory uses:

@FindBy(name = "username")

and initializes all elements using:

PageFactory.initElements(driver, this);

------------------------------------------------------------------------------
REAL-TIME SCENARIO

Large Selenium Automation Frameworks generally use:

✔ Page Object Model (POM)
✔ PageFactory
✔ @FindBy
✔ WebElement

because the code becomes cleaner and easier to maintain.

------------------------------------------------------------------------------
JAVA CONCEPTS USED

1. Class

2. Inheritance
   -> LoginPagePF extends BasePage

3. Constructor

4. Object

5. Encapsulation

------------------------------------------------------------------------------
SELENIUM CONCEPTS USED

✔ PageFactory

✔ @FindBy Annotation

✔ WebElement

✔ Business Methods

✔ POM

------------------------------------------------------------------------------
INTERVIEW QUESTIONS

Q1. What is PageFactory?

Ans:
PageFactory is a Selenium Design Pattern used to initialize
web elements using @FindBy annotation.

------------------------------------------------------------

Q2. Difference between By and @FindBy?

By
✔ Locator object
✔ Uses driver.findElement()

@FindBy
✔ Uses WebElement
✔ Cleaner code
✔ PageFactory initializes automatically

------------------------------------------------------------

Q3. Why PageFactory?

Ans:
Cleaner code
Better readability
Easy maintenance

==============================================================================
*/

public class LoginPagePF extends BasePage {

    /*
    ==========================================================================
    WEB ELEMENTS

    Instead of:

    By username = By.name("username");

    We use:

    @FindBy

    ==========================================================================
    */

    @FindBy(name = "username")
    private WebElement txtUsername;

    @FindBy(name = "password")
    private WebElement txtPassword;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement btnLogin;

    /*
    ==========================================================================
    CONSTRUCTOR

    super(driver)
        -> Initializes BasePage

    PageFactory.initElements()
        -> Initializes all @FindBy WebElements

    ==========================================================================
    */

    public LoginPagePF(WebDriver driver) {

        super(driver);

        PageFactory.initElements(driver, this);

    }

    /*
    ==========================================================================
    ACTION METHODS
    ==========================================================================
    */

    public void enterUsername(String username) {

        txtUsername.sendKeys(username);

    }

    public void enterPassword(String password) {

        txtPassword.sendKeys(password);

    }

    public void clickLogin() {

        btnLogin.click();

    }

    /*
    ==========================================================================
    BUSINESS METHOD

    Combines all login actions.

    ==========================================================================
    */

    public void login(String username, String password) {

        enterUsername(username);

        enterPassword(password);

        clickLogin();

    }

}