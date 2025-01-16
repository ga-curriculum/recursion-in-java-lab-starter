package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class FactorialCalculatorTest {
    @Test
    void testCalculateFactorial() {
        FactorialCalculator calculator = new FactorialCalculator();

        // Test cases
        assertEquals(1, calculator.calculateFactorial(0)); // 0! = 1
        assertEquals(1, calculator.calculateFactorial(1)); // 1! = 1
        assertEquals(120, calculator.calculateFactorial(5)); // 5! = 120
        assertEquals(5040, calculator.calculateFactorial(7)); // 7! = 5040
    }
}
