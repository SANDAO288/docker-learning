package com.fx.api.admin;

import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * In-memory operational switch for the ACCEPTING state.
 * Thread-safe (AtomicBoolean): one thread writes batches, another flips the toggle via HTTP.
 * Defaults to true (accepting) and resets on app restart — correct behaviour for an ops switch.
 */
@Component
public class AcceptingState {

    private final AtomicBoolean accepting = new AtomicBoolean(true);

    public boolean isAccepting() {
        return accepting.get();
    }

    public boolean set(boolean value) {
        accepting.set(value);
        return value;
    }
}

