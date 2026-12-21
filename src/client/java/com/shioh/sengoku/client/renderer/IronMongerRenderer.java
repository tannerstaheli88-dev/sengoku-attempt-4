package com.shioh.sengoku.client.renderer;

import com.shioh.sengoku.client.model.SamuraiModel;
import com.shioh.sengoku.entity.IronMongerEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.client.renderer.entity.layers.ItemInHandLayer;
import net.minecraft.resources.ResourceLocation;

public class IronMongerRenderer extends MobRenderer<IronMongerEntity, SamuraiModel<IronMongerEntity>> {

    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath("sengoku", "textures/entity/iron_monger.png");

    public IronMongerRenderer(EntityRendererProvider.Context context) {
        super(context, new SamuraiModel<>(context.bakeLayer(SamuraiModel.LAYER_LOCATION)), 0.5F);
        this.addLayer(new ItemInHandLayer<>(this, context.getItemInHandRenderer()));
    }

    @Override
    public ResourceLocation getTextureLocation(IronMongerEntity entity) {
        return TEXTURE;
    }
}