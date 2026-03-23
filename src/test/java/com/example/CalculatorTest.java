package com.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
public class CalculatorTest {
    @Test
    public void testAdd() {
        Operations ops = new Operations();
        assertEquals(5, ops.add(2, 3));
    }
    @Test
    public void testSubtract() {
        Operations ops = new Operations();
        assertEquals(1, ops.subtract(3, 2));
    }
    @Test
    public void testMultiply() {
        AdvancedOperations adv = new AdvancedOperations();
        assertEquals(6, adv.multiply(2, 3));
    }
}
