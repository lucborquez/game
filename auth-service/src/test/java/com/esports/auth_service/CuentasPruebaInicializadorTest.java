package com.esports.auth_service;

import com.esports.auth_service.config.CuentasPruebaInicializador;
import com.esports.auth_service.model.CuentaAcceso;
import com.esports.auth_service.repository.CuentaAccesoRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CuentasPruebaInicializadorTest {
    @Test
    void creaTresRolesConContrasenasCifradas() {
        var repo = mock(CuentaAccesoRepository.class);
        when(repo.findByEmail(anyString())).thenReturn(Optional.empty());
        var encoder = new BCryptPasswordEncoder();
        new CuentasPruebaInicializador(repo, encoder, "Prueba123").run();
        var captor = ArgumentCaptor.forClass(CuentaAcceso.class);
        verify(repo, times(3)).save(captor.capture());
        var cuentas = captor.getAllValues();
        assertEquals("prueba.admin@rankforge.cl", cuentas.get(0).getEmail());
        assertEquals("ADMIN", cuentas.get(0).getRol());
        assertEquals("ORGANIZADOR", cuentas.get(1).getRol());
        assertEquals("JUGADOR", cuentas.get(2).getRol());
        for (var cuenta : cuentas) {
            assertTrue(encoder.matches("Prueba123", cuenta.getPasswordHash()));
            assertTrue(cuenta.getEstado());
            assertNotNull(cuenta.getFechaCreacion());
        }
    }

    @Test
    void reiniciarNoCambiaCuentasExistentes() {
        var repo = mock(CuentaAccesoRepository.class);
        var existente = new CuentaAcceso();
        existente.setRol("JUGADOR");
        existente.setPasswordHash("hash-previo");
        existente.setEstado(false);
        when(repo.findByEmail(anyString())).thenReturn(Optional.of(existente));
        var encoder = mock(org.springframework.security.crypto.password.PasswordEncoder.class);
        var inicializador = new CuentasPruebaInicializador(repo, encoder, "Prueba123");
        inicializador.run();
        inicializador.run();
        verify(repo, never()).save(any());
        verifyNoInteractions(encoder);
        assertEquals("JUGADOR", existente.getRol());
        assertEquals("hash-previo", existente.getPasswordHash());
        assertFalse(existente.getEstado());
    }
}
