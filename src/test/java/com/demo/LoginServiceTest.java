package com.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LoginServiceTest {
    private final LoginService service = new LoginService();

    @Test
    void testValidLogin() {
        String token = service.login("admin", "password123");

        assertNotNull(token);
        assertTrue(token.startsWith("TOKEN-"));
    }

    @Test
    void testWrongPassword() {
        assertNull(service.login("admin", "wrongpass"));
    }

    @Test
    void testEmptyInputs() {
        assertNull(service.login("", "password123"));
        assertNull(service.login(null, null));
    }

    @Test
    void testUserNotFound() {
        assertNull(service.login("unknown_user", "password123"));
    }
}
