package com.lcwd.gateway.ApiGateway.discovery;

import java.time.Instant;
import java.util.List;

public record ServiceDiscoveryResponse(
        String registryStatus,
        Instant checkedAt,
        List<DiscoveredService> services
) {
    public record DiscoveredService(
            String serviceId,
            String status,
            int instanceCount
    ) {}
}
