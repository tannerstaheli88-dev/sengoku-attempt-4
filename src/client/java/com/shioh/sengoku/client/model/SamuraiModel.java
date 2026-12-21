package com.shioh.sengoku.client.model;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.model.ArmedModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.Mob;

public class SamuraiModel<T extends Mob> extends EntityModel<T> implements ArmedModel {

    public static final ModelLayerLocation LAYER_LOCATION =
            new ModelLayerLocation(
                    ResourceLocation.fromNamespaceAndPath("sengoku", "samurai"),
                    "main"
            );

    private final ModelPart head;
    private final ModelPart body;
    private final ModelPart leftArm;
    private final ModelPart rightArm;
    private final ModelPart leftLeg;
    private final ModelPart rightLeg;

    public SamuraiModel(ModelPart root) {
        this.head = root.getChild("head");
        this.body = root.getChild("body");
        this.leftArm = root.getChild("left_arm");
        this.rightArm = root.getChild("right_arm");
        this.leftLeg = root.getChild("left_leg");
        this.rightLeg = root.getChild("right_leg");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();

        root.addOrReplaceChild("head",
                CubeListBuilder.create()
                        .texOffs(0, 0)
                        .addBox(-4.0F, -8.0F, -4.0F, 8, 8, 8),
                PartPose.offset(0.0F, -4.0F, 0.0F));

        root.addOrReplaceChild("body",
                CubeListBuilder.create()
                        .texOffs(16, 16)
                        .addBox(-4.0F, -4.0F, -2.0F, 8, 12, 4)
                        .texOffs(16, 32)
                        .addBox(-4.5F, -4.5F, -2.5F, 9, 13, 5),
                PartPose.offset(0.0F, -2.0F, 0.0F));

        root.addOrReplaceChild("left_arm",
                CubeListBuilder.create()
                        .texOffs(48, 16)
                        .addBox(-1.0F, -2.0F, -2.0F, 4, 12, 4),
                PartPose.offset(5.0F, -2.0F, 0.0F));

        root.addOrReplaceChild("right_arm",
                CubeListBuilder.create()
                        .texOffs(48, 16)
                        .mirror()
                        .addBox(-3.0F, -2.0F, -2.0F, 4, 12, 4),
                PartPose.offset(-5.0F, -2.0F, 0.0F));

        root.addOrReplaceChild("left_leg",
                CubeListBuilder.create()
                        .texOffs(0, 32)
                        .addBox(-2.0F, 0.0F, -2.0F, 4, 12, 4),
                PartPose.offset(2.0F, 8.0F, 0.0F));

        root.addOrReplaceChild("right_leg",
                CubeListBuilder.create()
                        .texOffs(0, 32)
                        .mirror()
                        .addBox(-2.0F, 0.0F, -2.0F, 4, 12, 4),
                PartPose.offset(-2.0F, 8.0F, 0.0F));

        return LayerDefinition.create(mesh, 64, 64);
    }

@Override
public void setupAnim(T entity, float limbSwing, float limbSwingAmount,
                      float ageInTicks, float netHeadYaw, float headPitch) {

    head.yRot = netHeadYaw * ((float)Math.PI / 180F);
    head.xRot = headPitch * ((float)Math.PI / 180F);

    if (entity instanceof com.shioh.sengoku.entity.SengokuBlockingPoseEntity blockable
            && blockable.sengoku$isBlockingPose()) {

        SengokuTwoHandBlockPose.apply(
                rightArm,
                leftArm,
                entity.getMainArm()
        );

        return;
    }

    if (entity instanceof com.shioh.sengoku.entity.SengokuWindupPoseEntity windup
            && windup.sengoku$isWindupPose()) {

        SengokuWindupPose.apply(
                rightArm,
                leftArm,
                entity.getMainArm()
        );

        return;
    }

    leftArm.xRot = Mth.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;
    rightArm.xRot = Mth.cos(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount;

    leftLeg.xRot = Mth.cos(limbSwing * 0.6662F + (float)Math.PI) * 1.4F * limbSwingAmount;
    rightLeg.xRot = Mth.cos(limbSwing * 0.6662F) * 1.4F * limbSwingAmount;

    if (entity.isAggressive()) {
        rightArm.xRot = -1.2F + rightArm.xRot * 0.5F;
        leftArm.xRot = -1.0F + leftArm.xRot * 0.5F;
    }

    // Gun/crossbow in hand: use the same arm rotations vanilla IllagerModel sets, so the
    // CEM (var.crossbow, copied from pillager.jem) can detect it and animate on top.
    if (entity.getMainHandItem().is(net.minecraft.world.item.Items.CROSSBOW)) {
        boolean rightHanded = entity.getMainArm() == HumanoidArm.RIGHT;
        ModelPart main = rightHanded ? rightArm : leftArm;
        ModelPart off = rightHanded ? leftArm : rightArm;
        float side = rightHanded ? 1.0F : -1.0F;
        boolean loaded = !entity.getMainHandItem().getOrDefault(
                net.minecraft.core.component.DataComponents.CHARGED_PROJECTILES,
                net.minecraft.world.item.component.ChargedProjectiles.EMPTY).isEmpty();
        if (loaded) {
            // vanilla animateCrossbowHold
            main.yRot = -0.3F * side + head.yRot;
            off.yRot = 0.6F * side + head.yRot;
            main.xRot = -(float) Math.PI / 2.0F + head.xRot + 0.1F;
            off.xRot = -1.5F + head.xRot;
        } else {
            // "port arms" loading pose: gun held up across the chest, off hand reaching over it
            main.yRot = -0.5F * side;
            main.xRot = -1.1F;
            off.yRot = 0.8F * side;
            off.xRot = -1.3F;
        }
    }
}

    @Override
    public void renderToBuffer(PoseStack poseStack, VertexConsumer vertexConsumer,
                               int packedLight, int packedOverlay, int color) {

        head.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        body.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        leftArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        rightArm.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        leftLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
        rightLeg.render(poseStack, vertexConsumer, packedLight, packedOverlay, color);
    }

    @Override
    public void translateToHand(HumanoidArm arm, PoseStack poseStack) {
        getArm(arm).translateAndRotate(poseStack);
    }

    protected ModelPart getArm(HumanoidArm arm) {
        return arm == HumanoidArm.LEFT ? leftArm : rightArm;
    }
}