package com.shioh.sengoku.client;

import traben.entity_model_features.EMFAnimationApi;
import traben.entity_model_features.models.animation.EMFAnimationEntityContext;
import traben.entity_model_features.utils.EMFEntity;
import com.shioh.sengoku.entity.MacaqueEntity;
import com.shioh.sengoku.entity.RedCrownedCraneEntity;

public class SengokuEMFVariables {
    public static void register() {
        EMFAnimationApi.registerSingletonAnimationVariable("sengoku", "is_grooming", () -> {
            EMFEntity emf = EMFAnimationEntityContext.getEMFEntity();
            return emf instanceof MacaqueEntity macaque && macaque.isGrooming();
        });

        EMFAnimationApi.registerSingletonAnimationVariable("sengoku", "is_drinking", () -> {
            EMFEntity emf = EMFAnimationEntityContext.getEMFEntity();
            return emf instanceof RedCrownedCraneEntity crane && crane.isPlayingDrinkAnimation();
        });

        EMFAnimationApi.registerSingletonAnimationVariable("sengoku", "is_preening", () -> {
            EMFEntity emf = EMFAnimationEntityContext.getEMFEntity();
            return emf instanceof RedCrownedCraneEntity crane && crane.isPlayingFeatherAnimation();
        });
    }
}