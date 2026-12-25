/**
 *  Java program to store numbers in Stack collection.
 */

package com.mycollections;

import java.util.Stack;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Create.
        Stack<Long> numbers = new Stack<>();

        // Add.
        numbers.push(6L);
        numbers.push(3L);
        numbers.push(1L);
        numbers.push(2L);
        numbers.push(3L);
        numbers.push(5L);
        numbers.push(1L);

        // Display.
        System.out.println(numbers); // Output: [6, 3, 1, 2, 3, 5, 1]

        // Update.
        numbers.push(4L);

        // Display.
        System.out.println(numbers); // Output: [6, 3, 1, 2, 3, 5, 1, 4]

        // Clear.
        numbers.clear();

    }
}