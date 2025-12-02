package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;


public class CalculatorTest {

    @Test
    void  testAddition() {
        assertEquals(15, Calculator.add(10,5));
    }

    @Test
    void testSubstraction() {
        assertEquals(15, Calculator.subtract(45, 30));
    }

    @Test
    void testMultiplication() {
        assertEquals(55, Calculator.multiply(5,11));
    }

    @Test
    void testDivision() {
        assertEquals(15, Calculator.divide(30,2));
    }
}

