package network.vonix.fnafmwdarknessfix.mixin;

import java.util.List;
import java.util.Set;
import net.neoforged.fml.loading.LoadingModList;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/**
 * Keeps the patch fully inert when FNAF: Management Wanted is not installed:
 * the mixin is only applied if the fnafmw mod file is present at load time.
 */
public final class FnafDarknessFixMixinPlugin implements IMixinConfigPlugin {

    private boolean fnafPresent;

    @Override
    public void onLoad(String mixinPackage) {
        this.fnafPresent = LoadingModList.get().getModFileById("fnafmw") != null;
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        return this.fnafPresent;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, IMixinInfo mixinInfo) {
    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, IMixinInfo mixinInfo) {
    }
}
