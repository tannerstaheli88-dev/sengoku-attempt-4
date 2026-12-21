package com.shioh.sengoku.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.shioh.sengoku.block.WallSeveredHeadBlock;
import com.shioh.sengoku.block.SeveredHeadBlock;
import com.shioh.sengoku.block.entity.SeveredHeadBlockEntity;
import com.shioh.sengoku.screen.BountyBoardMenu;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.model.SkullModel;
import net.minecraft.client.model.SkullModelBase;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.state.BlockState;

/** Draws a placed Wrapped Severed Head the way vanilla draws skulls, with a texture picked by owner name. */
public class SeveredHeadRenderer implements BlockEntityRenderer<SeveredHeadBlockEntity> {
    public static final ModelLayerLocation LAYER =
            new ModelLayerLocation(ResourceLocation.fromNamespaceAndPath("sengoku", "severed_head"), "main");

    private static final Map<Integer, ResourceLocation> TEXTURES = new HashMap<>();

    private final SkullModelBase model;

    public SeveredHeadRenderer(BlockEntityRendererProvider.Context context) {
        this.model = new SkullModel(context.bakeLayer(LAYER));
    }

    private static ResourceLocation textureFor(String owner) {
        int index = BountyBoardMenu.textureIndexForOwner(owner);
        return TEXTURES.computeIfAbsent(index, i -> ResourceLocation.fromNamespaceAndPath("sengoku",
                "textures/item/severed_head/head" + (i == 0 ? "" : "_" + i) + ".png"));
    }

    @Override
    public void render(SeveredHeadBlockEntity be, float partialTick, PoseStack poseStack,
                       MultiBufferSource buffer, int packedLight, int packedOverlay) {
        BlockState state = be.getBlockState();
        boolean wall = state.getBlock() instanceof WallSeveredHeadBlock;
        Direction facing = wall ? state.getValue(WallSeveredHeadBlock.FACING) : null;
        float yRot = wall ? facing.getOpposite().toYRot() : state.getValue(SeveredHeadBlock.ROTATION) * 22.5F;

        poseStack.pushPose();
        if (facing == null) {
            poseStack.translate(0.5F, 0.0F, 0.5F);
        } else {
            poseStack.translate(0.5F - facing.getStepX() * 0.25F, 0.25F, 0.5F - facing.getStepZ() * 0.25F);
        }
        poseStack.scale(-1.0F, -1.0F, 1.0F);
        VertexConsumer consumer = buffer.getBuffer(RenderType.entityCutoutNoCullZOffset(textureFor(be.getData().owner())));
        this.model.setupAnim(0.0F, yRot, 0.0F);
        this.model.renderToBuffer(poseStack, consumer, packedLight, OverlayTexture.NO_OVERLAY, -1);
        poseStack.popPose();
    }
}