package cl.duoc.backend.service;

import cl.duoc.backend.model.Mascota;
import cl.duoc.backend.repository.MascotaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MascotaServiceTest {

    @Mock
    private MascotaRepository mascotaRepository;

    @InjectMocks
    private MascotaService mascotaService;

    private Mascota mascota;

    @BeforeEach
    void setUp() {
        mascota = new Mascota();
        mascota.setId(1L);
        mascota.setNombre("Firulais");
        mascota.setEspecie("Perro");
        mascota.setEdad(2);
        mascota.setDisponible(true);
    }

    @Test
    void testListarTodas_retornaSoloDisponibles() {
        List<Mascota> mascotas = Arrays.asList(mascota);
        when(mascotaRepository.findByDisponibleTrue()).thenReturn(mascotas);

        List<Mascota> result = mascotaService.listarTodas();
        
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Firulais", result.get(0).getNombre());
        verify(mascotaRepository, times(1)).findByDisponibleTrue();
    }

    @Test
    void testObtenerPorId_existente_retornaMascota() {
        when(mascotaRepository.findById(1L)).thenReturn(Optional.of(mascota));

        Mascota result = mascotaService.obtenerPorId(1L);
        
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("Firulais", result.getNombre());
    }

    @Test
    void testObtenerPorId_noExistente_retornaNull() {
        when(mascotaRepository.findById(99L)).thenReturn(Optional.empty());
        
        Mascota result = mascotaService.obtenerPorId(99L);
        
        assertNull(result);
    }

    @Test
    void testGuardar_retornaMascotaGuardada() {
        when(mascotaRepository.save(any(Mascota.class))).thenReturn(mascota);
        
        Mascota result = mascotaService.guardar(mascota);
        
        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(mascotaRepository, times(1)).save(mascota);
    }

    @Test
    void testEliminar_mascotaExistente_cambiaDisponibleFalse() {
        when(mascotaRepository.findById(1L)).thenReturn(Optional.of(mascota));
        when(mascotaRepository.save(any(Mascota.class))).thenReturn(mascota);
        
        mascotaService.eliminar(1L);
        
        assertFalse(mascota.getDisponible());
        verify(mascotaRepository, times(1)).save(mascota);
    }

    @Test
    void testEliminar_mascotaNoExistente_noLanzaExcepcion() {
        when(mascotaRepository.findById(99L)).thenReturn(Optional.empty());
        
        assertDoesNotThrow(() -> mascotaService.eliminar(99L));
        verify(mascotaRepository, never()).save(any());
    }

    @Test
    void testBuscarPorCriterios_llamaRepositoryCorrectamente() {
        List<Mascota> mascotas = Arrays.asList(mascota);
        when(mascotaRepository.buscarPorCriterios("Perro", 2, "Santiago", "Macho"))
                .thenReturn(mascotas);
        
        List<Mascota> result = mascotaService.buscarPorCriterios("Perro", 2, "Santiago", "Macho");
        
        assertNotNull(result);
        assertEquals(1, result.size());
        verify(mascotaRepository, times(1)).buscarPorCriterios("Perro", 2, "Santiago", "Macho");
    }
}