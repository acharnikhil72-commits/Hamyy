package com.ecommerce.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;

@Configuration
@EnableWebSecurity
public class Globalsecurity {
    @Autowired
    private UserDetailsService userDetailsService;

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(customizer -> customizer.disable())
                .authenticationProvider(authenticationProvider())
                .authorizeHttpRequests(customizer -> customizer
                        .requestMatchers("/register", "/login").permitAll()
                        .anyRequest().authenticated())

                .httpBasic(Customizer.withDefaults())
                .build();

    }

    // @Bean
    // public UserDetailsService userDetailsService() {
    // UserDetails user1 = User.withDefaultPasswordEncoder()
    // .username("Varshitha")
    // .password("women")
    // .build();

    // UserDetails user2 = User.withDefaultPasswordEncoder()

    // .username("my crush is varshitha")
    // / .password("2025")
    // .build();
    // r//eturn new InMemoryUserDetailsManager(user1, user2);
    // }

    // public Globalsecurity(UserDetailsService userDetailsService) {
    // this.userDetailsService = userDetailsService;
    // }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService);
        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));

        return provider;
    }

    @Bean
    public AuthenticationManager authentication(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();

    }

}
