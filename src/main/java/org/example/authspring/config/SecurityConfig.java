package org.example.authspring.config;

import org.example.authspring.model.UserAccount;
import org.example.authspring.repository.UserAccountRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.stream.Collectors;

@Configuration
public class SecurityConfig {

    // ==============================
    // Mot de passe en clair (test)
    // ==============================
    @Bean
    public PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance(); // Pour tests uniquement
    }

    // ==========================================
    // UserDetailsService pour Spring Security
    // ==========================================
    @Bean
    public UserDetailsService userDetailsService(UserAccountRepository userRepo) {
        return email -> {
            UserAccount user = userRepo.findByEmail(email)
                    .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

            return new org.springframework.security.core.userdetails.User(
                    user.getEmail(),
                    user.getPasswordHash(),
                    user.getIsEnabled(),      // compte activé
                    true,                     // accountNonExpired
                    true,                     // credentialsNonExpired
                    !user.getAccountLocked(), // accountNonLocked
                    user.getRoles().stream()
                            .map(r -> new SimpleGrantedAuthority("ROLE_" + r.getName().name()))
                            .collect(Collectors.toList())
            );
        };
    }

    // =========================
    // Sécurité HTTP
    // =========================
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // désactive CSRF pour API
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/api/auth/**",       // API frontend
                                "/register.html",
                                "/login.html",
                                "/css/**",
                                "/js/**",
                                "/images/**"
                        ).permitAll()
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form.disable()) // désactive le formulaire Spring
                .httpBasic(httpBasic -> httpBasic.disable()); // désactive HTTP Basic

        return http.build();
    }

    // =========================
    // CORS pour Vue.js
    // =========================
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins("http://localhost:5173") // ton frontend
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                        .allowCredentials(true);
            }
        };
    }
}
