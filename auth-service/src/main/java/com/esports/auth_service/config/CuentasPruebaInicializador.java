package com.esports.auth_service.config;

import com.esports.auth_service.model.CuentaAcceso;
import com.esports.auth_service.repository.CuentaAccesoRepository;
import java.time.LocalDate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

/** Cuentas de demostracion exclusivas del perfil de desarrollo local. */
@Component
@Profile("local-admin")
public class CuentasPruebaInicializador implements CommandLineRunner {
    private final CuentaAccesoRepository cuentas;
    private final PasswordEncoder encoder;
    private final String password;

    public CuentasPruebaInicializador(CuentaAccesoRepository cuentas,
                                     PasswordEncoder encoder,
                                     @Value("${rankforge.demo.password}") String password) {
        this.cuentas = cuentas;
        this.encoder = encoder;
        this.password = password;
    }

    @Override
    @Transactional
    public void run(String... args) {
        crearSiFalta("prueba.admin@rankforge.cl", "ADMIN");
        crearSiFalta("prueba.organizador@rankforge.cl", "ORGANIZADOR");
        crearSiFalta("prueba.jugador@rankforge.cl", "JUGADOR");
    }

    private void crearSiFalta(String email, String rol) {
        if (cuentas.findByEmail(email).isPresent()) return;
        CuentaAcceso cuenta = new CuentaAcceso();
        cuenta.setEmail(email);
        cuenta.setRol(rol);
        cuenta.setPasswordHash(encoder.encode(password));
        cuenta.setEstado(true);
        cuenta.setFechaCreacion(LocalDate.now());
        cuentas.save(cuenta);
    }
}
