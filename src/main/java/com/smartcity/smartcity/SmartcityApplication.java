package com.smartcity.smartcity;

import com.smartcity.smartcity.config.EnvLoader;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SmartcityApplication {

    public static void main(String[] args) {
        // Load values from a local .env into system properties (if present).
        EnvLoader.load();
        SpringApplication.run(SmartcityApplication.class, args);
    }
}
