package com.shioh.sengoku.client.renderer;

import com.shioh.sengoku.client.model.WarlordModel;
import com.shioh.sengoku.entity.WarlordEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;

/**
 * Renderer for the Warlord boss. Switches to an enraged texture when health
 * drops to the phase-2 threshold (<= 25 HP).
 */
public class WarlordRenderer extends MobRenderer<WarlordEntity, WarlordModel> {
    private static final ResourceLocation WARLORD_BASE = ResourceLocation.fromNamespaceAndPath("sengoku", "textures/entity/warlord.png");
    private static final ResourceLocation WARLORD_ENRAGED = ResourceLocation.fromNamespaceAndPath("sengoku", "textures/entity/warlord_enraged.png");

    public WarlordRenderer(EntityRendererProvider.Context context) {
        super(context, new WarlordModel(context.bakeLayer(WarlordModel.LAYER_LOCATION)), 0.5F);
        this.addLayer(new com.shioh.sengoku.client.renderer.WarlordItemLayer(this, context.getItemInHandRenderer()));
    }

    @Override
    public ResourceLocation getTextureLocation(WarlordEntity entity) {
        try {
            if (entity.isPhaseTwo()) {
                return WARLORD_ENRAGED;
            }
        } catch (Throwable ignored) {}
        return WARLORD_BASE;
    }
}