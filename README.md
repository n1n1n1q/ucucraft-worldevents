# UCUCraft World Events

> **Archived.** World events and the Enderstone Blight are now part of [UCUCraft Weather](https://github.com/ucucraft/ucucraft-weather#world-events-and-the-enderstone-blight). Remove `UcucraftWorldEvents.jar` from the server; Weather copies `plugins/UcucraftWorldEvents/` to `plugins/UcucraftWeather/world-events/` on its next start. Open testing items moved to Weather issues [#11](https://github.com/ucucraft/ucucraft-weather/issues/11) and [#12](https://github.com/ucucraft/ucucraft-weather/issues/12).

Scheduled world events, active-event login notices, and Enderstone Blight ore deposits on Paper.

Targets Paper 26.4 and Java 25. Build from this checkout with `sh gradlew build`.

With Weather and Dynmap installed, the World events layer shows the bounding rectangle of each running Blight. The rectangle includes gaps between affected chunks. The read-only `WorldEvent.mapBounds()` hook returns two opposite corners, or an empty list for a server-wide event.

## Commands

`/worldevent` (alias `/wevent`) is admin only. With no arguments it shows the help.

| Command | Effect |
|---|---|
| `/worldevent help` | List the commands |
| `/worldevent list` | Every event and whether it is running |
| `/worldevent info <event>` | Schedule and state of one event |
| `/worldevent start <event> [duration]` | Start an event now |
| `/worldevent stop <event>` | Stop a running event |
| `/worldevent schedule <event> in <delay>` or `… at <time>` | Plan the next run |
| `/worldevent cancel <event>` | Cancel the planned run |
| `/worldevent time <event> manual\|periodic <interval>\|fixed <times>\|random <min> <max>` | Change how often it runs, optionally followed by `jitter none` or `jitter <distribution> <before> <after>` |
| `/worldevent reload` | Reload the configuration and language |

## Permissions

| Permission | Default | Grants |
|---|---|---|
| `ucucraft.worldevents.admin` | op | Every `/worldevent` command (parent of the nodes below) |
| `ucucraft.worldevents.admin.<subcommand>` | op | One subcommand: `list`, `info`, `start`, `stop`, `schedule`, `cancel`, `time`, `reload` |

## Messages

Chat messages use the `[Events]` prefix in dark purple (`[Події]` in Ukrainian). Event starts, ends and Blight progress are broadcast in chat, and players who join during an event get a notice. The plugin sends nothing to the action bar, boss bar or titles, and follows the [plugin conventions](https://github.com/ucucraft/ucucraft-map/blob/main/CONVENTIONS.md). With Weather installed, a running Blight near a player also appears in the Weather season line. `lang/en.yml` and `lang/uk.yml` hold the text; pick one with `messages.language` in `config.yml`. New keys are added to an existing file on startup and edited values are kept.

[Event implementations](src/main/java/net/ucucraft/worldevents/events)
