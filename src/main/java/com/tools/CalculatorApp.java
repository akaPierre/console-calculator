package com.tools;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CalculatorApp {

    public static void main(String[] args) {
        new CalculatorApp().run();
    }

    private void run() {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        Double currentResult = null; // for optional reuse

        System.out.println("==== Console Calculator ====");
        System.out.println("Simple calculator with basic operations.");
        System.out.println();

        while (running) {
            printMenu(currentResult);

            int choice = readInt(scanner, "Choose an option: ");

            switch (choice) {
                case 1 -> currentResult = performBinaryOperation(scanner, "Addition", '+');
                case 2 -> currentResult = performBinaryOperation(scanner, "Subtraction", '-');
                case 3 -> currentResult = performBinaryOperation(scanner, "Multiplication", '*');
                case 4 -> currentResult = performDivision(scanner);
                case 5 -> currentResult = performPower(scanner);
                case 6 -> currentResult = performSquareRoot(scanner);
                case 7 -> {
                    currentResult = null;
                    System.out.println("Current result cleared.");
                }
                case 0 -> {
                    running = false;
                    System.out.println("Exiting calculator. Goodbye!");
                }
                default -> System.out.println("Invalid option. Please try again.");
            }

            System.out.println();
        }

        scanner.close();
    }

    private void printMenu(Double currentResult) {
        System.out.println("------------------------------------------------");
        System.out.println("Current result: " + (currentResult == null ? "N/A" : currentResult));
        System.out.println("1) Addition (a + b)");
        System.out.println("2) Subtraction (a - b)");
        System.out.println("3) Multiplication (a * b)");
        System.out.println("4) Division (a / b)");
        System.out.println("5) Power (a ^ b)");
        System.out.println("6) Square root (√a)");
        System.out.println("7) Clear current result");
        System.out.println("0) Exit");
        System.out.println("------------------------------------------------");
    }

    private double performBinaryOperation(Scanner scanner, String opName, char symbol) {
        System.out.println("=== " + opName + " ===");
        double a = readDouble(scanner, "Enter first number: ");
        double b = readDouble(scanner, "Enter second number: ");

        double result;
        switch (symbol) {
            case '+' -> result = a + b;
            case '-' -> result = a - b;
            case '*' -> result = a * b;
            default -> throw new IllegalArgumentException("Unsupported operation: " + symbol);
        }

        System.out.println("Result: " + a + " " + symbol + " " + b + " = " + result);
        return result;
    }

    private double performDivision(Scanner scanner) {
        System.out.println("=== Division ===");
        double a = readDouble(scanner, "Enter dividend (a): ");
        double b;

        while (true) {
            b = readDouble(scanner, "Enter divisor (b): ");
            if (b == 0.0) {
                System.out.println("Error: Division by zero is not allowed. Please enter a non-zero divisor.");
            } else {
                break;
            }
        }

        double result = a / b;
        System.out.println("Result: " + a + " / " + b + " = " + result);
        return result;
    }

    private double performPower(Scanner scanner) {
        System.out.println("=== Power ===");
        double base = readDouble(scanner, "Enter base (a): ");
        double exponent = readDouble(scanner, "Enter exponent (b): ");

        double result = Math.pow(base, exponent);
        System.out.println("Result: " + base + " ^ " + exponent + " = " + result);
        return result;
    }

    private double performSquareRoot(Scanner scanner) {
        System.out.println("=== Square Root ===");
        double value;

        while (true) {
            value = readDouble(scanner, "Enter a non-negative number: ");
            if (value < 0) {
                System.out.println("Error: Cannot compute square root of a negative number. Try again.");
            } else {
                break;
            }
        }

        double result = Math.sqrt(value);
        System.out.println("Result: √" + value + " = " + result);
        return result;
    }

    /**
     * Reads an int from Scanner with prompt, handling invalid input.
     */
    private int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String line = scanner.nextLine().trim();
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer. Please try again.");
            }
        }
    }

    /**
     * Reads a double from Scanner with prompt, handling invalid input.
     */
    private double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String line = scanner.nextLine().trim();
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }
}