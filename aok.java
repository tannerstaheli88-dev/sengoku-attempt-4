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

public class aok {
    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("setworldspawn").requires($$0 -> $$0.c(2))).executes($$0 -> aok.a((et)$$0.getSource(), jd.a(((et)$$0.getSource()).d()), 0.0f))).then(((RequiredArgumentBuilder)eu.a("pos", gp.a()).executes($$0 -> aok.a((et)$$0.getSource(), gp.c((CommandContext<et>)$$0, "pos"), 0.0f))).then(eu.a("angle", ez.a()).executes($$0 -> aok.a((et)$$0.getSource(), gp.c((CommandContext<et>)$$0, "pos"), ez.a((CommandContext<et>)$$0, "angle"))))));
    }

    private static int a(et $$0, jd $$1, float $$2) {
        aqu $$3 = $$0.e();
        if ($$3.af() != dcw.h) {
            $$0.b(wz.c("commands.setworldspawn.failure.not_overworld"));
            return 0;
        }
        $$3.a($$1, $$2);
        $$0.a(() -> wz.a("commands.setworldspawn.success", $$1.u(), $$1.v(), $$1.w(), Float.valueOf($$2)), true);
        return 1;
    }
}

