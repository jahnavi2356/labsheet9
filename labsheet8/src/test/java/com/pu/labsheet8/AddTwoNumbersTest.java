package com.pu.labsheet8;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
public class AddTwoNumbersTest {
    @Test
    void testAdd()
 {
        AddTwoNumbers calc = new AddTwoNumbers();
        int result = calc.add(2, 3);
        assertEquals(5, result, "Addition should return 5");
    }
    @Test
    void testSubtract() 
{
    	AddTwoNumbers calc = new AddTwoNumbers();
        int result = calc.subtract(2, 3);
        assertEquals(-1, result, "Subtraction should return -1");
    }
}