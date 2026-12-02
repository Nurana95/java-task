package com.example.demo.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
//@Configuration: класс с настройками.
// Методы с @Bean внутри создают объекты, которые Spring хранит и использует.
@EnableWebSecurity
//включает веб-защиту Spring Security.
@EnableMethodSecurity
//разрешает защищать отдельные методы аннотациями, например
// @PreAuthorize("hasRole('ADMIN')") над методом контроллера или сервиса.
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    //Пароли нельзя хранить открытым текстом. BCrypt превращает пароль в необратимый хеш,
    // например "2005" → "$2a$10$X7k...". При входе Spring хеширует введённый пароль и сравнивает хеши.
    // Вернуть исходный пароль из хеша нельзя. Каждый раз хеш получается разным
    // (в него добавляется случайная "соль"), и это нормально.

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity httpSecurity) {
        httpSecurity
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.POST, "/api/users/register").permitAll()
                        .anyRequest().authenticated()
                )
                .formLogin(Customizer.withDefaults())
                .httpBasic(Customizer.withDefaults());

        return httpSecurity.build();
    }
}