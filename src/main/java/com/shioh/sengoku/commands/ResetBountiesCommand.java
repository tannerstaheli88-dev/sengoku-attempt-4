package com.shioh.sengoku.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.shioh.sengoku.bounty.IronMongerSpawner;
import com.shioh.sengoku.util.ModAttachments;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

/** /resetbounties [player] */
public class ResetBountiesCommand {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("resetbounties")
                .requires(source -> source.hasPermission(2))
                .executes(c -> reset(c.getSource(), c.getSource().getPlayerOrException()))
                .then(Commands.argument("player", EntityArgument.player())
                        .executes(c -> reset(c.getSource(), EntityArgument.getPlayer(c, "player")))));
    }

    private static int reset(CommandSourceStack source, ServerPlayer player) throws CommandSyntaxException {
        player.closeContainer(); // an open board would show stale data
        player.removeAttached(ModAttachments.BOUNTY_LOG);
        player.removeAttached(ModAttachments.ACCEPTED_BOUNTIES);
        player.removeAttached(ModAttachments.COMPLETED_BOUNTIES);
        IronMongerSpawner.clearCooldown(player.getUUID());

        source.sendSuccess(() -> Component.literal("Reset bounties for " + player.getGameProfile().getName()), true);
        return 1;
    }
}