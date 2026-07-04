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

public class aov {
    public static void a(CommandDispatcher<et> $$02, ep $$1) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("tellraw").requires($$0 -> $$0.c(2))).then(eu.a("targets", fg.d()).then(eu.a("message", fc.a($$1)).executes($$0 -> {
            int $$1 = 0;
            for (aqv $$2 : fg.f((CommandContext<et>)$$0, "targets")) {
                $$2.b(xc.a((et)$$0.getSource(), fc.a((CommandContext<et>)$$0, "message"), (bsr)$$2, 0), false);
                ++$$1;
            }
            return $$1;
        }))));
    }
}

