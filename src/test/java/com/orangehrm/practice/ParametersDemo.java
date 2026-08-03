package com.orangehrm.practice;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

/*
==============================================================================
CLASS NAME : ParametersDemo
==============================================================================

PURPOSE

Learn @Parameters in TestNG.

WHAT IS @Parameters?

@Parameters receives values from testng.xml.

==============================================================================

INTERVIEW QUESTION

Q. Why use @Parameters?

Ans:
To pass values from testng.xml to Test Class.

==============================================================================
*/

public class ParametersDemo {

    @Parameters({"username","password"})

    @Test

    public void login(String username, String password) {

        System.out.println("Username : " + username);

        System.out.println("Password : " + password);

    }

}