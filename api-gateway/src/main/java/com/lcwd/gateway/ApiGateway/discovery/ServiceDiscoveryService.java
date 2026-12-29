package com.lcwd.gateway.ApiGateway.discovery;

import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class ServiceDiscoveryService {

    private static final List<String> MANAGED_SERVICE_IDS = List.of(
            "HOTEL-SERVICE",
            "USER-SERVICE",
            "RATING-SERVICE"
    );

    private final DiscoveryClient discoveryClient;

    public ServiceDiscoveryService(DiscoveryClient discoveryClient) {
        this.discoveryClient = discoveryClient;
    }

    public ServiceDiscoveryResponse discoverServices() {
        List<ServiceDiscoveryResponse.DiscoveredService> services = MANAGED_SERVICE_IDS.stream()
                .map(serviceId -> {
                    int instanceCount = discoveryClient.getInstances(serviceId).size();
                    return new ServiceDiscoveryResponse.DiscoveredService(
                            serviceId,
                            instanceCount > 0 ? "REGISTERED" : "NOT_REGISTERED",
                            instanceCount
                    );
                })
                .toList();

        return new ServiceDiscoveryResponse("QUERY_SUCCEEDED", Instant.now(), services);
    }
}
