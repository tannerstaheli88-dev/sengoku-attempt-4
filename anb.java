/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.Collection;

public class anb {
    public static final int a = 100;

    public static void a(CommandDispatcher<et> $$02, ep $$1) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("give").requires($$0 -> $$0.c(2))).then(eu.a("targets", fg.d()).then(((RequiredArgumentBuilder)eu.a("item", hc.a($$1)).executes($$0 -> anb.a((et)$$0.getSource(), hc.a($$0, "item"), fg.f((CommandContext<et>)$$0, "targets"), 1))).then(eu.a("count", IntegerArgumentType.integer((int)1)).executes($$0 -> anb.a((et)$$0.getSource(), hc.a($$0, "item"), fg.f((CommandContext<et>)$$0, "targets"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"count")))))));
    }

    private static int a(et $$0, hd $$1, Collection<aqv> $$2, int $$3) throws CommandSyntaxException {
        cuq $$4 = $$1.a(1, false);
        int $$5 = $$4.j();
        int $$6 = $$5 * 100;
        if ($$3 > $$6) {
            $$0.b(wz.a("commands.give.failed.toomanyitems", $$6, $$4.F()));
            return 0;
        }
        for (aqv $$7 : $$2) {
            int $$8 = $$3;
            while ($$8 > 0) {
                int $$9 = Math.min($$5, $$8);
                $$8 -= $$9;
                cuq $$10 = $$1.a($$9, false);
                boolean $$11 = $$7.fY().f($$10);
                if (!$$11 || !$$10.e()) {
                    cjh $$12 = $$7.a($$10, false);
                    if ($$12 == null) continue;
                    $$12.w();
                    $$12.b($$7.cz());
                    continue;
                }
                cjh $$13 = $$7.a($$4, false);
                if ($$13 != null) {
                    $$13.B();
                }
                $$7.dO().a(null, $$7.dt(), $$7.dv(), $$7.dz(), avp.nC, avq.h, 0.2f, (($$7.dR().i() - $$7.dR().i()) * 0.7f + 1.0f) * 2.0f);
                $$7.cd.d();
            }
        }
        if ($$2.size() == 1) {
            $$0.a(() -> wz.a("commands.give.success.single", $$3, $$4.F(), ((aqv)$$2.iterator().next()).S_()), true);
        } else {
            $$0.a(() -> wz.a("commands.give.success.single", $$3, $$4.F(), $$2.size()), true);
        }
        return $$2.size();
    }
}

