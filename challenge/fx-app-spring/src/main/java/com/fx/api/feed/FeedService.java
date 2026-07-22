package com.fx.api.feed;

import com.fx.api.admin.AcceptingState;
import com.fx.api.repo.RateRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

/**
 * Receives rate batches from fx-orchestrator, stores them (if ACCEPTING),
 * and ACKs back with ACCEPTED or DECLINED accordingly.
 */
@Service
public class FeedService {

    private static final Logger log = LoggerFactory.getLogger(FeedService.class);
    private final RateRepository rates;
    private final AckClient ackClient;
    private final AcceptingState acceptingState;

    public FeedService(RateRepository rates, AckClient ackClient, AcceptingState acceptingState) {
        this.rates = rates;
        this.ackClient = ackClient;
        this.acceptingState = acceptingState;
    }

    public void handle(IncomingBatch batch) {
        if (acceptingState.isAccepting()) {
            int count = 0;
            for (IncomingRate tick : batch.rates()) {
                rates.insert(tick.base().toUpperCase(), tick.quote().toUpperCase(), tick.rate());
                count++;
            }
            log.info("Batch #{}: stored {} rates", batch.batchId(), count);
            ackClient.sendAck(batch.batchId(), "ACCEPTED");
        } else {
            log.info("Batch #{}: ACCEPTING is OFF, declining batch of {} rates", batch.batchId(), batch.rates().size());
            ackClient.sendAck(batch.batchId(), "DECLINED");
        }
    }
}

