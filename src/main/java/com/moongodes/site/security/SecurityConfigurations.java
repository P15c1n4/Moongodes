package com.moongodes.site.security;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfigurations {

    @Autowired
    private SecurityFilter securityFilter;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws  Exception{
        return httpSecurity
                .csrf(csrf -> csrf.disable()) //REMOVER
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers(HttpMethod.GET, "/").permitAll()
                        .requestMatchers("/CSS/*", "/IMG/**", "JS/*").permitAll()
                        .requestMatchers(HttpMethod.GET, "/account").permitAll()
                        .requestMatchers(HttpMethod.GET, "/account/login").permitAll()
                        .requestMatchers(HttpMethod.GET, "/account/create").permitAll()
                        .requestMatchers(HttpMethod.GET, "/account/settings").permitAll()//.hasRole("USER")
                        .requestMatchers(HttpMethod.GET, "/view/*").permitAll()
                        //APIs REQUESTS
                        .requestMatchers(HttpMethod.GET, "/api/v1/search/run/*").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/v1/search/character").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/v1/search/runs/*").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/v1/upload/client").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/v1/account/create").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/v1/account/login").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/v1/upload/key").hasRole("USER")
                        .requestMatchers(HttpMethod.POST, "/api/v1/upload/keygen").hasRole("CONFIRMED")
                        .anyRequest().permitAll()
                )
                .addFilterBefore(securityFilter, UsernamePasswordAuthenticationFilter.class)
                .build();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();

    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();

    }
}
