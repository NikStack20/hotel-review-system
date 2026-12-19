package com.lcwd.gateway.ApiGateway.AuthController;

import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.server.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@RestController
public class CsrfController {

    @GetMapping("/csrf")
    public Mono<ResponseEntity<CsrfToken>> getCsrfToken(
            ServerWebExchange exchange) {

        Mono<CsrfToken> csrfToken = exchange.getAttributeOrDefault(
                CsrfToken.class.getName(),
                Mono.empty()
        );

        return csrfToken.map(token -> ResponseEntity.ok()
                .cacheControl(CacheControl.noStore())
                .body(token));
    }
}