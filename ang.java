/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 */
import com.google.common.collect.ImmutableList;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import java.util.Collection;

public class ang {
    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("kill").requires($$0 -> $$0.c(2))).executes($$0 -> ang.a((et)$$0.getSource(), (Collection<? extends bsr>)ImmutableList.of((Object)((et)$$0.getSource()).g())))).then(eu.a("targets", fg.b()).executes($$0 -> ang.a((et)$$0.getSource(), fg.b((CommandContext<et>)$$0, "targets")))));
    }

    private static int a(et $$0, Collection<? extends bsr> $$1) {
        for (bsr bsr2 : $$1) {
            bsr2.ap();
        }
        if ($$1.size() == 1) {
            $$0.a(() -> wz.a("commands.kill.success.single", ((bsr)$$1.iterator().next()).S_()), true);
        } else {
            $$0.a(() -> wz.a("commands.kill.success.multiple", $$1.size()), true);
        }
        return $$1.size();
    }
}

