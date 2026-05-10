package cl.duoc.backend.config;

import cl.duoc.backend.service.JwtUtil;
import cl.duoc.backend.service.UsuarioService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.ArrayList;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class JwtAuthenticationFilterTest {

    private JwtAuthenticationFilter filter;

    @Mock
    private JwtUtil jwtUtil;

    @Mock
    private UsuarioService usuarioService;

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private FilterChain filterChain;

    @BeforeEach
    void setUp() {
        filter = new JwtAuthenticationFilter();
        try {
            var jwtField = JwtAuthenticationFilter.class.getDeclaredField("jwtUtil");
            jwtField.setAccessible(true);
            jwtField.set(filter, jwtUtil);
            
            var usuarioField = JwtAuthenticationFilter.class.getDeclaredField("usuarioService");
            usuarioField.setAccessible(true);
            usuarioField.set(filter, usuarioService);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Test
    void testDoFilterInternal_noAuthorizationHeader_continuesFilter() throws Exception {
        when(request.getHeader("Authorization")).thenReturn(null);
        
        filter.doFilterInternal(request, response, filterChain);
        
        verify(filterChain, times(1)).doFilter(request, response);
    }

    @Test
    void testDoFilterInternal_invalidAuthorizationHeader_continuesFilter() throws Exception {
        when(request.getHeader("Authorization")).thenReturn("InvalidHeader");
        
        filter.doFilterInternal(request, response, filterChain);
        
        verify(filterChain, times(1)).doFilter(request, response);
    }

    @Test
    void testDoFilterInternal_validTokenButNoSecurityContext() throws Exception {
        String token = "valid.jwt.token";
        String username = "testuser";
        
        when(request.getHeader("Authorization")).thenReturn("Bearer " + token);
        when(jwtUtil.extractUsername(token)).thenReturn(username);
        
        UserDetails userDetails = User.withUsername(username)
                .password("password")
                .authorities(new ArrayList<>())
                .build();
        when(usuarioService.loadUserByUsername(username)).thenReturn(userDetails);
        when(jwtUtil.validateToken(token, userDetails)).thenReturn(true);
        
        filter.doFilterInternal(request, response, filterChain);
        
        verify(filterChain, times(1)).doFilter(request, response);
    }
}