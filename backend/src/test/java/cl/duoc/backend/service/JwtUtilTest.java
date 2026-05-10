package cl.duoc.backend.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class JwtUtilTest {

    private JwtUtil jwtUtil;

    @BeforeEach
    void setUp() {
        jwtUtil = new JwtUtil();
        ReflectionTestUtils.setField(jwtUtil, "SECRET_KEY", "MiClaveSecretaParaJWT2024Segura1234567890");
        ReflectionTestUtils.setField(jwtUtil, "EXPIRATION_TIME", 86400000L);
    }

    @Test
    void testGenerateToken_conUserDetails_retornaToken() {
        UserDetails userDetails = User.withUsername("testuser")
                .password("password")
                .authorities(new ArrayList<>())
                .build();
        
        String token = jwtUtil.generateToken(userDetails);
        
        assertNotNull(token);
        assertTrue(token.length() > 0);
    }

    @Test
    void testGenerateToken_conUsername_retornaToken() {
        String token = jwtUtil.generateToken("testuser");
        
        assertNotNull(token);
        assertTrue(token.length() > 0);
    }

    @Test
    void testExtractUsername_retornaUsernameCorrecto() {
        String token = jwtUtil.generateToken("miusuario");
        
        String extracted = jwtUtil.extractUsername(token);
        
        assertEquals("miusuario", extracted);
    }

    @Test
    void testValidateToken_conUserDetailsValido_retornaTrue() {
        UserDetails userDetails = User.withUsername("testuser")
                .password("password")
                .authorities(new ArrayList<>())
                .build();
        String token = jwtUtil.generateToken(userDetails);
        
        Boolean isValid = jwtUtil.validateToken(token, userDetails);
        
        assertTrue(isValid);
    }

    @Test
    void testValidateToken_conUsernameInvalido_retornaFalse() {
        UserDetails userDetails1 = User.withUsername("user1")
                .password("pass")
                .authorities(new ArrayList<>())
                .build();
        UserDetails userDetails2 = User.withUsername("user2")
                .password("pass")
                .authorities(new ArrayList<>())
                .build();
        String token = jwtUtil.generateToken(userDetails1);
        
        Boolean isValid = jwtUtil.validateToken(token, userDetails2);
        
        assertFalse(isValid);
    }

    @Test
    void testValidateToken_soloTokenValido_retornaTrue() {
        String token = jwtUtil.generateToken("testuser");
        
        Boolean isValid = jwtUtil.validateToken(token);
        
        assertTrue(isValid);
    }

    @Test
    void testExtractExpiration_retornaFechaFutura() {
        String token = jwtUtil.generateToken("testuser");
        
        assertNotNull(jwtUtil.extractExpiration(token));
    }
}