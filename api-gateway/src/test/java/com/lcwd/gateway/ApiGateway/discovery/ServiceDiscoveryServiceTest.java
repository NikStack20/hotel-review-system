package com.lcwd.gateway.ApiGateway.discovery;

import org.junit.jupiter.api.Test;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ServiceDiscoveryServiceTest {

    @Test
    void reportsRegisteredAndMissingServicesWithoutExposingInstanceAddresses() {
        DiscoveryClient discoveryClient = mock(DiscoveryClient.class);
        ServiceInstance instance = mock(ServiceInstance.class);
        when(discoveryClient.getInstances("HOTEL-SERVICE")).thenReturn(List.of(instance));
        when(discoveryClient.getInstances("USER-SERVICE")).thenReturn(List.of());
        when(discoveryClient.getInstances("RATING-SERVICE")).thenReturn(List.of(instance, instance));

        ServiceDiscoveryResponse response = new ServiceDiscoveryService(discoveryClient).discoverServices();

        assertEquals("QUERY_SUCCEEDED", response.registryStatus());
        assertEquals(3, response.services().size());
        assertEquals("REGISTERED", response.services().get(0).status());
        assertEquals(1, response.services().get(0).instanceCount());
        assertEquals("NOT_REGISTERED", response.services().get(1).status());
        assertEquals(0, response.services().get(1).instanceCount());
        assertEquals(2, response.services().get(2).instanceCount());
    }
}
