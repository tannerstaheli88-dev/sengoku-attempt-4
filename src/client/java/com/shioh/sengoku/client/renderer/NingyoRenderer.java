package com.shioh.sengoku.client.renderer;

import com.shioh.sengoku.client.model.NingyoModel;
import com.shioh.sengoku.entity.NingyoEntity;
import com.shioh.sengoku.sengokuFabric;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.resources.ResourceLocation;

public class NingyoRenderer extends MobRenderer<NingyoEntity, NingyoModel> {
    private static final ResourceLocation TEXTURE = sengokuFabric.asId("textures/entity/ningyo.png");

    public NingyoRenderer(EntityRendererProvider.Context context) {
        super(context, new NingyoModel(context.bakeLayer(NingyoModel.LAYER_LOCATION)), 0.5F);
        this.addLayer(new ItemInHandLayer<>(this, context.getItemInHandRenderer()));
    }

    @Override
    public ResourceLocation getTextureLocation(NingyoEntity entity) {
        return TEXTURE;
    }
}