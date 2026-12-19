package com.example.test_controller;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import com.example.controller.MyRestController;

public class controller_test {

    MyRestController controller = new MyRestController();

    @Test
    void validPassword() {
        String result = controller.passwordStrength("Password123!");
        assertEquals("Valid password :D", result);
    }
    
    @Test
    void passwordOnlyUppercase() {
        String result = controller.passwordStrength("PASSWORD");
        assertEquals(
            "Password is missing: lowercase letter, number, symbol",
            result
        );
    }

    @Test
    void passwordOnlyNumbers() {
        String result = controller.passwordStrength("9999999");
        assertEquals(
            "Password is missing: uppercase letter, lowercase letter, symbol",
            result
        );
    }

    @Test
    void passwordOnlySymbols() {
        String result = controller.passwordStrength("(?-?)");
        assertEquals(
            "Password is missing: uppercase letter, lowercase letter, number",
            result
        );
    }
}
