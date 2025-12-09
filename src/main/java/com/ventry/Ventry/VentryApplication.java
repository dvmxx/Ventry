package com.ventry.Ventry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = {"com.ventry.Ventry.infrastructure.entity", "com.ventry.Ventry.security.user"})
public class VentryApplication {

    public static void main(String[] args) {
        SpringApplication.run(VentryApplication.class, args);
    }
}
