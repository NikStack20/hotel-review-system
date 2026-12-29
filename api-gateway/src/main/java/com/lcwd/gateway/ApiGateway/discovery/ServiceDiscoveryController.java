package com.lcwd.gateway.ApiGateway.discovery;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/management/discovery")
public class ServiceDiscoveryController {

    private final ServiceDiscoveryService serviceDiscoveryService;

    public ServiceDiscoveryController(ServiceDiscoveryService serviceDiscoveryService) {
        this.serviceDiscoveryService = serviceDiscoveryService;
    }

    @GetMapping("/services")
    public ResponseEntity<ServiceDiscoveryResponse> getRegisteredServices() {
        try {
            return ResponseEntity.ok(serviceDiscoveryService.discoverServices());
        } catch (RuntimeException exception) {
            ServiceDiscoveryResponse unavailable = new ServiceDiscoveryResponse(
                    "QUERY_FAILED",
                    java.time.Instant.now(),
                    java.util.List.of()
            );
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).body(unavailable);
        }
    }
}
