# UCUCraft WorldEvents agent guide

Start with `src/main/resources/config.yml`, `WorldEventsPlugin` and `events/endstone`. Blight queries Countries claims and uses Items ore IDs. Preserve the event restoration and restart paths when changing block replacement.

[Event implementations](src/main/java/net/ucucraft/worldevents/events) · [Plugin conventions](https://github.com/ucucraft/ucucraft-map/blob/main/CONVENTIONS.md) · [Workspace map](https://github.com/ucucraft/ucucraft-map/blob/main/WORKSPACE_MAP.md)

Build from this checkout with Java 25 and `sh gradlew build`.

- Known bugs and what is still to test live in [TESTING.md](TESTING.md), one GitHub issue per entry. Add an entry when you find a bug or leave something untested, then run `scripts/sync_issues.py` from ucucraft/.github to open its issue.
