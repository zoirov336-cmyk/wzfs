package uz.wzf.visual.cosmetics;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.particle.ParticleTypes;
import uz.wzf.visual.WzfVisualClient;

import java.util.Random;

public class WinterSnowRenderer {
    private static final Random RNG = new Random();

    public static void tick(MinecraftClient client) {
        if (!WzfVisualClient.CONFIG.snowfallEnabled || client.world == null || client.player == null) return;
        int spawns = Math.max(1, WzfVisualClient.CONFIG.snowfallDensity / 25);
        for (int i = 0; i < spawns; i++) {
            double px = client.player.getX() + (RNG.nextDouble() - 0.5) * 18.0;
            double py = client.player.getY() + 3.0 + RNG.nextDouble() * 6.0;
            double pz = client.player.getZ() + (RNG.nextDouble() - 0.5) * 18.0;
            client.world.addParticle(ParticleTypes.SNOWFLAKE, px, py, pz,
                    0.02 * WzfVisualClient.CONFIG.snowfallWindSpeed, -0.06, 0.01);
        }
    }

    public static void render(WorldRenderContext context) {
        // Handled natively via lightweight Minecraft SNOWFLAKE particle emitter for maximum FPS
    }
}
