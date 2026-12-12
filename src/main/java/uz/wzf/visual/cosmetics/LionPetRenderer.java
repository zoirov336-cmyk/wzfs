package uz.wzf.visual.cosmetics;

import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import net.minecraft.util.math.Vec3d;
import uz.wzf.visual.WzfVisualClient;

public class LionPetRenderer {
    private static final Identifier TEXTURE = Identifier.of(WzfVisualClient.MOD_ID, "textures/entity/lion_pet.png");
    private static Vec3d petPos = Vec3d.ZERO;
    private static boolean initialized = false;
    private static ModelPart lionRoot;

    private static void ensureModel() {
        if (lionRoot != null) return;
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("body", ModelPartBuilder.create().uv(0, 0).cuboid(-3.0F, -4.0F, -4.0F, 6.0F, 5.0F, 8.0F), ModelTransform.NONE);
        root.addChild("mane", ModelPartBuilder.create().uv(0, 14).cuboid(-4.0F, -7.0F, -7.0F, 8.0F, 7.0F, 4.0F), ModelTransform.NONE);
        root.addChild("head", ModelPartBuilder.create().uv(24, 14).cuboid(-2.5F, -6.0F, -9.0F, 5.0F, 5.0F, 4.0F), ModelTransform.NONE);
        lionRoot = TexturedModelData.of(data, 64, 32).createModel();
    }

    public static void tick(MinecraftClient client) {
        if (!WzfVisualClient.CONFIG.lionPetEnabled || client.player == null) return;
        float dist = WzfVisualClient.CONFIG.lionPetDistance;
        double yawRad = Math.toRadians(client.player.getYaw() + 90.0);
        double offsetAngle = WzfVisualClient.CONFIG.lionPetOrbitMode
                ? (Util.getMeasuringTimeMs() / 900.0)
                : yawRad + 0.75;
        Vec3d target = client.player.getPos().add(Math.cos(offsetAngle) * dist, 0.25, Math.sin(offsetAngle) * dist);
        if (!initialized) {
            petPos = target;
            initialized = true;
        } else {
            petPos = petPos.lerp(target, 0.16);
        }
    }

    public static void render(WorldRenderContext context) {
        if (!WzfVisualClient.CONFIG.lionPetEnabled || !initialized) return;
        ensureModel();

        MatrixStack matrices = context.matrixStack();
        if (matrices == null || context.consumers() == null) return;

        Vec3d cam = context.camera().getPos();
        float bob = MathHelper.sin(Util.getMeasuringTimeMs() / 280.0F) * 0.06F;

        matrices.push();
        matrices.translate(petPos.x - cam.x, petPos.y - cam.y + bob, petPos.z - cam.z);
        matrices.scale(0.68F, 0.68F, 0.68F);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(-MinecraftClient.getInstance().player.getYaw()));

        int light = WzfVisualClient.CONFIG.lionPetManeGlow ? 0x00F000F0 : 0x00F000C0;
        VertexConsumer vc = context.consumers().getBuffer(RenderLayer.getEntityCutoutNoCull(TEXTURE));
        lionRoot.render(matrices, vc, light, OverlayTexture.DEFAULT_UV);
        matrices.pop();
    }
}
