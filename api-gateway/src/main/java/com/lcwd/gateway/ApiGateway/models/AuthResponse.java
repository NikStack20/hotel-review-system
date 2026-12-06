
package com.lcwd.gateway.ApiGateway.models;

import java.util.List;

public record AuthResponse(
        boolean authenticated,
        String subject,
        String name,
        String email,
        List<String> authorities
) {
}
