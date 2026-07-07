package com.shioh.sengoku.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.IllagerModel;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Vindicator;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntityRenderer.class)
public abstract class VindicatorAlwaysShowWeaponMixin<T extends LivingEntity, M extends EntityModel<T>> {

    @Shadow protected M model;

    @Inject(
        method = "render",
        at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/PoseStack;popPose()V", ordinal = 0)
    )
    private void sengoku$forceRenderWeapon(T entity, float entityYaw, float partialTicks, PoseStack poseStack,
                                            MultiBufferSource buffer, int packedLight, CallbackInfo ci) {
        if (!(entity instanceof Vindicator vindicator)) return;
        if (!(this.model instanceof IllagerModel)) return;
        if (!vindicator.isUsingItem()) return;

        ItemStack stack = vindicator.getMainHandItem();
        if (stack.isEmpty()) return;

        @SuppressWarnings("unchecked")
        IllagerModel<Vindicator> illagerModel = (IllagerModel<Vindicator>) this.model;

poseStack.pushPose();
illagerModel.translateToHand(HumanoidArm.RIGHT, poseStack);
poseStack.mulPose(Axis.XP.rotationDegrees(-90.0F));
poseStack.mulPose(Axis.YP.rotationDegrees(180.0F));
poseStack.translate(1.0F / 16.0F, 0.125F, -0.625F); // right arm -> +1/16; would be -1/16 for left arm

Minecraft.getInstance().gameRenderer.itemInHandRenderer.renderItem(
    vindicator, stack, ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, false,
    poseStack, buffer, packedLight
);
poseStack.popPose();
    }
}