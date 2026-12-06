package ua.lpnu.holovatyi.lab1;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BasicAdditionTest {
    @Test
    @DisplayName("BasicAddition")
    void addsTwoNumbersAndZero() {
        assertEquals(5, MathOps.sum(2, 3));
        assertEquals(7, MathOps.sum(7, 0));
    }

    @Test
    void greeterReturnsHelloWorld() {
        assertEquals("Hello, World!", Greeter.greet());
    }
}
