package com.shioh.sengoku.bounty;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.shioh.sengoku.init.BountyItemReg;
import com.shioh.sengoku.item.SeveredHeadData;
import com.shioh.sengoku.registry.ModDataComponents;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;

import java.util.Optional;
import java.util.UUID;

/** Everything that makes one minor bounty target unique. */
public record BountyTarget(UUID contract, UUID holder, int texture, int name, int title, int tier, int type) {
    public static final int TEXTURES = 5;
    public static final int NAMES = 20;
    public static final int TITLES = 20;
    /** Index = type. Order also matches the minor posters in bounties.png. */
    public static final String[] TYPES = {"ronin", "bandit"};

    public static final Codec<BountyTarget> CODEC = RecordCodecBuilder.create(i -> i.group(
            UUIDUtil.CODEC.fieldOf("contract").forGetter(BountyTarget::contract),
            UUIDUtil.CODEC.fieldOf("holder").forGetter(BountyTarget::holder),
            Codec.INT.fieldOf("texture").forGetter(BountyTarget::texture),
            Codec.INT.fieldOf("name").forGetter(BountyTarget::name),
            Codec.INT.fieldOf("title").forGetter(BountyTarget::title),
            Codec.INT.fieldOf("tier").forGetter(BountyTarget::tier),
            Codec.INT.optionalFieldOf("type", 0).forGetter(BountyTarget::type)
    ).apply(i, BountyTarget::new));

    public static BountyTarget roll(RandomSource random, UUID holder, int tier) {
        return roll(random, holder, tier, random.nextInt(TYPES.length));
    }

    public static BountyTarget roll(RandomSource random, UUID holder, int tier, int type) {
        return new BountyTarget(UUID.randomUUID(), holder,
                1 + random.nextInt(TEXTURES), 1 + random.nextInt(NAMES), 1 + random.nextInt(TITLES), tier, type);
    }

    public String typeName() {
        return TYPES[type];
    }

    public Component displayName() {
        return Component.translatable("bounty.sengoku.full_name",
                Component.translatable("bounty.sengoku.name_" + name),
                Component.translatable("bounty.sengoku.title_" + title));
    }

    public ItemStack makeHead() {
        ItemStack head = new ItemStack(BountyItemReg.WRAPPED_SEVERED_HEAD);
        head.set(ModDataComponents.SEVERED_HEAD, new SeveredHeadData("",
                "head.sengoku." + typeName() + "_bounty.description",
                Optional.of(new SeveredHeadData.Minor(contract, holder, name, title))));
        return head;
    }

    /** 0 = nothing yet, 1 = iron, 2 = diamonds, 3 = diamond armor. */
    public static int tierFor(ServerPlayer player) {
        if (has(player, "story/shiny_gear")) return 3;
        if (has(player, "story/mine_diamond")) return 2;
        if (has(player, "story/smelt_iron")) return 1;
        return 0;
    }

    private static boolean has(ServerPlayer player, String path) {
        var advancement = player.server.getAdvancements().get(ResourceLocation.withDefaultNamespace(path));
        return advancement != null && player.getAdvancements().getOrStartProgress(advancement).isDone();
    }
}