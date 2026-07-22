package com.fx.api.feed;

/**
 * The body YOU post back to fx-orchestrator's POST /api/feed/ack.
 * JSON shape:
 *   {"batchId": 12, "status": "ACCEPTED"}   → next batch in 2s
 *   {"batchId": 12, "status": "DECLINED"}   → next batch in 10s
 */
public record AckMessage(long batchId, String status) {}

