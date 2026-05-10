package cl.duoc.backend.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MascotaTest {

    @Test
    void testConstructorYGettersSetters() {
        Mascota mascota = new Mascota();
        mascota.setId(1L);
        mascota.setNombre("Firulais");
        mascota.setEspecie("Perro");
        mascota.setRaza("Labrador");
        mascota.setEdad(2);
        mascota.setGenero("Macho");
        mascota.setUbicacion("Santiago");
        mascota.setFoto("foto.jpg");
        mascota.setDisponible(true);
        mascota.setDescripcion("Perro amigable");

        assertEquals(1L, mascota.getId());
        assertEquals("Firulais", mascota.getNombre());
        assertEquals("Perro", mascota.getEspecie());
        assertEquals("Labrador", mascota.getRaza());
        assertEquals(2, mascota.getEdad());
        assertEquals("Macho", mascota.getGenero());
        assertEquals("Santiago", mascota.getUbicacion());
        assertEquals("foto.jpg", mascota.getFoto());
        assertTrue(mascota.getDisponible());
        assertEquals("Perro amigable", mascota.getDescripcion());
    }

    @Test
    void testConstructorConParametros() {
        Mascota mascota = new Mascota("Rex", "Perro", "Pastor", 3, "Macho", "Viña", "rex.jpg", "Guardian");

        assertEquals("Rex", mascota.getNombre());
        assertEquals("Perro", mascota.getEspecie());
        assertEquals("Pastor", mascota.getRaza());
        assertEquals(3, mascota.getEdad());
        assertEquals("Macho", mascota.getGenero());
        assertEquals("Viña", mascota.getUbicacion());
        assertEquals("rex.jpg", mascota.getFoto());
        assertEquals("Guardian", mascota.getDescripcion());
        assertTrue(mascota.getDisponible());
    }

    @Test
    void testEqualsYHashCode() {
        Mascota m1 = new Mascota();
        m1.setId(1L);
        Mascota m2 = new Mascota();
        m2.setId(1L);
        Mascota m3 = new Mascota();
        m3.setId(2L);

        assertEquals(m1, m2);
        assertNotEquals(m1, m3);
        assertEquals(m1.hashCode(), m2.hashCode());
    }

    @Test
    void testToString() {
        Mascota mascota = new Mascota();
        mascota.setId(1L);
        mascota.setNombre("Firulais");
        
        String toString = mascota.toString();
        assertTrue(toString.contains("Firulais"));
        assertTrue(toString.contains("id=1"));
    }
}