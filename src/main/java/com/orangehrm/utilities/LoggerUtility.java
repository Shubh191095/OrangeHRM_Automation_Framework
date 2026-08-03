package com.orangehrm.utilities;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/*
==============================================================================
CLASS NAME : LoggerUtility
==============================================================================

PURPOSE

Provides a common Log4j Logger object
for the entire Automation Framework.

==============================================================================

WHAT IS LOG4J?

Log4j is a Java logging framework used
to generate execution logs.

It helps us understand

✓ Test Execution

✓ Pass Steps

✓ Fail Steps

✓ Errors

✓ Exceptions

==============================================================================

WHY DO WE USE LOG4J?

Instead of writing

System.out.println()

we use

logger.info()

logger.error()

logger.warn()

logger.debug()

because logs are stored in a log file
and are easier to analyze.

==============================================================================

REAL TIME EXAMPLE

Browser Launched

↓

Application Opened

↓

Login Successful

↓

Employee Added

↓

Logout

↓

Browser Closed

==============================================================================

INTERVIEW QUESTIONS

Q1. What is Log4j?

Ans:

Log4j is a Java logging framework used
to generate execution logs.

------------------------------------------------------------

Q2. Why do we use Log4j?

Ans:

To maintain application execution logs
instead of using System.out.println().

------------------------------------------------------------

Q3. What are common Log Levels?

Ans:

INFO

WARN

ERROR

DEBUG

==============================================================================

*/

public class LoggerUtility {

    // Private Constructor
    // Prevents Object Creation

    private LoggerUtility() {

    }

    // Common Logger Object

    public static final Logger logger =
            LogManager.getLogger(LoggerUtility.class);

}