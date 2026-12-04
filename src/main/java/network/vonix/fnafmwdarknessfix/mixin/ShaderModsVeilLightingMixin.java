package network.vonix.fnafmwdarknessfix.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Forces FNAF: Management Wanted's {@code ShaderMods.veilLighting()} gate to false.
 *
 * <p>That single method decides whether Management Wanted uses its Veil-based
 * lighting stack (Veil area/point lights, voxel shadow grid, inscattering, dynamic
 * albedo/normal buffers) or its vanilla fallback. Every caller of the gate lives in
 * MW's own lighting subsystem (MWClient, MWClientEvents, MWClientLightHooks,
 * MWBlockLightManager, MWFlashlightDynamicLight, MWLightBufferWarmup,
 * MWClientPacketHandlers), so flipping the gate switches the whole subsystem
 * coherently — the exact configuration MW runs in when Veil is not installed.
 *
 * <p>String target + remap = false: this mod compiles and loads without the host
 * mod present, and the mixin plugin keeps it fully inert when fnafmw is absent.
 */
@Mixin(targets = "net.ovdr.fnafmw.client.ShaderMods", remap = false)
public abstract class ShaderModsVeilLightingMixin {

    @Inject(method = "veilLighting", at = @At("HEAD"), cancellable = true, remap = false)
    private static void fnafmwdarknessfix$forceVanillaLighting(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(false);
    }
}
