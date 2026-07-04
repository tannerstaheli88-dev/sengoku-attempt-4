/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.Collection;
import java.util.Collections;

public class amz {
    public static final int a = 2;

    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("gamemode").requires($$0 -> $$0.c(2))).then(((RequiredArgumentBuilder)eu.a("gamemode", fh.a()).executes($$0 -> amz.a((CommandContext<et>)$$0, Collections.singleton(((et)$$0.getSource()).h()), fh.a((CommandContext<et>)$$0, "gamemode")))).then(eu.a("target", fg.d()).executes($$0 -> amz.a((CommandContext<et>)$$0, fg.f((CommandContext<et>)$$0, "target"), fh.a((CommandContext<et>)$$0, "gamemode"))))));
    }

    private static void a(et $$0, aqv $$1, dct $$2) {
        xn $$3 = wz.c("gameMode." + $$2.b());
        if ($$0.f() == $$1) {
            $$0.a(() -> wz.a("commands.gamemode.success.self", $$3), true);
        } else {
            if ($$0.e().ab().b(dcs.p)) {
                $$1.a(wz.a("gameMode.changed", $$3));
            }
            $$0.a(() -> wz.a("commands.gamemode.success.other", $$1.S_(), $$3), true);
        }
    }

    private static int a(CommandContext<et> $$0, Collection<aqv> $$1, dct $$2) {
        int $$3 = 0;
        for (aqv $$4 : $$1) {
            if (!$$4.a($$2)) continue;
            amz.a((et)$$0.getSource(), $$4, $$2);
            ++$$3;
        }
        return $$3;
    }
}

