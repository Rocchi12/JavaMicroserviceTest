package com.example.microservice;

import com.codahale.metrics.health.HealthCheck;
import io.dropwizard.core.Application;
import io.dropwizard.core.Configuration;
import io.dropwizard.core.setup.Environment;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.Map;

public class MicroserviceApplication extends Application<Configuration> {
    public static void main(String[] args) throws Exception {
        new MicroserviceApplication().run(args);
    }

    @Override
    public void run(Configuration configuration, Environment environment) {
        environment.jersey().register(new HelloResource());
        environment.healthChecks().register("service", new ServiceHealthCheck());
    }

    @Path("/hello")
    @Produces(MediaType.APPLICATION_JSON)
    public static class HelloResource {
        @GET
        public Map<String, String> hello() {
            return Map.of("message", "Hello, world!");
        }
    }

    public static class ServiceHealthCheck extends HealthCheck {
        @Override
        protected Result check() {
            return Result.healthy();
        }
    }
}