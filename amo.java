/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import net.minecraft.server.MinecraftServer;

public class amo {
    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("defaultgamemode").requires($$0 -> $$0.c(2))).then(eu.a("gamemode", fh.a()).executes($$0 -> amo.a((et)$$0.getSource(), fh.a((CommandContext<et>)$$0, "gamemode")))));
    }

    private static int a(et $$0, dct $$1) {
        int $$2 = 0;
        MinecraftServer $$3 = $$0.l();
        $$3.a($$1);
        dct $$4 = $$3.bf();
        if ($$4 != null) {
            for (aqv $$5 : $$3.ah().t()) {
                if (!$$5.a($$4)) continue;
                ++$$2;
            }
        }
        $$0.a(() -> wz.a("commands.defaultgamemode.success", $$1.d()), true);
        return $$2;
    }
}

