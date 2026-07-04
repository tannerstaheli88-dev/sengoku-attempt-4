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

public class aoc {
    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("say").requires($$0 -> $$0.c(2))).then(eu.a("message", fk.a()).executes($$0 -> {
            fk.a((CommandContext<et>)$$0, "message", $$1 -> {
                et $$2 = (et)$$0.getSource();
                aur $$3 = $$2.l().ah();
                $$3.a((xp)$$1, $$2, wv.a(wv.f, $$2));
            });
            return 1;
        })));
    }
}

