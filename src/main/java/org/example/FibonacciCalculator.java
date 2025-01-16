package org.example;

public class FibonacciCalculator {
    /**
     * This method calculates the n-th Fibonacci number using recursion.
     * @param n The position of the Fibonacci number to calculate.
     * @return The n-th Fibonacci number.
     */
    public int calculateFibonacci(int n) {
        // TODO: Implement the recursive logic here
        return 0; // Replace with the correct result
    }

    // Main method to test the implementation
    public static void main(String[] args) {
        FibonacciCalculator calculator = new FibonacciCalculator();
        int testInput = 7; // You can change this to test different inputs
        System.out.println("Fibonacci number at position " + testInput + " is " + calculator.calculateFibonacci(testInput));
    }
}