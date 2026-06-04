package org.m1.hullbackpatches.client.renderer;

import com.fruityspikes.whaleborne.client.renderers.WhaleWidgetRenderer;
import com.fruityspikes.whaleborne.server.entities.WhaleWidgetEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

public class HullbackChestRenderer extends WhaleWidgetRenderer<WhaleWidgetEntity> {
    public static final ResourceLocation TEXTURE =
            ResourceLocation.withDefaultNamespace("textures/entity/chest/normal.png");

    private final ModelPart lid;
    private final ModelPart body;
    private final ModelPart lock;

    public HullbackChestRenderer(EntityRendererProvider.Context context) {
        super(context);
        ModelPart root = context.bakeLayer(ModelLayers.CHEST);
        this.lid  = root.getChild("lid");
        this.body = root.getChild("bottom");
        this.lock = root.getChild("lock");
    }

    @Override // she push on my pose till i render
    public void render(WhaleWidgetEntity entity, float entityYaw, float partialTick,
                       PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        poseStack.pushPose();
        poseStack.translate(0.0D, 0.0D, 0.0625D);

        poseStack.translate(0.0D, 0.5D, 0.0D);
        poseStack.mulPose(Axis.YP.rotationDegrees(
                360.0F - Mth.rotLerp(partialTick, entity.prevWidgetYRot, entity.getYRot())
        ));

        poseStack.scale(1.0F, 1.0F, 1.0F);
        poseStack.translate(-0.4375D , -0.45D, -0.55D);

        VertexConsumer vertexConsumer = buffer.getBuffer(
                RenderType.entityCutout(TEXTURE)
        );

        lid.xRot = 0.0F;
        lid.render(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY);
        lock.render(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY);
        body.render(poseStack, vertexConsumer, packedLight, OverlayTexture.NO_OVERLAY);
        poseStack.popPose();
    }
    @Override
    @NotNull
    public ResourceLocation getTextureLocation(WhaleWidgetEntity entity) {
        return TEXTURE;
    }
}