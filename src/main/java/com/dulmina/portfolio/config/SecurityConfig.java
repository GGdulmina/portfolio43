package com.dulmina.portfolio.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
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
            .authorizeHttpRequests(auth -> auth
                // PUBLIC routes — anyone can access
                .requestMatchers("/", "/about", "/projects", "/contact", "/error", "/favicon.ico").permitAll()
                .requestMatchers("/css/**", "/js/**", "/images/**", "/files/**").permitAll()
                .requestMatchers("/api/projects/**").permitAll()
                .requestMatchers("/h2-console/**").permitAll()

                // ADMIN routes — require authentication
                .requestMatchers("/admin/**").hasRole("ADMIN")

                // Everything else requires login
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")           // Your custom login page (Task 6)
                .loginProcessingUrl("/login")  // Spring processes POST to /login
                .defaultSuccessUrl("/admin/dashboard", true)
                .failureUrl("/login?error=true")
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .permitAll()
            )
            // Allow H2 console to work (it uses iframes)
            .headers(headers -> headers
                .frameOptions(frame -> frame.sameOrigin())
            )
            // Disable CSRF only for H2 console — keep it enabled everywhere else
            .csrf(csrf -> csrf
                .ignoringRequestMatchers("/h2-console/**")
            );

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        // ⚠️ IN-MEMORY USER — For development only.
        // In production, replace with database-backed UserDetailsService.
        // The password below is BCrypt hash of: admin43
        // You can generate a new hash at: https://bcrypt-generator.com
        UserDetails admin = User.builder()
            .username("admin")
            .password(passwordEncoder().encode("admin43"))
            .roles("ADMIN")
            .build();

        return new InMemoryUserDetailsManager(admin);
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        // BCrypt is the industry standard for password hashing.
        // It is deliberately slow (work factor = 10 by default)
        // to make brute-force attacks expensive.
        // NEVER store plain-text passwords. NEVER use MD5 or SHA for passwords.
        return new BCryptPasswordEncoder();
    }
}
