package com.chuka.srms.util;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PasswordUtilTest {

    @Test
    void hashProducesBCryptFormat() {
        String h = PasswordUtil.hash("admin123");
        assertTrue(h.startsWith("$2"), "Hash should be BCrypt format (starts with $2)");
    }

    @Test
    void sameInputProducesDifferentHashesBecauseOfSalt() {
        String h1 = PasswordUtil.hash("secret");
        String h2 = PasswordUtil.hash("secret");
        assertNotEquals(h1, h2, "BCrypt should produce different hashes due to random salt");
        assertTrue(PasswordUtil.matches("secret", h1));
        assertTrue(PasswordUtil.matches("secret", h2));
    }

    @Test
    void matchesWorksCorrectly() {
        String hash = PasswordUtil.hash("myPass");
        assertTrue(PasswordUtil.matches("myPass", hash));
        assertFalse(PasswordUtil.matches("wrongPass", hash));
    }

    @Test
    void matchesNullSafely() {
        assertFalse(PasswordUtil.matches(null, "$2a$12$abcdefghijklmnopqrstuv"));
        assertFalse(PasswordUtil.matches("pass", null));
    }
}