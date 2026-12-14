# ADR 0003: Use an initial multi-project workspace

## Status

Accepted

## Context

Develop Naked Java and Diploma together so real application requirements drive framework design.

## Decision

Use one Git repository named `naked-diploma` and a Maven reactor with two distinct JAR projects, `naked-java/` and `diploma/`. Neither project occupies the repository root or owns the other. The repository owner will rename the existing `diploma` repository after merging the bootstrap pull request. The repository name is independent of the Maven artifact coordinates. Share initial build configuration through the root parent POM. Keep the framework independent of the application. Add the application-to-framework dependency when a real use case requires it.

## Consequences

Changes can be tested together. Splitting the repositories later will require making each child POM self-contained or publishing a shared parent. JPMS, persistence and web technology remain undecided.
