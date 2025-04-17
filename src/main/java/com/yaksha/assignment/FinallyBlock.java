package com.yaksha.assignment;

import java.io.File;
import java.io.IOException;

public class FinallyBlock {

    public static void main(String[] args) {
        // Task 1: Implement Finally Block for ArithmeticException
        try {
            int result = 10 / 0; // This will throw ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println("Exception caught: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed: Cleaning up after ArithmeticException.");
        }

        // Task 2: Implement Finally Block for IOException
        try {
            String path = "non_existent_file.txt";
            File file = new File(path);
            if (!file.exists()) {
                throw new IOException("File not found: " + path);
            }
        } catch (IOException e) {
            System.out.println("Exception caught: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed: Cleaning up after IOException.");
        }
    }
}
