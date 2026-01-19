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