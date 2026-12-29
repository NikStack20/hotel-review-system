
package com.lcwd.gateway.ApiGateway;

import com.fasterxml.jackson.databind.JsonNode;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.EntityExchangeResult;
import org.springframework.test.web.reactive.server.WebTestClient;

import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = {
                "spring.cloud.config.enabled=false",
                "spring.cloud.config.import-check.enabled=false",
                "eureka.client.enabled=false"
        }
)
@AutoConfigureWebTestClient
class ApiGatewayApplicationTests {

    @Autowired
    private WebTestClient webTestClient;

    @Test
void actuatorHealthIsAccessibleWithoutAuthentication() {

    webTestClient
            .get()
            .uri("/actuator/health")
            .exchange()
            .expectStatus().isOk();
}

    @Test
    void discoveryEndpointRequiresAuthentication() {
        webTestClient
                .get()
                .uri("/management/discovery/services")
                .exchange()
                .expectStatus().is3xxRedirection();
    }

    @Test
    void csrfEndpointReturnsTokenAndCookie() {

        EntityExchangeResult<JsonNode> result = webTestClient
                .get()
                .uri("/csrf")
                .exchange()
                .expectStatus().isOk()
                .expectBody(JsonNode.class)
                .returnResult();

        JsonNode response = result.getResponseBody();

        assertFalse(response.get("token").asText().isBlank());
        assertFalse(response.get("headerName").asText().isBlank());

        String cookie = result.getResponseCookies()
                .getFirst("XSRF-TOKEN")
                .getValue();

        assertFalse(cookie.isBlank());
    }

    @Test
    void authMeReturnsUnauthorizedWithoutLogin() {

        webTestClient
                .get()
                .uri("/auth/me")
                .exchange()
                .expectStatus().isUnauthorized();
    }

    @Test
    void postRequestWithoutCsrfTokenIsForbidden() {

        webTestClient
                .post()
                .uri("/logout")
                .exchange()
                .expectStatus().isForbidden();
    }

    @Test
    void logoutReturnsNoContentWithValidCsrfToken() {

        EntityExchangeResult<JsonNode> result = webTestClient
                .get()
                .uri("/csrf")
                .exchange()
                .expectStatus().isOk()
                .expectBody(JsonNode.class)
                .returnResult();

        JsonNode csrf = result.getResponseBody();

        String token = csrf.get("token").asText();
        String cookie = result.getResponseCookies()
                .getFirst("XSRF-TOKEN")
                .getValue();

        webTestClient
                .post()
                .uri("/logout")
                .cookie("XSRF-TOKEN", cookie)
                .header(csrf.get("headerName").asText(), token)
                .exchange()
                .expectStatus().isNoContent();
    }
}
