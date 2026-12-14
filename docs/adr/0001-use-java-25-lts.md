# ADR 0001: Use Java 25 LTS

## Status

Accepted

## Context

Both projects are greenfield and have no legacy Java compatibility requirement. We want to learn modern Java without depending on a short-lived release.

## Decision

Use Java 25 LTS with any compatible OpenJDK distribution. Do not enable preview features by default.

## Consequences

Java 25 is the initial minimum runtime and compiler target. Older Java runtimes are not supported. JPMS adoption will be explored separately.
