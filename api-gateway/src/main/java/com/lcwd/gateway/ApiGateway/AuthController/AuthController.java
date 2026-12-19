package com.lcwd.gateway.ApiGateway.AuthController;

import com.lcwd.gateway.ApiGateway.models.AuthResponse;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
public class AuthController {

    @GetMapping("/auth/me")
    public Mono<ResponseEntity<AuthResponse>> getCurrentUser(
            @AuthenticationPrincipal OidcUser user) {

        return Mono.fromSupplier(() -> {
            if (user == null) {
                return ResponseEntity
                        .status(HttpStatus.UNAUTHORIZED)
                        .cacheControl(CacheControl.noStore())
                        .<AuthResponse>build();
            }

            List<String> authorities = user.getAuthorities()
                    .stream()
                    .map(authority -> authority.getAuthority())
                    .toList();

            AuthResponse response = new AuthResponse(
                    true,
                    user.getSubject(),
                    user.getFullName(),
                    user.getEmail(),
                    authorities
            );

            return ResponseEntity.ok()
                    .cacheControl(CacheControl.noStore())
                    .body(response);
        });
    }
}