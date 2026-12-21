package com.chuka.srms.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PasswordUtilTest {

    @Test
    void hashProducesDifferentValuesForDifferentInputs() {
        String h1 = PasswordUtil.hash("admin123");
        String h2 = PasswordUtil.hash("student123");
        assertNotEquals(h1, h2);
    }

    @Test
    void sameInputAlwaysProducesSameHash() {
        assertEquals(PasswordUtil.hash("secret"), PasswordUtil.hash("secret"));
    }

    @Test
    void matchesWorksCorrectly() {
        String hash = PasswordUtil.hash("myPass");
        assertTrue(PasswordUtil.matches("myPass", hash));
        assertFalse(PasswordUtil.matches("wrongPass", hash));
    }
}