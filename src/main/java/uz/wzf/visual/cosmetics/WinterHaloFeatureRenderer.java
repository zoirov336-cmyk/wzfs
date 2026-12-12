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
import net.minecraft.util.math.RotationAxis;
import uz.wzf.visual.WzfVisualClient;

public class WinterHaloFeatureRenderer extends FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel> {
    private static final Identifier TEXTURE = Identifier.of(WzfVisualClient.MOD_ID, "textures/entity/winter_halo.png");
    private final ModelPart ring;

    public WinterHaloFeatureRenderer(FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel> context) {
        super(context);
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("ring",
                ModelPartBuilder.create().uv(0, 0).cuboid(-5.0F, -0.5F, -5.0F, 10.0F, 1.0F, 10.0F),
                ModelTransform.NONE);
        this.ring = TexturedModelData.of(data, 32, 32).createModel().getChild("ring");
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light,
                       PlayerEntityRenderState state, float limbAngle, float limbDistance) {
        if (!WzfVisualClient.CONFIG.winterHaloEnabled || state.invisible) return;

        float angle = (Util.getMeasuringTimeMs() / 1000.0F) * 1.4F * WzfVisualClient.CONFIG.winterHaloSpeed;
        matrices.push();
        this.getContextModel().head.rotate(matrices);
        matrices.translate(0.0F, -0.95F, 0.0F);
        matrices.multiply(RotationAxis.POSITIVE_Y.rotation(angle));

        VertexConsumer consumer = vertexConsumers.getBuffer(RenderLayer.getEntityTranslucentEmissive(TEXTURE));
        this.ring.render(matrices, consumer, 0x00F000F0, OverlayTexture.DEFAULT_UV);
        matrices.pop();
    }
}
