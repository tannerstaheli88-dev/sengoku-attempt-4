/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  javax.annotation.Nullable
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.Collection;
import javax.annotation.Nullable;

public class aop {
    public static void a(CommandDispatcher<et> $$02) {
        RequiredArgumentBuilder $$12 = (RequiredArgumentBuilder)((RequiredArgumentBuilder)eu.a("targets", fg.d()).executes($$0 -> aop.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), null, null))).then(eu.a("*").then(eu.a("sound", fu.a()).suggests(is.c).executes($$0 -> aop.a((et)$$0.getSource(), fg.f((CommandContext<et>)$$0, "targets"), null, fu.c((CommandContext<et>)$$0, "sound")))));
        for (avq $$2 : avq.values()) {
            $$12.then(((LiteralArgumentBuilder)eu.a($$2.a()).executes($$1 -> aop.a((et)$$1.getSource(), fg.f((CommandContext<et>)$$1, "targets"), $$2, null))).then(eu.a("sound", fu.a()).suggests(is.c).executes($$1 -> aop.a((et)$$1.getSource(), fg.f((CommandContext<et>)$$1, "targets"), $$2, fu.c((CommandContext<et>)$$1, "sound")))));
        }
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("stopsound").requires($$0 -> $$0.c(2))).then((ArgumentBuilder)$$12));
    }

    private static int a(et $$0, Collection<aqv> $$1, @Nullable avq $$2, @Nullable akr $$3) {
        afr $$4 = new afr($$3, $$2);
        for (aqv $$5 : $$1) {
            $$5.c.b($$4);
        }
        if ($$2 != null) {
            if ($$3 != null) {
                $$0.a(() -> wz.a("commands.stopsound.success.source.sound", wz.a($$3), $$2.a()), true);
            } else {
                $$0.a(() -> wz.a("commands.stopsound.success.source.any", new Object[]{$$2.a()}), true);
            }
        } else if ($$3 != null) {
            $$0.a(() -> wz.a("commands.stopsound.success.sourceless.sound", wz.a($$3)), true);
        } else {
            $$0.a(() -> wz.c("commands.stopsound.success.sourceless.any"), true);
        }
        return $$1.size();
    }
}

