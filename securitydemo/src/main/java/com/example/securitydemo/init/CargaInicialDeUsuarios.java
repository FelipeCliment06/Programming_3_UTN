package com.example.securitydemo.init;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.stereotype.Component;

@Component
public class CargaInicialDeUsuarios {

    @Autowired
    private JdbcUserDetailsManager userDetailsManager;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostConstruct
    public void crearUsuarios() {
        if (!userDetailsManager.userExists("rodrigo")) {
            UserDetails user = User.builder()
                    .username("rodrigo")
                    .password(passwordEncoder.encode("1234"))
                    .roles("USER")
                    .build();
            userDetailsManager.createUser(user);
        }

        if (!userDetailsManager.userExists("admin")) {
            UserDetails admin = User.builder()
                    .username("admin")
                    .password(passwordEncoder.encode("admin123"))
                    .roles("ADMIN")
                    .build();
            userDetailsManager.createUser(admin);
        }
    }
}
