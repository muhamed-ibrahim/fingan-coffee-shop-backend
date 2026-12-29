package com.coffee.fingan.config;

import com.coffee.fingan.security.JwtAuthFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import java.io.IOException;
import java.time.Instant;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    private final JwtAuthFilter jwtAuthFilter;

    public SecurityConfig(JwtAuthFilter jwtAuthFilter) {
        this.jwtAuthFilter = jwtAuthFilter;
    }


    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }


    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(
                        auth ->
                                auth.requestMatchers("/api/auth/me").authenticated().
                                     requestMatchers("/api/auth/login").permitAll().
                                     requestMatchers("/api/auth/register").permitAll().
                                     requestMatchers(HttpMethod.GET,"/api/categories").authenticated().
                                     requestMatchers("/api/users","/api/users/**",
                                                    "/api/categories","/api/categories/**").hasRole("ADMIN").
                                     requestMatchers("/api/products","/api/products/**").authenticated().
                                     requestMatchers("/uploads/**").permitAll()



                ).exceptionHandling(e -> e
                        .authenticationEntryPoint((req, res, ex) ->
                                write(res, req, HttpStatus.UNAUTHORIZED, "Authentication required"))
                        .accessDeniedHandler((req, res, ex) ->
                                write(res, req, HttpStatus.FORBIDDEN, "Access denied")));
        return http.addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class).build();
    }


    private static void write(HttpServletResponse res, HttpServletRequest req,
                              HttpStatus status, String message) throws IOException {
        res.setStatus(status.value());
        res.setContentType("application/json");
        res.getWriter().write("""
                {"timestamp":"%s","status":%d,"error":"%s","message":"%s","path":"%s","fieldErrors":[]}"""
                .formatted(Instant.now(), status.value(), status.getReasonPhrase(),
                        message, req.getRequestURI()));
    }
}
