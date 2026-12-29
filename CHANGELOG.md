# Changelog (Minecraft 1.19.2)

## 0.5.2

- Fixed: windchests and windchest controllers kept their old direction when a structure was rotated or mirrored (schematics, contraptions, ships), which left the pipes on them silent.
- Fixed: pipes and pipe bases mounted on a wall kept their old direction when a structure was mirrored.

## 0.5.1

Port of Create: Sound of Steam 0.5.1 by FinchyMcFinch to Minecraft 1.19.2. Unofficial, not supported by the original authors.

- Requires Forge 43 and Create 0.5.1.i (tested with Forge 43.5.2).
- MixinExtras is included in the jar, because Create for 1.19.2 does not ship it.
- The Piccolo is crafted with a mangrove log, because 1.19.2 has no cherry log.
- Fixed: the pipe base, windchests, Subbass, Trompette and Nasard dropped nothing when mined.
- Fixed: windchests wrote a line to the log on every fan update.
