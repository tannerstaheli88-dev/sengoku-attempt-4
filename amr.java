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

public class amr {
    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)eu.a("me").then(eu.a("action", fk.a()).executes($$0 -> {
            fk.a((CommandContext<et>)$$0, "action", $$1 -> {
                et $$2 = (et)$$0.getSource();
                aur $$3 = $$2.l().ah();
                $$3.a((xp)$$1, $$2, wv.a(wv.k, $$2));
            });
            return 1;
        })));
    }
}

