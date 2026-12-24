package com.shioh.sengoku.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.shioh.sengoku.bounty.BountyMob;
import com.shioh.sengoku.bounty.BountySpawner;
import com.shioh.sengoku.bounty.BountyTarget;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.levelgen.Heightmap;

/** Test command: /spawnbounty <ronin|bandit> [tier 0-3] */
public class SpawnBountyCommand {

    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        var root = Commands.literal("spawnbounty").requires(source -> source.hasPermission(2));
        for (int i = 0; i < BountyTarget.TYPES.length; i++) {
            int type = i;
            root.then(Commands.literal(BountyTarget.TYPES[i])
                    .executes(c -> spawn(c.getSource(), type, -1))
                    .then(Commands.argument("tier", IntegerArgumentType.integer(0, 3))
                            .executes(c -> spawn(c.getSource(), type, IntegerArgumentType.getInteger(c, "tier")))));
        }
        dispatcher.register(root);
    }

    private static int spawn(CommandSourceStack source, int type, int tier) throws CommandSyntaxException {
        ServerPlayer player = source.getPlayerOrException();
        ServerLevel level = player.serverLevel();
        BlockPos pos = player.blockPosition().relative(player.getDirection(), 6);
        pos = level.getHeightmapPos(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, pos);

        BountyTarget target = BountyTarget.roll(level.random, player.getUUID(),
                tier >= 0 ? tier : BountyTarget.tierFor(player), type);
        Mob mob = BountySpawner.create(level, target);
        if (mob == null) return 0;
        mob.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 0.0F, 0.0F);
        mob.finalizeSpawn(level, level.getCurrentDifficultyAt(pos), MobSpawnType.COMMAND, null);
        ((BountyMob) mob).sengoku$applyBounty(target);
        level.addFreshEntity(mob);
        return 1;
    }
}