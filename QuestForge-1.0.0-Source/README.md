# QuestForge

Daily mining contracts with a progress inventory. A standalone MBY Tech Java portfolio project.

## Features
- UTC daily rotating ore objective, persisted progress and one XP claim per day.
- 27-slot read-only reward menu and click/drag protection.
- Tracks player-placed target ores to discourage simple farming. World edits and explosions are not covered.

## Installation
- Java 21; Folia 1.21.8 API target. Paper 1.21.8 is an additional intended target, not yet runtime-tested.
- Drop the release JAR into plugins/ and restart. Edit config.yml while stopped.
- Build from source: `mvn clean verify`. No other plugins required.

## Commands
`/questforge [status|claim|menu]`

Permissions: `questforge.use` (default: true); `questforge.admin` (operators).
Data snapshots are saved asynchronously every 15 seconds and on shutdown. Back up the plugin directory; an unclean shutdown can lose recent activity.

## Verification
Compiled against Folia 1.21.8 API; see portfolio test report. Runtime smoke testing on a staging server is still required. This is an initial release, not a production performance or compatibility guarantee.

## License
MIT.
