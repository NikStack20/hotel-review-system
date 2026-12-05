
package com.lcwd.gateway.ApiGateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean
    SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {

        return http
                // TEMPORARY: CSRF requires coordinated frontend integration.
                // Do not consider this configuration production-final.
                .csrf(csrf -> csrf.disable())

                .authorizeExchange(exchange -> exchange

                        // OAuth2 authorization and callback endpoints
                        .pathMatchers("/oauth2/**", "/login/**").permitAll()

                        // All other endpoints require authentication
                        .anyExchange().authenticated()
                )

                // Gateway-managed OAuth2 Login
                .oauth2Login(oauth -> {
                })

                .build();
    }
}
