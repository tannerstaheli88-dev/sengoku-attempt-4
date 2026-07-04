/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;

public class aox {
    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("time").requires($$0 -> $$0.c(2))).then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("set").then(eu.a("day").executes($$0 -> aox.a((et)$$0.getSource(), 1000)))).then(eu.a("noon").executes($$0 -> aox.a((et)$$0.getSource(), 6000)))).then(eu.a("night").executes($$0 -> aox.a((et)$$0.getSource(), 13000)))).then(eu.a("midnight").executes($$0 -> aox.a((et)$$0.getSource(), 18000)))).then(eu.a("time", gi.a()).executes($$0 -> aox.a((et)$$0.getSource(), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"time")))))).then(eu.a("add").then(eu.a("time", gi.a()).executes($$0 -> aox.b((et)$$0.getSource(), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"time")))))).then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("query").then(eu.a("daytime").executes($$0 -> aox.c((et)$$0.getSource(), aox.a(((et)$$0.getSource()).e()))))).then(eu.a("gametime").executes($$0 -> aox.c((et)$$0.getSource(), (int)(((et)$$0.getSource()).e().Z() % Integer.MAX_VALUE))))).then(eu.a("day").executes($$0 -> aox.c((et)$$0.getSource(), (int)(((et)$$0.getSource()).e().aa() / 24000L % Integer.MAX_VALUE))))));
    }

    private static int a(aqu $$0) {
        return (int)($$0.aa() % 24000L);
    }

    private static int c(et $$0, int $$1) {
        $$0.a(() -> wz.a("commands.time.query", $$1), false);
        return $$1;
    }

    public static int a(et $$0, int $$1) {
        for (aqu $$2 : $$0.l().K()) {
            $$2.b((long)$$1);
        }
        $$0.a(() -> wz.a("commands.time.set", $$1), true);
        return aox.a($$0.e());
    }

    public static int b(et $$0, int $$1) {
        for (aqu $$2 : $$0.l().K()) {
            $$2.b($$2.aa() + (long)$$1);
        }
        int $$3 = aox.a($$0.e());
        $$0.a(() -> wz.a("commands.time.set", $$3), true);
        return $$3;
    }
}

