package AdvancedJUnitTestingExercises;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CalculatorAAATest {

    Calculator calculator;

    @BeforeEach
    void setup() {
        calculator = new Calculator();
        System.out.println("Setup");
    }

    @AfterEach
    void teardown() {
        System.out.println("Teardown");
    }

    @Test
    void testAddition() {

        // Arrange
        int a = 10;
        int b = 20;

        // Act
        int result = calculator.add(a, b);

        // Assert
        assertEquals(30, result);
    }
}