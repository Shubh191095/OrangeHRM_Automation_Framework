package com.orangehrm.constants;

/*
============================================================

Class Name : Constants

Purpose:
This class stores all constant values used in the framework.

Why do we use Constants Class?

1. Avoid hardcoding.
2. Centralized constant values.
3. Easy maintenance.
4. Improve code readability.
5. Reusable throughout the framework.

Real Time Example:

Instead of writing

driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

multiple times,

we write

FrameworkConstants.IMPLICIT_WAIT

and if the timeout changes from
10 to 20 seconds,
we update only one place.

Execution Flow

Constants
     ↓
DriverFactory
     ↓
BaseTest
     ↓
Test Classes

Interview Questions

Q1. What is Constants class?

Ans:
It is used to store fixed values which remain constant throughout the project.

------------------------------------------------------------

Q2. Difference between Constants and config.properties?

Constants
✔ Static
✔ Fixed values
✔ Compile time

config.properties

✔ Runtime configurable
✔ Browser
✔ URL
✔ Username
✔ Password

------------------------------------------------------------

Q3. Why static?

Ans:
Object creation is not required.

------------------------------------------------------------

Q4. Why final?

Ans:
Value cannot be modified.

------------------------------------------------------------

Q5. Why public?

Ans:
Accessible from all packages.

============================================================
*/

public class Constants {

    public static final int IMPLICIT_WAIT = 10;

    public static final int PAGE_LOAD_TIMEOUT = 20;

}