# GenAI Docker Review

- Suggestion taken: run `fx-app-spring` as a non-root user in `fx-app-spring/Dockerfile` (`USER 10001`). This improves container runtime security with low impact for this app (it only needs to read `app.jar` and bind to port 8080).
- Suggestion rejected: switching to an Alpine runtime image for now. The size gain is real, but libc/JVM/DNS behavior can differ; we should measure and test before adopting.
- Startup race answer check: the reliable fix is readiness gating, not sleeps. In `docker-compose.yml`, `healthcheck` plus `depends_on: condition: service_healthy` is the correct pattern because "started" and "ready" are different moments.

