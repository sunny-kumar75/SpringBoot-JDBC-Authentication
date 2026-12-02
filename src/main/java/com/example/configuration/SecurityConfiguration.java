package com.example.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
public class SecurityConfiguration {

    private static final String ADMIN = "ADMIN";
    private static final String USER = "USER";

    @Bean
    public JdbcUserDetailsManager userDetailsService(
            DataSource dataSource) {

        JdbcUserDetailsManager manager =
                new JdbcUserDetailsManager(dataSource);

        manager.setUsersByUsernameQuery(
                "SELECT username, password, enabled " +
                        "FROM users WHERE username = ?"
        );

        manager.setAuthoritiesByUsernameQuery(
                "SELECT username, authority " +
                        "FROM authorities WHERE username = ?"
        );

        return manager;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(request -> request

                        .requestMatchers("/admin")
                        .hasRole(ADMIN)

                        .requestMatchers("/user")
                        .hasAnyRole(ADMIN, USER)

                        .requestMatchers("/")
                        .permitAll()

                        .anyRequest()
                        .authenticated()
                )

                .formLogin(Customizer.withDefaults());

        return http.build();
    }
}

