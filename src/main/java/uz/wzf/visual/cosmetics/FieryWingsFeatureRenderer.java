package uz.wzf.visual.cosmetics;

import net.minecraft.client.model.ModelData;
import net.minecraft.client.model.ModelPart;
import net.minecraft.client.model.ModelPartBuilder;
import net.minecraft.client.model.ModelPartData;
import net.minecraft.client.model.ModelTransform;
import net.minecraft.client.model.TexturedModelData;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.entity.feature.FeatureRenderer;
import net.minecraft.client.render.entity.feature.FeatureRendererContext;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;
import net.minecraft.util.Util;
import net.minecraft.util.math.MathHelper;
import uz.wzf.visual.WzfVisualClient;

public class FieryWingsFeatureRenderer extends FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel> {
    private static final Identifier TEXTURE = Identifier.of(WzfVisualClient.MOD_ID, "textures/entity/fiery_wings.png");
    private final ModelPart leftWing;
    private final ModelPart rightWing;

    public FieryWingsFeatureRenderer(FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel> context) {
        super(context);
        ModelPart root = createWingsModel().createModel();
        this.leftWing = root.getChild("left_wing");
        this.rightWing = root.getChild("right_wing");
    }

    private static TexturedModelData createWingsModel() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("left_wing",
                ModelPartBuilder.create().uv(0, 0).cuboid(0.0F, -6.0F, 0.0F, 14.0F, 18.0F, 1.0F),
                ModelTransform.pivot(1.5F, 2.0F, 2.2F));
        root.addChild("right_wing",
                ModelPartBuilder.create().uv(0, 0).mirrored().cuboid(-14.0F, -6.0F, 0.0F, 14.0F, 18.0F, 1.0F),
                ModelTransform.pivot(-1.5F, 2.0F, 2.2F));
        return TexturedModelData.of(data, 32, 32);
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light,
                       PlayerEntityRenderState state, float limbAngle, float limbDistance) {
        if (!WzfVisualClient.CONFIG.fieryWingsEnabled || state.invisible) return;

        float time = (Util.getMeasuringTimeMs() / 1000.0F) * WzfVisualClient.CONFIG.fieryWingsFlapSpeed;
        float flap = MathHelper.sin(time * 3.2F) * 0.28F + 0.35F;
        float scale = WzfVisualClient.CONFIG.fieryWingsScale;

        matrices.push();
        this.getContextModel().body.rotate(matrices);
        matrices.scale(scale, scale, scale);

        this.leftWing.yaw = -flap;
        this.rightWing.yaw = flap;

        // Emissive full-bright flame light (0xF000F0) so fiery wings glow in winter nights
        VertexConsumer consumer = vertexConsumers.getBuffer(RenderLayer.getEntityTranslucentEmissive(TEXTURE));
        this.leftWing.render(matrices, consumer, 0x00F000F0, OverlayTexture.DEFAULT_UV);
        this.rightWing.render(matrices, consumer, 0x00F000F0, OverlayTexture.DEFAULT_UV);
        matrices.pop();
    }
}
