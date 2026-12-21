package com.shioh.sengoku.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.shioh.sengoku.raid.MiniRaidManager;
import com.shioh.sengoku.util.RaidArmy;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.SharedSuggestionProvider;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;

/**
 * /miniraid [player] [army]
 * Starts a mini raid at the player's bed (or where they stand). Same safety rules as the
 * natural after-sleeping trigger: never near villages, never on Peaceful.
 */
public class MiniRaidCommand {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("miniraid")
            .requires(source -> source.hasPermission(2))
            .executes(ctx -> run(ctx, ctx.getSource().getPlayerOrException(), null))
            .then(Commands.argument("player", EntityArgument.player())
                .executes(ctx -> run(ctx, EntityArgument.getPlayer(ctx, "player"), null))
                .then(Commands.argument("army", StringArgumentType.word())
                    .suggests((c, b) -> SharedSuggestionProvider.suggest(RaidArmy.ALL, b))
                    .executes(ctx -> run(ctx, EntityArgument.getPlayer(ctx, "player"),
                        StringArgumentType.getString(ctx, "army"))))));
    }

    private static int run(CommandContext<CommandSourceStack> ctx, ServerPlayer target, String forcedArmy)
            throws CommandSyntaxException {
        CommandSourceStack source = ctx.getSource();
        ServerLevel level = target.serverLevel();

        // Home = the player's bed if it's in this dimension and within 96 blocks, else where they stand
        BlockPos home = target.blockPosition();
        BlockPos bed = target.getRespawnPosition();
        if (bed != null && target.getRespawnDimension() == level.dimension()
                && bed.distSqr(home) <= 96.0 * 96.0) {
            home = bed;
        }

        MiniRaidManager.Result result = MiniRaidManager.start(level, target, home, forcedArmy);
        if (!result.ok()) {
            source.sendFailure(Component.literal(result.error()));
            return 0;
        }

        source.sendSuccess(() -> Component.literal(
            "Mini raid incoming at " + target.getGameProfile().getName() + "'s home! (tier "
                + result.tier() + ", army: " + result.army() + ")"), true);
        return 1;
    }
}