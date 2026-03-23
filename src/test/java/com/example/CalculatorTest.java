package com.example;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
public class CalculatorTest {
    @Test
    public void testAdd() {
        Operations ops = new Operations();
        assertEquals(5, ops.add(2, 3));
    }
}
