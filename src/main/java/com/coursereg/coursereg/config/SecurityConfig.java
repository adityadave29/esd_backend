package com.coursereg.coursereg.config;

import org.springframework.beans.factory.ObjectProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import java.util.List;
import org.springframework.http.HttpMethod;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,
                                                  ObjectProvider<ClientRegistrationRepository> clients) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .cors(Customizer.withDefaults())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/", "/index", "/error", "/public/**", "/oauth2/**", "/login/**").permitAll()
                .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/createcourse", "/api/createcourse/").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/course-schedule", "/api/course-schedule/").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/course-schedule/by-course-id", "/api/course-schedule/by-course-id/").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/course-schedule/bulk", "/api/course-schedule/bulk/").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/course-prerequisites", "/api/course-prerequisites/").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/course-prerequisites/by-codes", "/api/course-prerequisites/by-codes/").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/specialisation-course", "/api/specialisation-course/").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/specialisation-course/by-codes", "/api/specialisation-course/by-codes/").permitAll()
                .requestMatchers(HttpMethod.GET, "/api/heartbeat", "/api/heartbeat/").permitAll()
                .anyRequest().authenticated()
            );

        if (clients.getIfAvailable() != null) {
            http.oauth2Login(o -> o
                .redirectionEndpoint(r -> r.baseUri("/oauth2/callback/*"))
                .userInfoEndpoint(u -> u
                    .userService(new EmailPrefixValidatingOAuth2UserService("dave"))
                    .oidcUserService(new EmailPrefixValidatingOidcUserService("dave"))
                )
                .failureUrl("http://localhost:5173/login?error=unauthorized_email")
                .defaultSuccessUrl("http://localhost:5173/oauth2/redirect", true)
            );
        }

        http.logout(logout -> logout.logoutSuccessUrl("/").permitAll());
        return http.build();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of("http://localhost:5173"));
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }
}
