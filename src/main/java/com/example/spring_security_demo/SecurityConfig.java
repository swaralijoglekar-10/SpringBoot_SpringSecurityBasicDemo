package com.example.spring_security_demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // 1. Authorization Rules (Strict to Broad)
                .authorizeHttpRequests(authorize -> authorize
                        // Rule 1: DELETE (Specific HTTP Method) requires ADMIN role
                        .requestMatchers(HttpMethod.DELETE, "/api/v1/foods/**").hasRole("ADMIN")
                        // Rule 2
                        .requestMatchers(HttpMethod.POST, "/api/v1/foods").hasRole("CONTRIBUTOR")

                        // Rule 3
                        .requestMatchers(HttpMethod.GET, "/api/v1/foods").authenticated()

                        // Rule 4: All other requests (e.g., PUT, PATCH, or other paths) are denied
                        .anyRequest().denyAll()
                )
                // 2. Enable HTTP Basic Authentication (required for REST APIs without UI)
                .httpBasic(httpBasic -> httpBasic.init(http))

                // 3. Disable CSRF for simple API testing
                .csrf(csrf -> csrf.disable());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        String encodedPassword = passwordEncoder.encode("password");

        // Auditor: Read only access
        UserDetails auditor = User.builder()
                .username("auditor")
                .password(encodedPassword)
                .roles("USER")
                .build();

        //  Writer: ROLE_CONTRIBUTOR, ROLE_USER (Read and Write access)
        UserDetails writer = User.builder()
                .username("writer")
                .password(encodedPassword)
                .roles("CONTRIBUTOR", "USER")
                .build();

        // Owner: ROLE_ADMIN, ROLE_CONTRIBUTOR, ROLE_USER (Full access)
        UserDetails owner = User.builder()
                .username("owner")
                .password(encodedPassword)
                .roles("ADMIN", "CONTRIBUTOR", "USER")
                .build();

        return new InMemoryUserDetailsManager(auditor, writer, owner);
    }
}
