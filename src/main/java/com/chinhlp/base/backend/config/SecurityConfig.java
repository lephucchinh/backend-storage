package com.chinhlp.base.backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())  // Tắt CSRF để xử lý form và fetch JS đơn giản

                .authorizeHttpRequests(auth -> auth
                        // Các route cho phép truy cập mà không cần login
                        .requestMatchers("/login", "/register", "/auth/**").permitAll()

                        // Bất kỳ route nào trong admin đều PHẢI login
                        .requestMatchers("/admin/**").authenticated()

                        // Các route còn lại cho phép (tùy bạn)
                        .anyRequest().permitAll()
                )

                // Nếu chưa login, tự động redirect về /login
                .formLogin(form -> form
                        .loginPage("/login")
                        .permitAll()
                )

                // Logout
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login")
                        .permitAll()
                );

        return http.build();
    }
}
