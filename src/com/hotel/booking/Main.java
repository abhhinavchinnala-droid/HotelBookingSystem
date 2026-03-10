package com.hotel.booking;

/**
 * UC2: Palindrome Check
 *
 * <p>This class demonstrates checking whether a hardcoded string is a palindrome.
 * The program prints the result to the console and then terminates.</p>
 *
 * Key Concepts:
 * - Class
 * - Main Method
 * - Static Keyword
 * - String
 * - Conditional Statements
 * - Console Output
 *
 * @author YourName
 * @version 1.0
 */
public class PalindromeCheck {

    public static void main(String[] args) {

        // Hardcoded string
        String str = "madam";

        // Reverse the string
        String reversed = new StringBuilder(str).reverse().toString();

        // Check if palindrome
        if (str.equals(reversed)) {
            System.out.println("The string \"" + str + "\" is a palindrome.");
        } else {
            System.out.println("The string \"" + str + "\" is NOT a palindrome.");
        }

        System.out.println("Program terminated.");
    }
}