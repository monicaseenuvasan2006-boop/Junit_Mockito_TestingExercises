package AdvancedJUnitTestingExercises;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CalculatorTest {

    Calculator calculator;

    @BeforeEach
    void setup() {
        calculator = new Calculator();
    }
     
    @DisplayName ("Verify Addition of Two Numbers")
    @Test
    void testAddition() {
        int result = calculator.add(10, 40);
        assertEquals(30, result);
        System.out.println("hello");

    }

    @Test
    void testSubtraction() {
        int result = calculator.subtract(20, 10);
        assertEquals(10, result);
    }

    @Disabled
    @Test
    void testMultiplication() {
        int result = calculator.multiply(5, 6);
        assertEquals(30, result);
        System.out.println("hello");
    }

    @Test
    void testEvenNumber() {
        boolean result = calculator.isEven(4);
        assertTrue(result);
    }
}
