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

public class ana {
    public static void a(CommandDispatcher<et> $$02) {
        final LiteralArgumentBuilder $$1 = (LiteralArgumentBuilder)eu.a("gamerule").requires($$0 -> $$0.c(2));
        dcs.a(new dcs.c(){

            @Override
            public <T extends dcs.g<T>> void a(dcs.e<T> $$0, dcs.f<T> $$12) {
                $$1.then(((LiteralArgumentBuilder)eu.a($$0.a()).executes($$1 -> ana.a((et)$$1.getSource(), $$0))).then($$12.a("value").executes($$1 -> ana.a((CommandContext<et>)$$1, $$0))));
            }
        });
        $$02.register($$1);
    }

    static <T extends dcs.g<T>> int a(CommandContext<et> $$0, dcs.e<T> $$1) {
        et $$2 = (et)$$0.getSource();
        Object $$3 = $$2.l().aM().a($$1);
        ((dcs.g)$$3).b($$0, "value");
        $$2.a(() -> wz.a("commands.gamerule.set", new Object[]{$$1.a(), $$3.toString()}), true);
        return ((dcs.g)$$3).c();
    }

    static <T extends dcs.g<T>> int a(et $$0, dcs.e<T> $$1) {
        Object $$2 = $$0.l().aM().a($$1);
        $$0.a(() -> wz.a("commands.gamerule.query", new Object[]{$$1.a(), $$2.toString()}), false);
        return ((dcs.g)$$2).c();
    }
}

