# FNAF MW Darkness Fix

A client-side **companion fix** for [Five Nights at Freddy's: Management Wanted](https://www.curseforge.com/minecraft/mc-mods/management-wanted) (FNAF MW) on Minecraft 1.21.1 / NeoForge. Made for the **Fazbear's New Frontier** server pack on Vonix Network, where the bug showed up.

**Requires the original mod** — Five Nights at Freddy's: Management Wanted, alpha 1.0.0 snapshot 1.1 (the build this fix was made against). This mod does nothing on its own and is fully inert when Management Wanted is not installed.

## The bug

Management Wanted routes all of its custom lighting through [Veil](https://www.curseforge.com/minecraft/mc-mods/veil) whenever Veil is installed and no Iris/Oculus shader mod is present — one method, `ShaderMods.veilLighting()`, is the gate for the whole subsystem (Veil area/point lights, the voxel shadow grid, inscattering, and the dynamic albedo/normal buffers, switched on in `MWLightBufferWarmup`).

In the alpha snapshot build, that Veil lighting path leaves the world drastically under-lit: **dark even at midday**, bad enough that players need a flashlight, torches, or night vision to see. OVDR Studios' own changelogs show a string of Veil lighting fixes in this area, and players in their Discord have resorted to disabling Veil's lighting while keeping Veil installed.

## The fix

One mixin forces `ShaderMods.veilLighting()` to return `false`. Every caller of that gate lives in Management Wanted's own lighting subsystem (`MWClient`, `MWClientEvents`, `MWClientLightHooks`, `MWBlockLightManager`, `MWFlashlightDynamicLight`, `MWLightBufferWarmup`, `MWClientPacketHandlers`), so the whole subsystem switches coherently to the mod's **own built-in vanilla fallback** — the exact configuration MW runs in when Veil is absent:

- Daylight and the vanilla lightmap render at normal brightness again.
- MW's flashlight still works — in fallback mode it boosts the vanilla lightmap instead (`DynamicLightLevelRendererMixin` + `MWFlashlightDynamicLight`).
- Veil stays installed (Management Wanted depends on it for other features); only the lighting takeover is off.

**Trade-off:** MW's decorative Veil light fixtures (stage lights, area lights) stop emitting their custom glow while this fix is installed. Their blocks still render and vanilla light emission is unaffected.

## Safety

- Client-side only; the mixin is registered in the `client` section and gated by a mixin plugin that refuses to apply when `fnafmw` is absent.
- String mixin target with `remap = false`, `required = false`, `defaultRequire = 0` — if a future MW update renames the gate, the fix quietly does nothing instead of crashing.
- Registers no blocks, items, entities, payloads, commands, or gameplay events.

## Install

Drop `fnafmwdarknessfix-1.21.1-1.0.0.jar` into the client `mods` folder alongside Management Wanted. Remove it to restore MW's Veil lighting.

## Requirements

- Minecraft 1.21.1
- NeoForge 21.1.268+
- Five Nights at Freddy's: Management Wanted (alpha 1.0.0 snapshot 1.1)
- Java 21

## License

LGPL-3.0-or-later. A Vonix Network companion fix — not affiliated with OVDR Studios.
