package uz.wzf.visual.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import uz.wzf.visual.WzfVisualClient;

@Mixin(InGameOverlayRenderer.class)
public class InGameOverlayRendererMixin {
    @Inject(method = "renderFireOverlay", at = @At("HEAD"))
    private static void wzf$lowFire(MatrixStack matrices, VertexConsumerProvider vertexConsumers, CallbackInfo ci) {
        if (WzfVisualClient.CONFIG != null && WzfVisualClient.CONFIG.lowFireEnabled) {
            float offset = -0.55F * (1.0F - WzfVisualClient.CONFIG.lowFireScale);
            matrices.translate(0.0F, offset, 0.0F);
        }
    }
}
