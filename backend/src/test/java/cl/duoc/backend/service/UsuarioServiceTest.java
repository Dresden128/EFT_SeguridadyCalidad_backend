package cl.duoc.backend.service;

import cl.duoc.backend.model.Usuario;
import cl.duoc.backend.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private BCryptPasswordEncoder passwordEncoder;

    @InjectMocks
    private UsuarioService usuarioService;

    private Usuario usuario;

    @BeforeEach
    void setUp() {
        usuario = new Usuario();
        usuario.setId(1L);
        usuario.setUsername("juanperez");
        usuario.setPassword("encodedPassword123");
        usuario.setRol("USER");
    }

    @Test
    void testLoadUserByUsername_usuarioExistente_retornaUserDetails() {
        when(usuarioRepository.findByUsername("juanperez")).thenReturn(Optional.of(usuario));
        
        UserDetails result = usuarioService.loadUserByUsername("juanperez");
        
        assertNotNull(result);
        assertEquals("juanperez", result.getUsername());
        assertEquals("encodedPassword123", result.getPassword());
        assertNotNull(result.getAuthorities());
    }

    @Test
    void testLoadUserByUsername_usuarioNoExistente_lanzaExcepcion() {
        when(usuarioRepository.findByUsername("inexistente")).thenReturn(Optional.empty());
        
        assertThrows(UsernameNotFoundException.class, () -> {
            usuarioService.loadUserByUsername("inexistente");
        });
    }

    @Test
    void testSetPasswordEncoder_inyectaEncoderCorrectamente() {
        BCryptPasswordEncoder newEncoder = new BCryptPasswordEncoder();
        usuarioService.setPasswordEncoder(newEncoder);
        
        assertDoesNotThrow(() -> usuarioService.setPasswordEncoder(newEncoder));
    }
}