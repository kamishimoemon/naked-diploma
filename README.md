# Naked Diploma

A temporary shared workspace for two independent projects: Naked Java, a reusable Naked Objects framework, and Diploma, an academic transcript and diploma management application.

The repository will be renamed from `diploma` to `naked-diploma` after this bootstrap pull request is merged. The names and Maven coordinates of both projects remain unchanged.

## Workspace

- [`naked-java/`](naked-java): reusable Naked Objects framework.
- [`diploma/`](diploma): companion application.

## Build

Install an OpenJDK 25 distribution. Maven Wrapper downloads the pinned Maven distribution on first use.

```sh
./mvnw clean verify
```

On Windows, use `mvnw.cmd clean verify`.

Build an individual project with `./mvnw -pl naked-java verify` or `./mvnw -pl diploma verify`.

This is an initial workspace, not a functional application. Each module contains a build smoke test. No runtime dependencies or JPMS descriptors have been added yet.

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md) and [architecture decisions](docs/adr/).

## License

Apache License 2.0. See [LICENSE](LICENSE) and [NOTICE](NOTICE).
