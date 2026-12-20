package com.example.microservice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MicroserviceApplicationTest {
    @Test
    void helloReturnsMessage() {
        assertEquals("Hello, world!", new MicroserviceApplication.HelloResource().hello().get("message"));
    }

    @Test
    void serviceHealthCheckIsHealthy() {
        assertTrue(new MicroserviceApplication.ServiceHealthCheck().execute().isHealthy());
    }
}