package uz.wzf.visual.mixin;

import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import uz.wzf.visual.WzfVisualClient;

@Mixin(GameRenderer.class)
public class GameRendererMixin {
    @Inject(method = "tiltViewWhenHurt", at = @At("HEAD"), cancellable = true)
    private void wzf$noHurtCam(MatrixStack matrices, float tickDelta, CallbackInfo ci) {
        if (WzfVisualClient.CONFIG != null && WzfVisualClient.CONFIG.noHurtCamEnabled) {
            ci.cancel();
        }
    }
}
