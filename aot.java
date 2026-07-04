/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  com.mojang.brigadier.tree.CommandNode
 *  com.mojang.brigadier.tree.LiteralCommandNode
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import java.util.List;

public class aot {
    private static final xw a = xw.a.a(new xf(xf.a.a, wz.c("chat.type.team.hover"))).a(new wx(wx.a.d, "/teammsg "));
    private static final SimpleCommandExceptionType b = new SimpleCommandExceptionType((Message)wz.c("commands.teammsg.failed.noteam"));

    public static void a(CommandDispatcher<et> $$02) {
        LiteralCommandNode $$1 = $$02.register((LiteralArgumentBuilder)eu.a("teammsg").then(eu.a("message", fk.a()).executes($$0 -> {
            et $$1 = (et)$$0.getSource();
            bsr $$22 = $$1.g();
            eyb $$3 = $$22.ck();
            if ($$3 == null) {
                throw b.create();
            }
            List<aqv> $$42 = $$1.l().ah().t().stream().filter($$2 -> $$2 == $$22 || $$2.ck() == $$3).toList();
            if (!$$42.isEmpty()) {
                fk.a((CommandContext<et>)$$0, "message", (xp $$4) -> aot.a($$1, $$22, $$3, $$42, $$4));
            }
            return $$42.size();
        })));
        $$02.register((LiteralArgumentBuilder)eu.a("tm").redirect((CommandNode)$$1));
    }

    private static void a(et $$0, bsr $$1, eyb $$2, List<aqv> $$3, xp $$4) {
        xn $$5 = $$2.d().c(a);
        wv.a $$6 = wv.a(wv.i, $$0).c($$5);
        wv.a $$7 = wv.a(wv.j, $$0).c($$5);
        xo $$8 = xo.a($$4);
        boolean $$9 = false;
        for (aqv $$10 : $$3) {
            wv.a $$11 = $$10 == $$1 ? $$7 : $$6;
            boolean $$12 = $$0.a($$10);
            $$10.a($$8, $$12, $$11);
            $$9 |= $$12 && $$4.j();
        }
        if ($$9) {
            $$0.a(aur.e);
        }
    }
}

