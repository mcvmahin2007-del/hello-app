package org.example;

public class uc4 {

        public static void main(String[] args) {

            String names;

            // Check if arguments are provided
            if (args.length > 0) {
                // Join all arguments with comma and space
                names = String.join(", ", args);
            } else {
                // Default value
                names = "World";
            }

            // Display greeting
            System.out.println("Hello, " + names + "!");
        }
    }


