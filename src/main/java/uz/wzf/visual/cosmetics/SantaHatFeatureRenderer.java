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

public class SantaHatFeatureRenderer extends FeatureRenderer<PlayerEntityRenderState, PlayerEntityModel> {
    private static final Identifier TEXTURE = Identifier.of(WzfVisualClient.MOD_ID, "textures/entity/santa_hat.png");
    private final ModelPart brim;
    private final ModelPart cone;
    private final ModelPart pomPom;

    public SantaHatFeatureRenderer(FeatureRendererContext<PlayerEntityRenderState, PlayerEntityModel> context) {
        super(context);
        ModelPart root = createHatModel().createModel();
        this.brim = root.getChild("brim");
        this.cone = root.getChild("cone");
        this.pomPom = root.getChild("pom_pom");
    }

    private static TexturedModelData createHatModel() {
        ModelData data = new ModelData();
        ModelPartData root = data.getRoot();
        root.addChild("brim",
                ModelPartBuilder.create().uv(0, 0).cuboid(-4.5F, -9.2F, -4.5F, 9.0F, 2.0F, 9.0F),
                ModelTransform.NONE);
        root.addChild("cone",
                ModelPartBuilder.create().uv(0, 12).cuboid(-3.2F, -14.0F, -3.2F, 6.4F, 5.0F, 6.4F),
                ModelTransform.rotation(-0.18F, 0.0F, 0.08F));
        root.addChild("pom_pom",
                ModelPartBuilder.create().uv(0, 24).cuboid(-1.5F, -15.6F, 1.4F, 3.0F, 3.0F, 3.0F),
                ModelTransform.NONE);
        return TexturedModelData.of(data, 64, 32);
    }

    @Override
    public void render(MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light,
                       PlayerEntityRenderState state, float limbAngle, float limbDistance) {
        if (!WzfVisualClient.CONFIG.santaHatEnabled || state.invisible) return;

        matrices.push();
        this.getContextModel().head.rotate(matrices);
        if (WzfVisualClient.CONFIG.santaHatPomPomBounce) {
            float bounce = MathHelper.sin(Util.getMeasuringTimeMs() / 220.0F) * 0.04F;
            this.pomPom.pivotY = bounce;
        }
        VertexConsumer consumer = vertexConsumers.getBuffer(RenderLayer.getEntityCutoutNoCull(TEXTURE));
        this.brim.render(matrices, consumer, light, OverlayTexture.DEFAULT_UV);
        this.cone.render(matrices, consumer, light, OverlayTexture.DEFAULT_UV);
        this.pomPom.render(matrices, consumer, light, OverlayTexture.DEFAULT_UV);
        matrices.pop();
    }
}
