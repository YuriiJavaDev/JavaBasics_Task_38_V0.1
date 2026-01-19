# Party Access Logic (JavaBasics_Task_38_V0.1)

## 📖 Description
This project explores the **Associativity of Logical Operators**. It tests the admission logic for a private event by evaluating three mandatory conditions using the logical AND (`&&`) operator with different grouping strategies.

The primary goal is to verify that when using identical operators, the placement of parentheses does not affect the final boolean outcome, though it clarifies the evaluation order.

## 📋 Requirements Compliance
Task 38:
**Verify party admission criteria using multiple AND operators.**

**Requirements:**
- Declare `boolean` variables: `hasInvitation` (true), `dressCodeMet` (false), `passwordIsCorrect` (true).
- Create a primary `admitted` expression using `&&` between all variables.
- Create two additional expressions with different parentheses placement: `(A && B) && C` and `A && (B && C)`.
- Display all three results in the console.

## 🚀 Architectural Stack
- **Logical Associativity**: Demonstration of how `&&` behaves in long chains of conditions.
- **Boolean Conjunction**: Ensuring all mandatory requirements are met for a `true` result.
- **Clean Code Localization**: Codebase and documentation are fully localized in English.

## 🏗️ Implementation Details
- **Evaluation Consistency**: Demonstrates that `true && false && true` consistently evaluates to `false` regardless of grouping.
- **Clean Code**: Adheres to international naming conventions and descriptive console output standards.
- **Documentation**: Professional class-level headers and logic explanations.

## 🛠 Features
* **Strict Validation**: All conditions must be satisfied for access.
* **Associativity Test**: Confirms stable behavior of logical chains in Java.

## 📋 Expected result
```text
Access status (default evaluation): false
Access status (first two grouped): false
Access status (last two grouped): false
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Task_38_App.java # Main Entry Point & Access Logic

Code
```java
package com.yurii.pavlenko;

/**
 * Task_38_App: Party Access Logic.
 * Demonstrates the associativity of the logical AND (&&) operator
 * by comparing expressions with different grouping.
 */
public class Task_38_App {
    public static void main(String[] args) {
        // Entry conditions for the private party
        boolean hasInvitation = true;
        boolean dressCodeMet = false;
        boolean passwordIsCorrect = true;

        // 1. Basic expression without explicit grouping
        boolean admitted = hasInvitation && dressCodeMet && passwordIsCorrect;

        // 2. Grouping the first two conditions
        boolean admittedGroup1 = (hasInvitation && dressCodeMet) && passwordIsCorrect;

        // 3. Grouping the last two conditions
        boolean admittedGroup2 = hasInvitation && (dressCodeMet && passwordIsCorrect);

        // Output results to the console with descriptive labels
        System.out.println("Access status (default evaluation): " + admitted);
        System.out.println("Access status (first two grouped): " + admittedGroup1);
        System.out.println("Access status (last two grouped): " + admittedGroup2);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
