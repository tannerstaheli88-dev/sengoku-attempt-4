/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterables
 *  com.google.common.collect.Lists
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 */
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import java.util.Collection;

public class amb {
    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("banlist").requires($$0 -> $$0.c(3))).executes($$0 -> {
            aur $$1 = ((et)$$0.getSource()).l().ah();
            return amb.a((et)$$0.getSource(), Lists.newArrayList((Iterable)Iterables.concat($$1.f().d(), $$1.g().d())));
        })).then(eu.a("ips").executes($$0 -> amb.a((et)$$0.getSource(), ((et)$$0.getSource()).l().ah().g().d())))).then(eu.a("players").executes($$0 -> amb.a((et)$$0.getSource(), ((et)$$0.getSource()).l().ah().f().d()))));
    }

    private static int a(et $$0, Collection<? extends aum<?>> $$1) {
        if ($$1.isEmpty()) {
            $$0.a(() -> wz.c("commands.banlist.none"), false);
        } else {
            $$0.a(() -> wz.a("commands.banlist.list", $$1.size()), false);
            for (aum<?> $$2 : $$1) {
                $$0.a(() -> wz.a("commands.banlist.entry", $$2.e(), $$2.b(), $$2.d()), false);
            }
        }
        return $$1.size();
    }
}

