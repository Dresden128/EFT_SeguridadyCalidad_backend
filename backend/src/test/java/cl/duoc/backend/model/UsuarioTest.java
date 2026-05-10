package cl.duoc.backend.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UsuarioTest {

    @Test
    void testConstructorYGettersSetters() {
        Usuario usuario = new Usuario();
        usuario.setId(1L);
        usuario.setUsername("juanperez");
        usuario.setPassword("password123");
        usuario.setRol("USER");

        assertEquals(1L, usuario.getId());
        assertEquals("juanperez", usuario.getUsername());
        assertEquals("password123", usuario.getPassword());
        assertEquals("USER", usuario.getRol());
    }

    @Test
    void testConstructorConParametros() {
        Usuario usuario = new Usuario("admin", "admin123", "ADMIN");

        assertEquals("admin", usuario.getUsername());
        assertEquals("admin123", usuario.getPassword());
        assertEquals("ADMIN", usuario.getRol());
    }

    @Test
    void testEqualsYHashCode() {
        Usuario u1 = new Usuario();
        u1.setId(1L);
        Usuario u2 = new Usuario();
        u2.setId(1L);
        Usuario u3 = new Usuario();
        u3.setId(2L);

        assertEquals(u1, u2);
        assertNotEquals(u1, u3);
        assertEquals(u1.hashCode(), u2.hashCode());
    }

    @Test
    void testToString() {
        Usuario usuario = new Usuario("juan", "pass", "USER");
        String toString = usuario.toString();
        assertTrue(toString.contains("juan"));
    }
}