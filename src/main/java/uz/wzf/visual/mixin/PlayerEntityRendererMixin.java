package uz.wzf.visual.mixin;

import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import uz.wzf.visual.cosmetics.FieryWingsFeatureRenderer;
import uz.wzf.visual.cosmetics.SantaHatFeatureRenderer;
import uz.wzf.visual.cosmetics.WinterHaloFeatureRenderer;

@Mixin(PlayerEntityRenderer.class)
public abstract class PlayerEntityRendererMixin {
    @Inject(method = "<init>", at = @At("TAIL"))
    private void wzf$registerCosmeticFeatures(EntityRendererFactory.Context ctx, boolean slim, CallbackInfo ci) {
        PlayerEntityRenderer renderer = (PlayerEntityRenderer) (Object) this;
        renderer.addFeature(new FieryWingsFeatureRenderer(renderer));
        renderer.addFeature(new SantaHatFeatureRenderer(renderer));
        renderer.addFeature(new WinterHaloFeatureRenderer(renderer));
    }
}
