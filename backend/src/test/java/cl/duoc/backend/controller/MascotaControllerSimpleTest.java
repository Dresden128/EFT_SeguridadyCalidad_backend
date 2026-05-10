package cl.duoc.backend.controller;

import cl.duoc.backend.model.Mascota;
import cl.duoc.backend.service.MascotaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MascotaControllerSimpleTest {

    @Mock
    private MascotaService mascotaService;

    @InjectMocks
    private MascotaController mascotaController;

    private Mascota mascota;

    @BeforeEach
    void setUp() {
        mascota = new Mascota();
        mascota.setId(1L);
        mascota.setNombre("Firulais");
        mascota.setEspecie("Perro");
        mascota.setEdad(2);
    }

    @Test
    void testListar_retornaListaMascotas() {
        List<Mascota> mascotas = Arrays.asList(mascota);
        when(mascotaService.listarTodas()).thenReturn(mascotas);

        ResponseEntity<List<Mascota>> response = mascotaController.listar();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
        assertEquals("Firulais", response.getBody().get(0).getNombre());
        verify(mascotaService, times(1)).listarTodas();
    }

    @Test
    void testListar_cuandoNoHayMascotas_retornaListaVacia() {
        when(mascotaService.listarTodas()).thenReturn(Arrays.asList());

        ResponseEntity<List<Mascota>> response = mascotaController.listar();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().isEmpty());
    }

    @Test
    void testBuscar_conParametros_retornaMascotasFiltradas() {
        List<Mascota> mascotas = Arrays.asList(mascota);
        when(mascotaService.buscarPorCriterios("Perro", null, null, null))
                .thenReturn(mascotas);

        ResponseEntity<List<Mascota>> response = mascotaController.buscar("Perro", null, null, null);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().size());
        verify(mascotaService, times(1)).buscarPorCriterios("Perro", null, null, null);
    }

    @Test
    void testBuscar_sinParametros_retornaTodos() {
        List<Mascota> mascotas = Arrays.asList(mascota);
        when(mascotaService.buscarPorCriterios(null, null, null, null))
                .thenReturn(mascotas);

        ResponseEntity<List<Mascota>> response = mascotaController.buscar(null, null, null, null);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(mascotaService, times(1)).buscarPorCriterios(null, null, null, null);
    }

    @Test
    void testObtenerPorId_existente_retornaMascota() {
        when(mascotaService.obtenerPorId(1L)).thenReturn(mascota);

        ResponseEntity<Mascota> response = mascotaController.obtener(1L);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1L, response.getBody().getId());
        assertEquals("Firulais", response.getBody().getNombre());
    }

    @Test
    void testObtenerPorId_noExistente_retorna404() {
        when(mascotaService.obtenerPorId(99L)).thenReturn(null);

        ResponseEntity<Mascota> response = mascotaController.obtener(99L);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());
    }

    @Test
    void testCrear_retornaMascotaCreada() {
        Mascota nuevaMascota = new Mascota();
        nuevaMascota.setNombre("Rex");
        nuevaMascota.setEspecie("Perro");
        
        when(mascotaService.guardar(any(Mascota.class))).thenReturn(nuevaMascota);

        ResponseEntity<Mascota> response = mascotaController.crear(nuevaMascota);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        verify(mascotaService, times(1)).guardar(nuevaMascota);
    }

    @Test
    void testActualizar_existente_retornaMascotaActualizada() {
        Mascota mascotaActualizada = new Mascota();
        mascotaActualizada.setNombre("Firulais Actualizado");
        
        when(mascotaService.obtenerPorId(1L)).thenReturn(mascota);
        when(mascotaService.guardar(any(Mascota.class))).thenReturn(mascotaActualizada);

        ResponseEntity<Mascota> response = mascotaController.actualizar(1L, mascotaActualizada);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(mascotaService, times(1)).obtenerPorId(1L);
        verify(mascotaService, times(1)).guardar(any(Mascota.class));
    }

    @Test
    void testActualizar_noExistente_retorna404() {
        Mascota mascotaActualizada = new Mascota();
        when(mascotaService.obtenerPorId(99L)).thenReturn(null);

        ResponseEntity<Mascota> response = mascotaController.actualizar(99L, mascotaActualizada);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        verify(mascotaService, never()).guardar(any());
    }

}