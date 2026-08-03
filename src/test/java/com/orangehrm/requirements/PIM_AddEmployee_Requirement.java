package com.orangehrm.requirements;

/*
==============================================================================
FEATURE NAME : Add Employee

MODULE : PIM (Personnel Information Management)

APPLICATION : OrangeHRM

AUTHOR : Shubham Rahate

PURPOSE

This document contains the complete requirement analysis for
the Add Employee functionality.

It includes

✔ Business Requirement

✔ Business Rules

✔ Preconditions

✔ Postconditions

✔ Test Scenarios

✔ Test Cases

✔ Automation Scope

✔ Interview Questions

NOTE

This class is for Requirement Documentation only.

No Selenium code should be written here.

==============================================================================
*/

public class PIM_AddEmployee_Requirement {

}

/*
==============================================================================
1. BUSINESS REQUIREMENT
==============================================================================

Requirement ID

PIM_001

------------------------------------------------------------------------------
Requirement

HR Admin should be able to add a new employee into the OrangeHRM system.

The system should store employee details successfully and generate
an employee record.

------------------------------------------------------------------------------
BUSINESS OBJECTIVE

To maintain employee information in a centralized HR Management System.

------------------------------------------------------------------------------
REAL TIME SCENARIO

Whenever a new employee joins the company,

HR logs into OrangeHRM

↓

Navigates to PIM

↓

Clicks on Add Employee

↓

Enters employee details

↓

Clicks Save

↓

Employee record is created successfully.

==============================================================================
*/

/*
==============================================================================
2. USER ROLE
==============================================================================

Primary User

✔ HR Admin

------------------------------------------------------------------------------
Responsibilities

✔ Add Employee

✔ Edit Employee

✔ Delete Employee

✔ Search Employee

==============================================================================
*/

/*
==============================================================================
3. PRECONDITIONS
==============================================================================

Before adding an employee, the following conditions must be satisfied.

✔ OrangeHRM application should be available.

✔ User should have valid login credentials.

✔ User should be logged in successfully.

✔ User should have HR Admin access.

✔ PIM module should be accessible.

==============================================================================
*/

/*
==============================================================================
4. POSTCONDITIONS
==============================================================================

After successful execution,

✔ Employee record should be created.

✔ Employee details should be stored in the system.

✔ Employee should be searchable from Employee List.

✔ Success message should be displayed.

==============================================================================
*/

/*
==============================================================================
5. BUSINESS RULES
==============================================================================

BR-01

First Name is mandatory.

------------------------------------------------------------

BR-02

Last Name is mandatory.

------------------------------------------------------------

BR-03

Employee ID should be unique.

------------------------------------------------------------

BR-04

After clicking Save,

Employee should be created successfully.

------------------------------------------------------------

BR-05

Newly added employee should be available in Employee Search.

==============================================================================
*/
/*
==============================================================================
6. TEST SCENARIOS
==============================================================================

TS-01

Verify Add Employee page opens successfully.

------------------------------------------------------------

TS-02

Verify employee can be added with valid details.

------------------------------------------------------------

TS-03

Verify mandatory field validation.

------------------------------------------------------------

TS-04

Verify unique Employee ID is generated or accepted.

------------------------------------------------------------

TS-05

Verify employee is successfully saved.

------------------------------------------------------------

TS-06

Verify success message is displayed.

------------------------------------------------------------

TS-07

Verify newly added employee can be searched.

------------------------------------------------------------

TS-08

Verify employee details are displayed correctly.

------------------------------------------------------------

TS-09

Verify Cancel button functionality.

------------------------------------------------------------

TS-10

Verify profile photo upload functionality.

==============================================================================
*/
/*
==============================================================================
7. AUTOMATION SCOPE
==============================================================================

The following functionalities will be automated.

✔ Login

✔ Navigate to PIM Module

✔ Open Add Employee Page

✔ Enter Employee Details

✔ Click Save

✔ Verify Success Message

✔ Search Newly Added Employee

✔ Verify Employee Details

✔ Logout

==============================================================================
*/

/*
==============================================================================
8. TEST CASES
==============================================================================

TC-01

Verify user can add a new employee with valid details.

Expected Result

Employee should be created successfully.

------------------------------------------------------------

TC-02

Verify mandatory field validation.

Expected Result

Validation message should be displayed.

------------------------------------------------------------

TC-03

Verify employee is searchable after creation.

Expected Result

Employee should appear in Employee List.

==============================================================================
*/

/*
==============================================================================
9. INTERVIEW QUESTIONS
==============================================================================

Q1. What was the business requirement?

Ans:

HR Admin should be able to create and maintain employee records
inside the OrangeHRM application.

------------------------------------------------------------

Q2. Which module did you automate?

Ans:

PIM Module.

------------------------------------------------------------

Q3. Which functionality did you automate?

Ans:

Add Employee

Search Employee

Edit Employee

Delete Employee

------------------------------------------------------------

Q4. What was your automation scope?

Ans:

Login

Navigate to PIM

Add Employee

Verify Success Message

Search Employee

Logout

==============================================================================
*/