# Changelog

All notable changes to this project are documented here.

## [1.0.0] - 2026-12-04

### Added
- Client-side companion fix for FNAF: Management Wanted (alpha 1.0.0 snapshot 1.1) on Minecraft 1.21.1 / NeoForge 21.1.268+.
- Mixin forcing `ShaderMods.veilLighting()` to `false`, switching Management Wanted's whole lighting subsystem to its built-in vanilla fallback so daylight renders at normal brightness again; the MW flashlight keeps working through its lightmap boost path.
- Mixin plugin gate: the patch stays fully inert when `fnafmw` is not installed; `required = false` / `defaultRequire = 0` so a future MW rename of the gate disables the fix quietly instead of crashing.
