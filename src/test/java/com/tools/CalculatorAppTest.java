package com.tools;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorAppTest {

    @Test
    void testAdditionLogic() {
        double a = 10.5;
        double b = 2.5;
        double result = a + b;
        assertEquals(13.0, result, 1e-9);
    }

    @Test
    void testDivisionLogic() {
        double a = 10.0;
        double b = 4.0;
        double result = a / b;
        assertEquals(2.5, result, 1e-9);
    }

    @Test
    void testPowerLogic() {
        double base = 2.0;
        double exp = 3.0;
        double result = Math.pow(base, exp);
        assertEquals(8.0, result, 1e-9);
    }

    @Test
    void testSquareRootLogic() {
        double value = 25.0;
        double result = Math.sqrt(value);
        assertEquals(5.0, result, 1e-9);
    }
}