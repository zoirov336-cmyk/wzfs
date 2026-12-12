package uz.wzf.visual.mixin;

import net.minecraft.client.render.LightmapTextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import uz.wzf.visual.WzfVisualClient;

@Mixin(LightmapTextureManager.class)
public class LightmapTextureManagerMixin {
    @ModifyVariable(method = "update", at = @At("STORE"), ordinal = 3)
    private float wzf$fullBrightBoost(float gamma) {
        if (WzfVisualClient.CONFIG != null && WzfVisualClient.CONFIG.fullBrightEnabled) {
            return 12.0F;
        }
        return gamma;
    }
}
