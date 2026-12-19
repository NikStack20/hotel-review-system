
package com.lcwd.gateway.ApiGateway.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.web.server.SecurityWebFilterChain;
import org.springframework.security.web.server.authentication.RedirectServerAuthenticationSuccessHandler;
import org.springframework.security.web.server.authentication.logout.HttpStatusReturningServerLogoutSuccessHandler;
import org.springframework.security.web.server.csrf.CookieServerCsrfTokenRepository;
import org.springframework.security.web.server.csrf.ServerCsrfTokenRequestAttributeHandler;

@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    @Bean
    SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {

        CookieServerCsrfTokenRepository csrfTokenRepository =
                CookieServerCsrfTokenRepository.withHttpOnlyFalse();

        ServerCsrfTokenRequestAttributeHandler csrfHandler =
                new ServerCsrfTokenRequestAttributeHandler();

        return http
                .csrf(csrf -> csrf
                        .csrfTokenRepository(csrfTokenRepository)
                        .csrfTokenRequestHandler(csrfHandler)
                )

                .authorizeExchange(exchange -> exchange
                        .pathMatchers("/csrf", "/auth/me").permitAll()
                        .pathMatchers("/actuator/health", "/actuator/health/**").permitAll()
                        .pathMatchers("/oauth2/**", "/login/**").permitAll()
                        .anyExchange().authenticated()
                )

                .oauth2Login(oauth -> oauth
        .authenticationSuccessHandler(
                new RedirectServerAuthenticationSuccessHandler(
                        "http://localhost:5173/"
                )
        )
)

                .logout(logout -> logout
                        .logoutSuccessHandler(
                                new HttpStatusReturningServerLogoutSuccessHandler(
                                        HttpStatus.NO_CONTENT
                                )
                        )
                )

                .build();
    }
}
