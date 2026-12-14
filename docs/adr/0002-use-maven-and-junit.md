# ADR 0002: Use Maven and JUnit

## Status

Accepted

## Context

We need an IDE-independent build and a Java-native test framework. Gradle, TestNG and Spock are viable alternatives.

## Decision

Use Maven with Maven Wrapper and JUnit Jupiter 6. Use GitHub Actions for verification. Add extra testing libraries only when needed.

## Consequences

Builds use conventional Maven layout and a pinned Maven version. Tests remain in Java. The initial smoke tests verify the build wiring rather than domain behavior.
