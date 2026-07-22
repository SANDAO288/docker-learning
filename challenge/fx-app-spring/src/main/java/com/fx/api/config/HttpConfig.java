package com.fx.api.config;

import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

import java.time.Duration;

/**
 * HTTP client configuration for outbound calls (e.g., ACK back to orchestrator).
 * Timeout settings protect against slow remote services becoming slow *your* service.
 */
@Configuration
public class HttpConfig {

    @Bean
    public RestTemplate restTemplate(RestTemplateBuilder builder) {
        return builder.setConnectTimeout(Duration.ofSeconds(2))
                      .setReadTimeout(Duration.ofSeconds(3))
                      .build();
    }
}

