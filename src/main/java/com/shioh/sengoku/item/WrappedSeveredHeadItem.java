package com.shioh.sengoku.item;

import com.shioh.sengoku.registry.ModDataComponents;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Equipable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.StandingAndWallBlockItem;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;

public class WrappedSeveredHeadItem extends StandingAndWallBlockItem {

    public WrappedSeveredHeadItem(Block floorBlock, Block wallBlock, Properties properties) {
        super(floorBlock, wallBlock, properties, Direction.DOWN);
    }

    /** "Wrapped Head of <owner>" when the stack has head data, otherwise the plain name. */
    @Override
    public Component getName(ItemStack stack) {
        SeveredHeadData data = stack.get(ModDataComponents.SEVERED_HEAD);
        if (data != null && data.minor().isPresent()) {
            var minor = data.minor().get();
            return Component.translatable(this.getDescriptionId() + ".named",
                    Component.translatable("bounty.sengoku.full_name",
                            Component.translatable("bounty.sengoku.name_" + minor.name()),
                            Component.translatable("bounty.sengoku.title_" + minor.title())));
        }
        if (data == null || data.owner().isEmpty()) {
            return super.getName(stack);
        }
        // Boss heads show the same name as their bounty poster
        int boss = com.shioh.sengoku.screen.BountyBoardMenu.textureIndexForOwner(data.owner());
        Object shown = boss > 0 ? Component.translatable("bounty.sengoku.bounty_" + boss) : data.owner();
        return Component.translatable(this.getDescriptionId() + ".named", shown);
    }

    /** The character description, word-wrapped, in gray italics. */
    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        SeveredHeadData data = stack.get(ModDataComponents.SEVERED_HEAD);
        if (data != null) {
            for (String line : wrap(Component.translatable(data.description()).getString(), 34)) {
                tooltip.add(Component.literal(line).withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC));
            }
        }
        super.appendHoverText(stack, context, tooltip, flag);
    }

    /** Right-click in the air to wear it, like a vanilla head. */
    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        return ((Equipable) this.getBlock()).swapWithEquipmentSlot(this, level, player, hand);
    }

    private static List<String> wrap(String text, int max) {
        List<String> lines = new ArrayList<>();
        StringBuilder cur = new StringBuilder();
        for (String word : text.split(" ")) {
            if (cur.length() > 0 && cur.length() + 1 + word.length() > max) {
                lines.add(cur.toString());
                cur.setLength(0);
            }
            if (cur.length() > 0) cur.append(' ');
            cur.append(word);
        }
        if (cur.length() > 0) lines.add(cur.toString());
        return lines;
    }
}