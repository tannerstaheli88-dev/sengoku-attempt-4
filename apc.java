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

public class apc {
    private static final int a = -1;

    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("weather").requires($$0 -> $$0.c(2))).then(((LiteralArgumentBuilder)eu.a("clear").executes($$0 -> apc.a((et)$$0.getSource(), -1))).then(eu.a("duration", gi.a(1)).executes($$0 -> apc.a((et)$$0.getSource(), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"duration")))))).then(((LiteralArgumentBuilder)eu.a("rain").executes($$0 -> apc.b((et)$$0.getSource(), -1))).then(eu.a("duration", gi.a(1)).executes($$0 -> apc.b((et)$$0.getSource(), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"duration")))))).then(((LiteralArgumentBuilder)eu.a("thunder").executes($$0 -> apc.c((et)$$0.getSource(), -1))).then(eu.a("duration", gi.a(1)).executes($$0 -> apc.c((et)$$0.getSource(), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"duration"))))));
    }

    private static int a(et $$0, int $$1, bpw $$2) {
        if ($$1 == -1) {
            return $$2.a($$0.l().I().E_());
        }
        return $$1;
    }

    private static int a(et $$0, int $$1) {
        $$0.l().I().a(apc.a($$0, $$1, aqu.b), 0, false, false);
        $$0.a(() -> wz.c("commands.weather.set.clear"), true);
        return $$1;
    }

    private static int b(et $$0, int $$1) {
        $$0.l().I().a(0, apc.a($$0, $$1, aqu.c), true, false);
        $$0.a(() -> wz.c("commands.weather.set.rain"), true);
        return $$1;
    }

    private static int c(et $$0, int $$1) {
        $$0.l().I().a(0, apc.a($$0, $$1, aqu.d), true, true);
        $$0.a(() -> wz.c("commands.weather.set.thunder"), true);
        return $$1;
    }
}

