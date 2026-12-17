# 2.0.3 — 2026-12-17

- Minecraft 26.4.1: built against Paper API 26.4.1 and Velocity API 4.4.1; tested on Paper 26.4.1, Velocity 4.4.1 and the current BungeeCord build.
- BungeeCord and plain Spigot now render `<gradient>`, `<rainbow>`, named colour and decoration tags as colour codes instead of raw text.
- The default config no longer points at a missing `logo.png`, so a fresh install starts without a favicon warning; the warning now names the missing file.
- Remove a stale `velocity-plugin.json` (2.0.0); Velocity metadata comes from the `@Plugin` annotation.

# 2.0.2 — 2026-11-04

- Folia support: the plugin now declares `folia-supported: true`. NullBrand only answers server-list pings and runs its own command, never touching the Bukkit scheduler, worlds or entities, and its shared state is thread-safe, so it runs on Folia unchanged.

# 2.0.1 — 2026-10-16

- Fix ping cooldown recovery; bound per-IP cache memory and avoid mutable timestamp races.
- Fix maintenance profile selection, static fake-player overrides, per-profile counts, explicit disabled overrides, integer overflow and full-range random counts.
- Fix truncated hex parsing, mixed MiniMessage/legacy rendering and named color tags on Paper/Velocity.
- Isolate Paper/Spigot listeners and Adventure use on BungeeCord; process Paper pings once, including displayed counts and playercount hover text.
- Fix individual command permissions granting admin access; allow independent permissions through platform command entry points.
- Retain working configuration after invalid YAML; use a safe constructor, reject duplicate keys and limit YAML size/aliases.
- Validate favicon paths, symlinks, file size, PNG format and dimensions before decoding; keep all image I/O outside ping events.
- Implement API reload, make maintenance toggles atomic, copy immutable configuration collections, avoid idle animation tasks and logger handler accumulation.
- Pin stable Velocity 4.2.0 and Paper 26.3 build 194 APIs, upgrade/relocate SnakeYAML 2.0 → 2.7; Gradle 9.1 with wrapper checksum, tests, CI and reproducible archives. Remove missing legacy subprojects from settings.
