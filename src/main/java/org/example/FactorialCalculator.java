package org.example;

public class FactorialCalculator {
    /**
     * This method calculates the factorial of a given number using recursion.
     * @param n The number whose factorial is to be calculated. Assume n >= 0.
     * @return The factorial of the number n.
     */
    public int calculateFactorial(int n) {
        // TODO: Implement the recursive logic to calculate the factorial
        return 0; // Replace this with the correct return value
    }

    // Main method to test your function
    public static void main(String[] args) {
        FactorialCalculator calculator = new FactorialCalculator();
        int testInput = 5;
        System.out.println("Factorial of " + testInput + " is " + calculator.calculateFactorial(testInput));
    }
}
