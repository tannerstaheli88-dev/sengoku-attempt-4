package com.shioh.sengoku.client.renderer;

import com.shioh.sengoku.client.model.KojinModel;
import com.shioh.sengoku.entity.KojinEntity;
import com.shioh.sengoku.sengokuFabric;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.resources.ResourceLocation;

public class KojinRenderer extends MobRenderer<KojinEntity, KojinModel> {
    private static final ResourceLocation TEXTURE = sengokuFabric.asId("textures/entity/kojin.png");

    public KojinRenderer(EntityRendererProvider.Context context) {
        super(context, new KojinModel(context.bakeLayer(KojinModel.LAYER_LOCATION)), 0.5F);
        this.addLayer(new ItemInHandLayer<>(this, context.getItemInHandRenderer()));
    }

    @Override
    public ResourceLocation getTextureLocation(KojinEntity entity) {
        return TEXTURE;
    }
}