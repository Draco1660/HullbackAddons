package org.m1.hullbackpatches.client.renderer;

import com.fruityspikes.whaleborne.client.renderers.WhaleWidgetRenderer;
import com.fruityspikes.whaleborne.server.entities.WhaleWidgetEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;
import org.m1.hullbackpatches.Hullbackpatches;

public class HullbackChestRenderer extends WhaleWidgetRenderer<WhaleWidgetEntity> {

    public static final ResourceLocation TEXTURE = new ResourceLocation(
            Hullbackpatches.MODID, "textures/entity/hullback_chest.png"
    );

    public HullbackChestRenderer(EntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public void render(WhaleWidgetEntity entity, float entityYaw, float partialTick,
                       PoseStack poseStack, MultiBufferSource buffer, int packedLight) {
        // Skip super.render() entirely to avoid the SailEntity cast
        poseStack.pushPose();

        float f = (float) entity.getHurtTime() - partialTick;
        float f1 = entity.getDamage() - partialTick;
        if (f1 < 0.0F) f1 = 0.0F;
        if (f > 0.0F) {
            poseStack.mulPose(Axis.XP.rotationDegrees(
                    Mth.sin(f) * f * f1 / 10.0F * (float) entity.getHurtDir()
            ));
        }

        poseStack.translate(0.0F, 1.5F, 0.0F);
        poseStack.mulPose(Axis.XP.rotationDegrees(180));
        poseStack.mulPose(Axis.YP.rotationDegrees(
                Mth.rotLerp(partialTick, entity.prevWidgetYRot, entity.getYRot())
        ));
        poseStack.mulPose(Axis.XN.rotationDegrees(
                Mth.rotLerp(partialTick, entity.prevWidgetXRot, entity.getXRot())
        ));

        // No setupAnim call — no SailEntity cast
        VertexConsumer vertexConsumer = buffer.getBuffer(
                RenderType.entityCutoutNoCull(getTextureLocation(entity))
        );
        getModel().renderToBuffer(poseStack, vertexConsumer, packedLight,
                OverlayTexture.NO_OVERLAY, 1.0F, 1.0F, 1.0F, 1.0F);

        poseStack.popPose();
    }

    @Override
    @NotNull
    public ResourceLocation getTextureLocation(WhaleWidgetEntity entity) {
        return TEXTURE;
    }
}