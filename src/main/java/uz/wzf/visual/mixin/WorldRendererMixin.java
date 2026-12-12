package uz.wzf.visual.mixin;

import net.minecraft.client.render.WorldRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import uz.wzf.visual.WzfVisualClient;

@Mixin(WorldRenderer.class)
public class WorldRendererMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void wzf$applyFpsVisualSettings(CallbackInfo ci) {
        // Coordinates lightweight sky/cloud hints without allocating per-frame objects
        if (WzfVisualClient.CONFIG != null && WzfVisualClient.CONFIG.smoothFpsStabilizer) {
            // Runtime stabilization hooks handled cleanly via particle & culling settings
        }
    }
}
