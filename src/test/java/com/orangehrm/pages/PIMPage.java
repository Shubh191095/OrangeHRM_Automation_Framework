package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.base.BasePage;

public class PIMPage extends BasePage {

    // ===========================
    // PIM Menu
    // ===========================

    private By pimMenu = By.xpath("//span[text()='PIM']");

    // ===========================
    // Add Employee
    // ===========================

    private By addEmployeeMenu = By.xpath("//a[text()='Add Employee']");

    private By firstName = By.name("firstName");

    private By middleName = By.name("middleName");

    private By lastName = By.name("lastName");

    private By employeeId =
            By.xpath("(//input[contains(@class,'oxd-input')])[5]");

    private By saveButton =
            By.xpath("//button[@type='submit']");

    // ===========================
    // Search Employee
    // ===========================

    private By employeeListMenu =
            By.xpath("//a[text()='Employee List']");

    private By searchEmployeeId =
            By.xpath("(//input[contains(@class,'oxd-input')])[2]");

    private By searchButton =
            By.xpath("//button[normalize-space()='Search']");

    // ===========================
    // Edit Employee
    // ===========================

    private By editButton =
    		By.xpath("(//i[contains(@class,'bi-pencil-fill')]/parent::button)[1]");

    // ===========================
    // Delete Employee
    // ===========================

    private By deleteButton =
    		By.xpath("(//i[contains(@class,'bi-trash')]/parent::button)[1]");

    // ===========================
    // Constructor
    // ===========================

    public PIMPage(WebDriver driver) {

        super(driver);

    }

    // ===========================
    // Open Add Employee Page
    // ===========================

    public void openAddEmployeePage() {

        System.out.println("Opening PIM Module...");

        click(pimMenu);

        pause();

        System.out.println("Opening Add Employee...");

        click(addEmployeeMenu);

        pause();

    }

    // ===========================
    // Add Employee
    // ===========================

    public void addEmployee(String first,
                            String middle,
                            String last,
                            String empId) {

        System.out.println("Entering First Name : " + first);

        type(firstName, first);

        pause();

        System.out.println("Entering Middle Name : " + middle);

        type(middleName, middle);

        pause();
        
        System.out.println("Entering Last Name : " + last);

        type(lastName, last);

        pause();

        System.out.println("Entering Employee ID : " + empId);

        type(employeeId, empId);

        pause();

        System.out.println("Click Save");

        click(saveButton);

        pause();

        System.out.println("========================================");
        System.out.println("Employee Added Successfully.");
        System.out.println("========================================");

    }

    // ===========================
    // Search Employee
    // ===========================

    public void searchEmployeeById(String empId) {

        System.out.println("========================================");
        System.out.println("Opening Employee List...");
        System.out.println("========================================");

        click(pimMenu);

        pause();

        click(employeeListMenu);

        pause();

        System.out.println("Searching Employee ID : " + empId);

        type(searchEmployeeId, empId);

        pause();

        System.out.println("Clicking Search Button...");

        click(searchButton);

        pause();

        System.out.println("========================================");
        System.out.println("Employee Search Completed.");
        System.out.println("========================================");

    }
    // ===========================
    // Edit Employee
    // ===========================

    public void editEmployee() {

        System.out.println("========================================");
        System.out.println("Opening Employee Edit Page...");
        System.out.println("========================================");

        click(editButton);

        pause();

        System.out.println("Employee Edit Page Opened.");

    }

    // ===========================
    // Delete Employee
    // ===========================

    public void deleteEmployee() {

        System.out.println("========================================");
        System.out.println("Deleting Employee...");
        System.out.println("========================================");

        click(deleteButton);

        pause();

        System.out.println("Delete Confirmation Popup Opened.");

    }

}