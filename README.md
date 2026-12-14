# UCUCraft WorldEvents

Scheduled world events, active-event login notices, and Enderstone Blight ore deposits on Paper.

Targets Paper 26.4 and Java 25. Build from this checkout with `sh gradlew build`.

With Weather and Dynmap installed, the World events layer shows the bounding rectangle of each running Blight. The rectangle includes gaps between affected chunks. The read-only `WorldEvent.mapBounds()` hook returns two opposite corners, or an empty list for a server-wide event.

[Event implementations](src/main/java/net/ucucraft/worldevents/events)
