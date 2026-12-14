# Contributing

Use English for code, documentation, commit messages, issues and pull requests.

1. Discuss the problem and acceptance criteria.
2. Create a focused branch from `main`.
3. Implement the smallest useful change with tests.
4. Run `./mvnw clean verify` (or `mvnw.cmd clean verify` on Windows).
5. Open a pull request describing the motivation, changes, tests and limitations.
6. Review before merging. Do not commit directly to `main`.

Prefer small, descriptive commits such as `feat: add action metadata` or `test: cover invalid transitions`.

Develop the application and framework iteratively: start with a concrete domain need, extract reusable abstractions only when justified, then validate them in Diploma.

Record significant architectural decisions in `docs/adr/`. Use only original or authorized material, synthetic data, and no credentials or confidential information. Do not copy private specifications or proprietary source code into this public repository.

## Coding style

Use one tab per structural indentation level and spaces for horizontal alignment when necessary. The visual width of a tab is a developer preference, not a project constraint. Use two spaces for YAML indentation because YAML does not permit tabs for indentation. Preserve the original formatting of third-party files, including the Maven Wrapper scripts.
