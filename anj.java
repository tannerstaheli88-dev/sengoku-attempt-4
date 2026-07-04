/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 *  com.mojang.brigadier.suggestion.SuggestionProvider
 *  it.unimi.dsi.fastutil.objects.ObjectArrayList
 */
import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class anj {
    public static final SuggestionProvider<et> a = ($$0, $$1) -> {
        alb.b $$2 = ((et)$$0.getSource()).l().be();
        return ey.a($$2.a(lu.bc), $$1);
    };
    private static final DynamicCommandExceptionType b = new DynamicCommandExceptionType($$0 -> wz.b("commands.drop.no_held_items", $$0));
    private static final DynamicCommandExceptionType c = new DynamicCommandExceptionType($$0 -> wz.b("commands.drop.no_loot_table", $$0));

    public static void a(CommandDispatcher<et> $$02, ep $$1) {
        $$02.register(anj.a((LiteralArgumentBuilder)eu.a("loot").requires($$0 -> $$0.c(2)), (ArgumentBuilder<et, ?> $$12, b $$2) -> $$12.then(eu.a("fish").then(eu.a("loot_table", fv.a($$1)).suggests(a).then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)eu.a("pos", gp.a()).executes($$1 -> anj.a((CommandContext<et>)$$1, fv.a((CommandContext<et>)$$1, "loot_table"), gp.a((CommandContext<et>)$$1, "pos"), cuq.l, $$2))).then(eu.a("tool", hc.a($$1)).executes($$1 -> anj.a((CommandContext<et>)$$1, fv.a((CommandContext<et>)$$1, "loot_table"), gp.a((CommandContext<et>)$$1, "pos"), hc.a($$1, "tool").a(1, false), $$2)))).then(eu.a("mainhand").executes($$1 -> anj.a((CommandContext<et>)$$1, fv.a((CommandContext<et>)$$1, "loot_table"), gp.a((CommandContext<et>)$$1, "pos"), anj.a((et)$$1.getSource(), bsy.a), $$2)))).then(eu.a("offhand").executes($$1 -> anj.a((CommandContext<et>)$$1, fv.a((CommandContext<et>)$$1, "loot_table"), gp.a((CommandContext<et>)$$1, "pos"), anj.a((et)$$1.getSource(), bsy.b), $$2)))))).then(eu.a("loot").then(eu.a("loot_table", fv.a($$1)).suggests(a).executes($$1 -> anj.a((CommandContext<et>)$$1, fv.a((CommandContext<et>)$$1, "loot_table"), $$2)))).then(eu.a("kill").then(eu.a("target", fg.a()).executes($$1 -> anj.a((CommandContext<et>)$$1, fg.a((CommandContext<et>)$$1, "target"), $$2)))).then(eu.a("mine").then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)eu.a("pos", gp.a()).executes($$1 -> anj.a((CommandContext<et>)$$1, gp.a((CommandContext<et>)$$1, "pos"), cuq.l, $$2))).then(eu.a("tool", hc.a($$1)).executes($$1 -> anj.a((CommandContext<et>)$$1, gp.a((CommandContext<et>)$$1, "pos"), hc.a($$1, "tool").a(1, false), $$2)))).then(eu.a("mainhand").executes($$1 -> anj.a((CommandContext<et>)$$1, gp.a((CommandContext<et>)$$1, "pos"), anj.a((et)$$1.getSource(), bsy.a), $$2)))).then(eu.a("offhand").executes($$1 -> anj.a((CommandContext<et>)$$1, gp.a((CommandContext<et>)$$1, "pos"), anj.a((et)$$1.getSource(), bsy.b), $$2)))))));
    }

    private static <T extends ArgumentBuilder<et, T>> T a(T $$02, c $$12) {
        return (T)$$02.then(((LiteralArgumentBuilder)eu.a("replace").then(eu.a("entity").then(eu.a("entities", fg.b()).then($$12.construct((ArgumentBuilder<et, ?>)eu.a("slot", gb.a()), ($$0, $$1, $$2) -> anj.a(fg.b((CommandContext<et>)$$0, "entities"), gb.a((CommandContext<et>)$$0, "slot"), $$1.size(), $$1, $$2)).then($$12.construct((ArgumentBuilder<et, ?>)eu.a("count", IntegerArgumentType.integer((int)0)), ($$0, $$1, $$2) -> anj.a(fg.b((CommandContext<et>)$$0, "entities"), gb.a((CommandContext<et>)$$0, "slot"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"count"), $$1, $$2))))))).then(eu.a("block").then(eu.a("targetPos", gp.a()).then($$12.construct((ArgumentBuilder<et, ?>)eu.a("slot", gb.a()), ($$0, $$1, $$2) -> anj.a((et)$$0.getSource(), gp.a((CommandContext<et>)$$0, "targetPos"), gb.a((CommandContext<et>)$$0, "slot"), $$1.size(), $$1, $$2)).then($$12.construct((ArgumentBuilder<et, ?>)eu.a("count", IntegerArgumentType.integer((int)0)), ($$0, $$1, $$2) -> anj.a((et)$$0.getSource(), gp.a((CommandContext<et>)$$0, "targetPos"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"slot"), IntegerArgumentType.getInteger((CommandContext)$$0, (String)"count"), $$1, $$2))))))).then(eu.a("insert").then($$12.construct((ArgumentBuilder<et, ?>)eu.a("targetPos", gp.a()), ($$0, $$1, $$2) -> anj.a((et)$$0.getSource(), gp.a((CommandContext<et>)$$0, "targetPos"), (List<cuq>)$$1, $$2)))).then(eu.a("give").then($$12.construct((ArgumentBuilder<et, ?>)eu.a("players", fg.d()), ($$0, $$1, $$2) -> anj.a(fg.f((CommandContext<et>)$$0, "players"), (List<cuq>)$$1, $$2)))).then(eu.a("spawn").then($$12.construct((ArgumentBuilder<et, ?>)eu.a("targetPos", gw.a()), ($$0, $$1, $$2) -> anj.a((et)$$0.getSource(), gw.a((CommandContext<et>)$$0, "targetPos"), (List<cuq>)$$1, $$2))));
    }

    private static bqk a(et $$0, jd $$1) throws CommandSyntaxException {
        dqh $$2 = $$0.e().c_($$1);
        if (!($$2 instanceof bqk)) {
            throw and.a.create((Object)$$1.u(), (Object)$$1.v(), (Object)$$1.w());
        }
        return (bqk)((Object)$$2);
    }

    private static int a(et $$0, jd $$1, List<cuq> $$2, a $$3) throws CommandSyntaxException {
        bqk $$4 = anj.a($$0, $$1);
        ArrayList $$5 = Lists.newArrayListWithCapacity((int)$$2.size());
        for (cuq $$6 : $$2) {
            if (!anj.a($$4, $$6.s())) continue;
            $$4.e();
            $$5.add($$6);
        }
        $$3.accept($$5);
        return $$5.size();
    }

    private static boolean a(bqk $$0, cuq $$1) {
        boolean $$2 = false;
        for (int $$3 = 0; $$3 < $$0.b() && !$$1.e(); ++$$3) {
            cuq $$4 = $$0.a($$3);
            if (!$$0.b($$3, $$1)) continue;
            if ($$4.e()) {
                $$0.a($$3, $$1);
                $$2 = true;
                break;
            }
            if (!anj.a($$4, $$1)) continue;
            int $$5 = $$1.j() - $$4.H();
            int $$6 = Math.min($$1.H(), $$5);
            $$1.h($$6);
            $$4.g($$6);
            $$2 = true;
        }
        return $$2;
    }

    private static int a(et $$0, jd $$1, int $$2, int $$3, List<cuq> $$4, a $$5) throws CommandSyntaxException {
        bqk $$6 = anj.a($$0, $$1);
        int $$7 = $$6.b();
        if ($$2 < 0 || $$2 >= $$7) {
            throw and.c.create((Object)$$2);
        }
        ArrayList $$8 = Lists.newArrayListWithCapacity((int)$$4.size());
        for (int $$9 = 0; $$9 < $$3; ++$$9) {
            cuq $$11;
            int $$10 = $$2 + $$9;
            cuq cuq2 = $$11 = $$9 < $$4.size() ? $$4.get($$9) : cuq.l;
            if (!$$6.b($$10, $$11)) continue;
            $$6.a($$10, $$11);
            $$8.add($$11);
        }
        $$5.accept($$8);
        return $$8.size();
    }

    private static boolean a(cuq $$0, cuq $$1) {
        return $$0.H() <= $$0.j() && cuq.c($$0, $$1);
    }

    private static int a(Collection<aqv> $$0, List<cuq> $$1, a $$2) throws CommandSyntaxException {
        ArrayList $$3 = Lists.newArrayListWithCapacity((int)$$1.size());
        for (cuq $$4 : $$1) {
            for (aqv $$5 : $$0) {
                if (!$$5.fY().f($$4.s())) continue;
                $$3.add($$4);
            }
        }
        $$2.accept($$3);
        return $$3.size();
    }

    private static void a(bsr $$0, List<cuq> $$1, int $$2, int $$3, List<cuq> $$4) {
        for (int $$5 = 0; $$5 < $$3; ++$$5) {
            cuq $$6 = $$5 < $$1.size() ? $$1.get($$5) : cuq.l;
            bug $$7 = $$0.a_($$2 + $$5);
            if ($$7 == bug.a || !$$7.a($$6.s())) continue;
            $$4.add($$6);
        }
    }

    private static int a(Collection<? extends bsr> $$0, int $$1, int $$2, List<cuq> $$3, a $$4) throws CommandSyntaxException {
        ArrayList $$5 = Lists.newArrayListWithCapacity((int)$$3.size());
        for (bsr bsr2 : $$0) {
            if (bsr2 instanceof aqv) {
                aqv $$7 = (aqv)bsr2;
                anj.a(bsr2, $$3, $$1, $$2, $$5);
                $$7.cd.d();
                continue;
            }
            anj.a(bsr2, $$3, $$1, $$2, $$5);
        }
        $$4.accept($$5);
        return $$5.size();
    }

    private static int a(et $$0, exc $$1, List<cuq> $$22, a $$3) throws CommandSyntaxException {
        aqu $$4 = $$0.e();
        $$22.forEach($$2 -> {
            cjh $$3 = new cjh($$4, $$1.c, $$1.d, $$1.e, $$2.s());
            $$3.v();
            $$4.b($$3);
        });
        $$3.accept($$22);
        return $$22.size();
    }

    private static void a(et $$0, List<cuq> $$1) {
        if ($$1.size() == 1) {
            cuq $$2 = $$1.get(0);
            $$0.a(() -> wz.a("commands.drop.success.single", $$2.H(), $$2.F()), false);
        } else {
            $$0.a(() -> wz.a("commands.drop.success.multiple", $$1.size()), false);
        }
    }

    private static void a(et $$0, List<cuq> $$1, akq<erw> $$2) {
        if ($$1.size() == 1) {
            cuq $$3 = $$1.get(0);
            $$0.a(() -> wz.a("commands.drop.success.single_with_table", $$3.H(), $$3.F(), wz.a($$2.a())), false);
        } else {
            $$0.a(() -> wz.a("commands.drop.success.multiple_with_table", $$1.size(), wz.a($$2.a())), false);
        }
    }

    private static cuq a(et $$0, bsy $$1) throws CommandSyntaxException {
        bsr $$2 = $$0.g();
        if ($$2 instanceof btn) {
            return ((btn)$$2).a($$1);
        }
        throw b.create((Object)$$2.S_());
    }

    private static int a(CommandContext<et> $$0, jd $$1, cuq $$22, b $$3) throws CommandSyntaxException {
        et $$4 = (et)$$0.getSource();
        aqu $$5 = $$4.e();
        dtc $$6 = $$5.a_($$1);
        dqh $$7 = $$5.c_($$1);
        eru.a $$8 = new eru.a($$5).a(eun.f, exc.b($$1)).a(eun.g, $$6).b(eun.h, $$7).b(eun.a, $$4.f()).a(eun.i, $$22);
        List<cuq> $$9 = $$6.a($$8);
        return $$3.accept($$0, $$9, $$2 -> anj.a($$4, (List<cuq>)$$2, $$6.b().v()));
    }

    private static int a(CommandContext<et> $$0, bsr $$1, b $$22) throws CommandSyntaxException {
        if (!($$1 instanceof btn)) {
            throw c.create((Object)$$1.S_());
        }
        akq<erw> $$3 = ((btn)$$1).eA();
        et $$4 = (et)$$0.getSource();
        eru.a $$5 = new eru.a($$4.e());
        bsr $$6 = $$4.f();
        if ($$6 instanceof cmx) {
            cmx $$7 = (cmx)$$6;
            $$5.a(eun.b, $$7);
        }
        $$5.a(eun.c, $$1.dP().p());
        $$5.b(eun.e, $$6);
        $$5.b(eun.d, $$6);
        $$5.a(eun.a, $$1);
        $$5.a(eun.f, $$4.d());
        eru $$8 = $$5.a(eum.g);
        erw $$9 = $$4.l().be().b($$3);
        ObjectArrayList<cuq> $$10 = $$9.a($$8);
        return $$22.accept($$0, (List<cuq>)$$10, $$2 -> anj.a($$4, (List<cuq>)$$2, $$3));
    }

    private static int a(CommandContext<et> $$0, jm<erw> $$1, b $$2) throws CommandSyntaxException {
        et $$3 = (et)$$0.getSource();
        eru $$4 = new eru.a($$3.e()).b(eun.a, $$3.f()).a(eun.f, $$3.d()).a(eum.c);
        return anj.a($$0, $$1, $$4, $$2);
    }

    private static int a(CommandContext<et> $$0, jm<erw> $$1, jd $$2, cuq $$3, b $$4) throws CommandSyntaxException {
        et $$5 = (et)$$0.getSource();
        eru $$6 = new eru.a($$5.e()).a(eun.f, exc.b($$2)).a(eun.i, $$3).b(eun.a, $$5.f()).a(eum.f);
        return anj.a($$0, $$1, $$6, $$4);
    }

    private static int a(CommandContext<et> $$0, jm<erw> $$12, eru $$2, b $$3) throws CommandSyntaxException {
        et $$4 = (et)$$0.getSource();
        ObjectArrayList<cuq> $$5 = $$12.a().a($$2);
        return $$3.accept($$0, (List<cuq>)$$5, $$1 -> anj.a($$4, $$1));
    }

    @FunctionalInterface
    static interface c {
        public ArgumentBuilder<et, ?> construct(ArgumentBuilder<et, ?> var1, b var2);
    }

    @FunctionalInterface
    static interface b {
        public int accept(CommandContext<et> var1, List<cuq> var2, a var3) throws CommandSyntaxException;
    }

    @FunctionalInterface
    static interface a {
        public void accept(List<cuq> var1) throws CommandSyntaxException;
    }
}

