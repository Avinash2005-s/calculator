package com.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ArithmeticTest {
    Arithmetic calc = new Arithmetic();

    @Test
    void testAdd() { assertEquals(10, calc.add(6, 4)); }

    @Test
    void testSubtract() { assertEquals(2, calc.subtract(6, 4)); }

    @Test
    void testMultiply() { assertEquals(24, calc.multiply(6, 4)); }

    @Test
    void testDivide() { assertEquals(2, calc.divide(8, 4)); }
}
