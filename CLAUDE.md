# UCUCraft WorldEvents agent guide

Start with `src/main/resources/config.yml`, `WorldEventsPlugin` and `events/endstone`. Blight queries Countries claims and uses Items ore IDs. Preserve the event restoration and restart paths when changing block replacement.

[Event implementations](src/main/java/net/ucucraft/worldevents/events) · [Plugin conventions](https://github.com/ucucraft/ucucraft-map/blob/main/CONVENTIONS.md) · [Workspace map](https://github.com/ucucraft/ucucraft-map/blob/main/WORKSPACE_MAP.md)

Build from this checkout with Java 25 and `sh gradlew build`.
