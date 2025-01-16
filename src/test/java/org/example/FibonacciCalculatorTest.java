package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class FibonacciCalculatorTest {
    @Test
    void testCalculateFibonacci() {
        FibonacciCalculator calculator = new FibonacciCalculator();

        // Base cases
        assertEquals(0, calculator.calculateFibonacci(0)); // F(0) = 0
        assertEquals(1, calculator.calculateFibonacci(1)); // F(1) = 1

        // Recursive cases
        assertEquals(1, calculator.calculateFibonacci(2)); // F(2) = 1
        assertEquals(2, calculator.calculateFibonacci(3)); // F(3) = 2
        assertEquals(5, calculator.calculateFibonacci(5)); // F(5) = 5
        assertEquals(13, calculator.calculateFibonacci(7)); // F(7) = 13
        assertEquals(55, calculator.calculateFibonacci(10)); // F(10) = 55
    }
}
