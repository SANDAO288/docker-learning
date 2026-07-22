package com.fx.api.feed;

/**
 * One rate tick from the orchestrator batch.
 * JSON shape: {"base":"EUR","quote":"USD","rate":1.0837}
 */
public record IncomingRate(String base, String quote, double rate) {}

