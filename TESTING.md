# Testing and known bugs

This file feeds the repo's GitHub issues. Each `###` entry under **Known bugs** becomes a Bug issue, and each one under **To test** a Testing issue. After adding entries, run `python3 scripts/sync_issues.py <path to this checkout>` from [ucucraft/.github](https://github.com/ucucraft/.github). It opens the missing issues and writes their numbers after the headings. When an issue is closed, remove its entry.

## Known bugs

No known bugs. The plugin has no automated tests yet.

## To test

### Scheduling commands · #2

**Kind:** Needs testing · **Environment:** scratch Paper 26.4 server

- [ ] `list`, `info`, `start` with and without a duration, `stop`
- [ ] `schedule … in <delay>` and `… at <time>`, `cancel`
- [ ] `time` with manual, periodic, fixed and random, with and without jitter
- [ ] Schedules survive a restart and `/worldevent reload`

### Enderstone Blight on a real world · #3

**Kind:** Needs testing · **Environment:** scratch server on the Sundered Sea world with Countries, Items, Weather and Dynmap

- [ ] A Blight places the five Enderstone ores and skips claimed land
- [ ] Progress is broadcast; a player who joins during it gets the notice; the Weather season line shows it nearby
- [ ] The Dynmap rectangle matches the affected area
- [ ] After the event, chunks are restored from backup, including chunks that were unloaded; a broken backup is quarantined
- [ ] Stopping the server mid-Blight and starting again resumes or restores cleanly
