package uz.wzf.visual.mixin;

import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import uz.wzf.visual.WzfVisualClient;

@Mixin(ParticleManager.class)
public class ParticleManagerMixin {
    private int wzf$particleCounter = 0;

    @Inject(method = "addBlockBreakParticles", at = @At("HEAD"), cancellable = true)
    private void wzf$skipBlockBreakParticles(BlockPos pos, BlockState state, CallbackInfo ci) {
        if (WzfVisualClient.CONFIG != null && WzfVisualClient.CONFIG.disableBlockBreakParticles) {
            ci.cancel();
        }
    }

    @Inject(method = "addParticle(Lnet/minecraft/particle/ParticleEffect;DDDDDD)Lnet/minecraft/client/particle/Particle;",
            at = @At("HEAD"), cancellable = true)
    private void wzf$capParticlesForMaxFps(ParticleEffect parameters, double x, double y, double z,
                                           double velocityX, double velocityY, double velocityZ,
                                           CallbackInfoReturnable<Particle> cir) {
        if (WzfVisualClient.CONFIG == null) return;
        int limit = WzfVisualClient.CONFIG.particleLimit;
        wzf$particleCounter = (wzf$particleCounter + 1) % 1000;
        if (limit < 200 && wzf$particleCounter % 3 == 0) {
            cir.setReturnValue(null);
        }
    }
}
