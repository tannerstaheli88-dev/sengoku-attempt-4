/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Joiner
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  it.unimi.dsi.fastutil.longs.LongSet
 */
import com.google.common.base.Joiner;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import it.unimi.dsi.fastutil.longs.LongSet;

public class amx {
    private static final int a = 256;
    private static final Dynamic2CommandExceptionType b = new Dynamic2CommandExceptionType(($$0, $$1) -> wz.b("commands.forceload.toobig", $$0, $$1));
    private static final Dynamic2CommandExceptionType c = new Dynamic2CommandExceptionType(($$0, $$1) -> wz.b("commands.forceload.query.failure", $$0, $$1));
    private static final SimpleCommandExceptionType d = new SimpleCommandExceptionType((Message)wz.c("commands.forceload.added.failure"));
    private static final SimpleCommandExceptionType e = new SimpleCommandExceptionType((Message)wz.c("commands.forceload.removed.failure"));

    public static void a(CommandDispatcher<et> $$02) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("forceload").requires($$0 -> $$0.c(2))).then(eu.a("add").then(((RequiredArgumentBuilder)eu.a("from", gq.a()).executes($$0 -> amx.a((et)$$0.getSource(), gq.a((CommandContext<et>)$$0, "from"), gq.a((CommandContext<et>)$$0, "from"), true))).then(eu.a("to", gq.a()).executes($$0 -> amx.a((et)$$0.getSource(), gq.a((CommandContext<et>)$$0, "from"), gq.a((CommandContext<et>)$$0, "to"), true)))))).then(((LiteralArgumentBuilder)eu.a("remove").then(((RequiredArgumentBuilder)eu.a("from", gq.a()).executes($$0 -> amx.a((et)$$0.getSource(), gq.a((CommandContext<et>)$$0, "from"), gq.a((CommandContext<et>)$$0, "from"), false))).then(eu.a("to", gq.a()).executes($$0 -> amx.a((et)$$0.getSource(), gq.a((CommandContext<et>)$$0, "from"), gq.a((CommandContext<et>)$$0, "to"), false))))).then(eu.a("all").executes($$0 -> amx.b((et)$$0.getSource()))))).then(((LiteralArgumentBuilder)eu.a("query").executes($$0 -> amx.a((et)$$0.getSource()))).then(eu.a("pos", gq.a()).executes($$0 -> amx.a((et)$$0.getSource(), gq.a((CommandContext<et>)$$0, "pos"))))));
    }

    private static int a(et $$0, aqi $$1) throws CommandSyntaxException {
        dcd $$2 = $$1.a();
        aqu $$3 = $$0.e();
        akq<dcw> $$4 = $$3.af();
        boolean $$5 = $$3.w().contains($$2.a());
        if ($$5) {
            $$0.a(() -> wz.a("commands.forceload.query.success", wz.a($$2), wz.a($$4.a())), false);
            return 1;
        }
        throw c.create((Object)$$2, (Object)$$4.a());
    }

    private static int a(et $$0) {
        aqu $$1 = $$0.e();
        akq<dcw> $$2 = $$1.af();
        LongSet $$3 = $$1.w();
        int $$4 = $$3.size();
        if ($$4 > 0) {
            String $$5 = Joiner.on((String)", ").join($$3.stream().sorted().map(dcd::new).map(dcd::toString).iterator());
            if ($$4 == 1) {
                $$0.a(() -> wz.a("commands.forceload.list.single", wz.a($$2.a()), $$5), false);
            } else {
                $$0.a(() -> wz.a("commands.forceload.list.multiple", $$4, wz.a($$2.a()), $$5), false);
            }
        } else {
            $$0.b(wz.a("commands.forceload.added.none", wz.a($$2.a())));
        }
        return $$4;
    }

    private static int b(et $$0) {
        aqu $$12 = $$0.e();
        akq<dcw> $$2 = $$12.af();
        LongSet $$3 = $$12.w();
        $$3.forEach($$1 -> $$12.a(dcd.a($$1), dcd.b($$1), false));
        $$0.a(() -> wz.a("commands.forceload.removed.all", wz.a($$2.a())), true);
        return 0;
    }

    private static int a(et $$0, aqi $$1, aqi $$2, boolean $$3) throws CommandSyntaxException {
        int $$11;
        int $$4 = Math.min($$1.c(), $$2.c());
        int $$5 = Math.min($$1.d(), $$2.d());
        int $$6 = Math.max($$1.c(), $$2.c());
        int $$7 = Math.max($$1.d(), $$2.d());
        if ($$4 < -30000000 || $$5 < -30000000 || $$6 >= 30000000 || $$7 >= 30000000) {
            throw gp.b.create();
        }
        int $$8 = kf.a($$4);
        int $$9 = kf.a($$5);
        int $$10 = kf.a($$6);
        long $$12 = ((long)($$10 - $$8) + 1L) * ((long)(($$11 = kf.a($$7)) - $$9) + 1L);
        if ($$12 > 256L) {
            throw b.create((Object)256, (Object)$$12);
        }
        aqu $$13 = $$0.e();
        akq<dcw> $$14 = $$13.af();
        dcd $$15 = null;
        int $$16 = 0;
        for (int $$17 = $$8; $$17 <= $$10; ++$$17) {
            for (int $$18 = $$9; $$18 <= $$11; ++$$18) {
                boolean $$19 = $$13.a($$17, $$18, $$3);
                if (!$$19) continue;
                ++$$16;
                if ($$15 != null) continue;
                $$15 = new dcd($$17, $$18);
            }
        }
        dcd $$20 = $$15;
        int $$21 = $$16;
        if ($$21 == 0) {
            throw ($$3 ? d : e).create();
        }
        if ($$21 == 1) {
            $$0.a(() -> wz.a("commands.forceload." + ($$3 ? "added" : "removed") + ".single", wz.a($$20), wz.a($$14.a())), true);
        } else {
            dcd $$22 = new dcd($$8, $$9);
            dcd $$23 = new dcd($$10, $$11);
            $$0.a(() -> wz.a("commands.forceload." + ($$3 ? "added" : "removed") + ".multiple", $$21, wz.a($$14.a()), wz.a($$22), wz.a($$23)), true);
        }
        return $$21;
    }
}

