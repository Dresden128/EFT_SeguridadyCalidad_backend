package cl.duoc.backend.dto;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class LoginResponseTest {

    @Test
    void testConstructorYGettersSetters() {
        LoginResponse response = new LoginResponse("token123", "usuario", "ADMIN");
        
        assertEquals("token123", response.getToken());
        assertEquals("usuario", response.getUsername());
        assertEquals("ADMIN", response.getRol());
    }

    @Test
    void testSetters() {
        LoginResponse response = new LoginResponse("", "", "");
        response.setToken("newToken");
        response.setUsername("newUser");
        response.setRol("USER");

        assertEquals("newToken", response.getToken());
        assertEquals("newUser", response.getUsername());
        assertEquals("USER", response.getRol());
    }
}