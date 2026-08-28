package com.shioh.sengoku.util;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.core.GlobalPos;
import net.minecraft.resources.ResourceLocation;

public class ModAttachments {
public static final AttachmentType<GlobalPos> FALLBACK_SPAWN =
    AttachmentRegistry.<GlobalPos>builder()
        .persistent(GlobalPos.CODEC)
        .copyOnDeath()
        .buildAndRegister(ResourceLocation.fromNamespaceAndPath("sengoku", "fallback_spawn"));
}