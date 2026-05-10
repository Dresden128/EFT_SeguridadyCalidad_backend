package cl.duoc.backend.config;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

class SecurityConfigTest {

    private final SecurityConfig securityConfig = new SecurityConfig();

    @Test
    void testPasswordEncoder_createsBCryptEncoder() {
        PasswordEncoder encoder = securityConfig.passwordEncoder();
        
        assertNotNull(encoder);
        assertTrue(encoder instanceof BCryptPasswordEncoder);
    }

    @Test
    void testPasswordEncoder_encodesPassword() {
        PasswordEncoder encoder = securityConfig.passwordEncoder();
        String rawPassword = "miPassword123";
        
        String encodedPassword = encoder.encode(rawPassword);
        
        assertNotNull(encodedPassword);
        assertNotEquals(rawPassword, encodedPassword);
        assertTrue(encoder.matches(rawPassword, encodedPassword));
    }

    @Test
    void testPasswordEncoder_differentPasswordsGiveDifferentEncodings() {
        PasswordEncoder encoder = securityConfig.passwordEncoder();
        
        String encoded1 = encoder.encode("password123");
        String encoded2 = encoder.encode("password123");
        
        assertNotEquals(encoded1, encoded2);
    }
}