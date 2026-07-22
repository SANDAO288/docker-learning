package com.fx.api.feed;

import java.time.Instant;
import java.util.List;

/**
 * The batch POSTed by fx-orchestrator to POST /api/feed/rates.
 * JSON shape:
 * {
 *   "batchId": 12,
 *   "generatedAt": "2026-07-21T09:31:04.220Z",
 *   "rates": [ {"base":"EUR","quote":"USD","rate":1.0837}, ... ]
 * }
 */
public record IncomingBatch(long batchId, Instant generatedAt, List<IncomingRate> rates) {}

