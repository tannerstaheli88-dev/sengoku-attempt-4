package com.shioh.sengoku.client.renderer;

import com.shioh.sengoku.client.model.SamuraiModel;
import com.shioh.sengoku.entity.BanditChiefEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.resources.ResourceLocation;

public class BanditChiefRenderer extends MobRenderer<BanditChiefEntity, SamuraiModel<BanditChiefEntity>> {

    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath("sengoku", "textures/entity/bandit_chief.png");

    public BanditChiefRenderer(EntityRendererProvider.Context context) {
        super(context, new SamuraiModel<>(context.bakeLayer(SamuraiModel.LAYER_LOCATION)), 0.5F);
        this.addLayer(new ItemInHandLayer<>(this, context.getItemInHandRenderer()));
    }

    @Override
    public ResourceLocation getTextureLocation(BanditChiefEntity entity) {
        return TEXTURE;
    }
}