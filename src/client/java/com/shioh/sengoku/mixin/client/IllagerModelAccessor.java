package com.shioh.sengoku.mixin.client;

import net.minecraft.client.model.IllagerModel;
import net.minecraft.client.model.geom.ModelPart;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(IllagerModel.class)
public interface IllagerModelAccessor {
    @Accessor("rightArm")
    ModelPart getRightArm();

    @Accessor("leftArm")
    ModelPart getLeftArm();
}