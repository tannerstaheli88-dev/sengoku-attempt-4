/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.tree.CommandNode
 *  com.mojang.brigadier.tree.LiteralCommandNode
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import java.util.Collection;

public class ank {
    public static void a(CommandDispatcher<et> $$02) {
        LiteralCommandNode $$1 = $$02.register((LiteralArgumentBuilder)eu.a("msg").then(eu.a("targets", fg.d()).then(eu.a("message", fk.a()).executes($$0 -> {
            Collection<aqv> $$1 = fg.f((CommandContext<et>)$$0, "targets");
            if (!$$1.isEmpty()) {
                fk.a((CommandContext<et>)$$0, "message", (xp $$2) -> ank.a((et)$$0.getSource(), $$1, $$2));
            }
            return $$1.size();
        }))));
        $$02.register((LiteralArgumentBuilder)eu.a("tell").redirect((CommandNode)$$1));
        $$02.register((LiteralArgumentBuilder)eu.a("w").redirect((CommandNode)$$1));
    }

    private static void a(et $$0, Collection<aqv> $$1, xp $$2) {
        wv.a $$3 = wv.a(wv.g, $$0);
        xo $$4 = xo.a($$2);
        boolean $$5 = false;
        for (aqv $$6 : $$1) {
            wv.a $$7 = wv.a(wv.h, $$0).c($$6.S_());
            $$0.a($$4, false, $$7);
            boolean $$8 = $$0.a($$6);
            $$6.a($$4, $$8, $$3);
            $$5 |= $$8 && $$2.j();
        }
        if ($$5) {
            $$0.a(aur.e);
        }
    }
}

