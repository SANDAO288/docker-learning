package com.fx.api.feed;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

/**
 * ACK client: calls back to fx-orchestrator's POST /api/feed/ack.
 * Failures are caught and logged — the callback must never break the inbound request.
 */
@Component
public class AckClient {

    private static final Logger log = LoggerFactory.getLogger(AckClient.class);
    private final RestTemplate http;
    private final String orchestratorUrl;

    public AckClient(RestTemplate http, @Value("${fx.orchestrator.url}") String orchestratorUrl) {
        this.http = http;
        this.orchestratorUrl = orchestratorUrl.endsWith("/")
            ? orchestratorUrl.substring(0, orchestratorUrl.length() - 1)
            : orchestratorUrl;
    }

    public void sendAck(long batchId, String status) {
        try {
            String url = orchestratorUrl + "/api/feed/ack";
            AckMessage ack = new AckMessage(batchId, status);
            http.postForEntity(url, ack, Void.class);
            log.debug("ACK sent: batchId={}, status={}", batchId, status);
        } catch (Exception e) {
            log.warn("Failed to send ACK for batch {}: {}", batchId, e.getMessage());
        }
    }
}

