package network.vonix.fnafmwdarknessfix;

import net.neoforged.fml.ModList;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.api.distmarker.Dist;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Client-side companion fix for Five Nights at Freddy's: Management Wanted (fnafmw).
 *
 * <p>Management Wanted routes ALL of its custom lighting through Veil whenever Veil is
 * installed and no Iris/Oculus shader mod is present: {@code ShaderMods.veilLighting()}
 * is the single gate. In the alpha 1.0.0 snapshot 1.1 build that Veil lighting path
 * leaves the world drastically under-lit — dark even at midday — so players need a
 * flashlight, torches, or night vision to see.
 *
 * <p>This mod's only patch (see {@code ShaderModsVeilLightingMixin}) forces that one
 * gate to {@code false}. Management Wanted then uses its own built-in vanilla
 * fallback path — the same code it runs when Veil is absent — including its
 * lightmap-based flashlight boost. Veil stays installed (Management Wanted depends
 * on it for other features); only the lighting takeover is switched off.
 *
 * <p>Registers no blocks, items, entities, payloads, commands, or gameplay events.
 * Inert when fnafmw is not installed (the mixin plugin refuses to apply).
 */
@Mod(FnafMwDarknessFix.MODID)
public final class FnafMwDarknessFix {

    public static final String MODID = "fnafmwdarknessfix";
    private static final Logger LOGGER = LoggerFactory.getLogger(MODID);

    public FnafMwDarknessFix() {
        if (FMLEnvironment.dist == Dist.CLIENT) {
            boolean fnafPresent = ModList.get().isLoaded("fnafmw");
            if (fnafPresent) {
                LOGGER.info("[{}] active: FNAF Management Wanted Veil lighting takeover disabled — vanilla daylight restored, MW flashlight fallback stays on", MODID);
            } else {
                LOGGER.info("[{}] loaded but fnafmw is not installed; patch stays inert", MODID);
            }
        }
    }
}
