package com.bookstore;

import org.salespointframework.EnableSalespoint;
import org.springframework.boot.SpringApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@EnableSalespoint
public class BookStoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(BookStoreApplication.class, args);
    }

    @Configuration
    static class SecurityConfig {
        @Bean
        SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
            return http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(auth -> auth
                    .requestMatchers("/", "/books", "/books/**", "/css/**", "/h2-console/**").permitAll()
                    .requestMatchers("/admin/**").hasRole("BOSS")
                    .requestMatchers("/cart/**", "/checkout").authenticated()
                    .anyRequest().permitAll()
                )
                .headers(headers -> headers.frameOptions(frame -> frame.sameOrigin()))
                .formLogin(login -> login.defaultSuccessUrl("/books", true).permitAll())
                .logout(logout -> logout.logoutSuccessUrl("/books").permitAll())
                .build();
        }
    }
}