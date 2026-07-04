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

public class amm {
    public static void a(CommandDispatcher<et> $$02) {
        LiteralArgumentBuilder $$12 = (LiteralArgumentBuilder)eu.a("debugmobspawning").requires($$0 -> $$0.c(2));
        for (btq $$2 : btq.values()) {
            $$12.then(eu.a($$2.a()).then(eu.a("at", gp.a()).executes($$1 -> amm.a((et)$$1.getSource(), $$2, gp.a((CommandContext<et>)$$1, "at")))));
        }
        $$02.register($$12);
    }

    private static int a(et $$0, btq $$1, jd $$2) {
        ddh.a($$1, $$0.e(), $$2);
        return 1;
    }
}

