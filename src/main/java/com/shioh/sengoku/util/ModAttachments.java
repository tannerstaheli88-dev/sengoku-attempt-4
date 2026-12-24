package com.shioh.sengoku.util;

import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.core.GlobalPos;
import net.minecraft.resources.ResourceLocation;

public class ModAttachments {
public static final AttachmentType<java.util.List<ResourceLocation>> VISITED_BIOMES =
    AttachmentRegistry.<java.util.List<ResourceLocation>>builder()
        .persistent(ResourceLocation.CODEC.listOf())
        .copyOnDeath()
        .buildAndRegister(ResourceLocation.fromNamespaceAndPath("sengoku", "visited_biomes"));

public static final AttachmentType<GlobalPos> FALLBACK_SPAWN =
    AttachmentRegistry.<GlobalPos>builder()
        .persistent(GlobalPos.CODEC)
        .copyOnDeath()
        .buildAndRegister(ResourceLocation.fromNamespaceAndPath("sengoku", "fallback_spawn"));

public static final AttachmentType<com.shioh.sengoku.bounty.BountyLog> BOUNTY_LOG =
    AttachmentRegistry.<com.shioh.sengoku.bounty.BountyLog>builder()
        .persistent(com.shioh.sengoku.bounty.BountyLog.CODEC)
        .copyOnDeath()
        .buildAndRegister(ResourceLocation.fromNamespaceAndPath("sengoku", "bounty_log"));

/** Call at startup so saved data is recognised when players load. */
public static void init() {}

public static final AttachmentType<Integer> COMPLETED_BOUNTIES =
    AttachmentRegistry.<Integer>builder()
        .persistent(com.mojang.serialization.Codec.INT)
        .copyOnDeath()
        .buildAndRegister(ResourceLocation.fromNamespaceAndPath("sengoku", "completed_bounties"));

public static final AttachmentType<Integer> ACCEPTED_BOUNTIES =
    AttachmentRegistry.<Integer>builder()
        .persistent(com.mojang.serialization.Codec.INT)
        .copyOnDeath()
        .buildAndRegister(ResourceLocation.fromNamespaceAndPath("sengoku", "accepted_bounties"));
}