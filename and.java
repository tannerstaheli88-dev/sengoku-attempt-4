/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType
 *  com.mojang.brigadier.exceptions.Dynamic3CommandExceptionType
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 *  com.mojang.brigadier.suggestion.SuggestionProvider
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.Dynamic3CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class and {
    static final Dynamic3CommandExceptionType a = new Dynamic3CommandExceptionType(($$0, $$1, $$2) -> wz.b("commands.item.target.not_a_container", $$0, $$1, $$2));
    static final Dynamic3CommandExceptionType b = new Dynamic3CommandExceptionType(($$0, $$1, $$2) -> wz.b("commands.item.source.not_a_container", $$0, $$1, $$2));
    static final DynamicCommandExceptionType c = new DynamicCommandExceptionType($$0 -> wz.b("commands.item.target.no_such_slot", $$0));
    private static final DynamicCommandExceptionType d = new DynamicCommandExceptionType($$0 -> wz.b("commands.item.source.no_such_slot", $$0));
    private static final DynamicCommandExceptionType e = new DynamicCommandExceptionType($$0 -> wz.b("commands.item.target.no_changes", $$0));
    private static final Dynamic2CommandExceptionType f = new Dynamic2CommandExceptionType(($$0, $$1) -> wz.b("commands.item.target.no_changed.known_item", $$0, $$1));
    private static final SuggestionProvider<et> g = ($$0, $$1) -> {
        alb.b $$2 = ((et)$$0.getSource()).l().be();
        return ey.a($$2.a(lu.bd), $$1);
    };

    public static void a(CommandDispatcher<et> $$02, ep $$1) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("item").requires($$0 -> $$0.c(2))).then(((LiteralArgumentBuilder)eu.a("replace").then(eu.a("block").then(eu.a("pos", gp.a()).then(((RequiredArgumentBuilder)eu.a("slot", gb.a()).then(eu.a("with").then(((RequiredArgumentBuilder)eu.a("item", hc.a($$1)).executes($$0 -> and.a((et)$$0.getSource(), gp.a((CommandContext<et>)$$0, "pos"), gb.a((CommandContext<et>)$$0, "slot"), hc.a($$0, "item").a(1, false)))).then(eu.a("count", IntegerArgumentType.integer((int)1, (int)99)).executes($$0 -> and.a((et)$$0.getSource(), gp.a((CommandContext<et>)$$0, "pos"), gb.a((CommandContext<et>)$$0, "slot"), hc.a($$0, "item").a(IntegerArgumentType.getInteger((CommandContext)$$0, (String)"count"), true))))))).then(((LiteralArgumentBuilder)eu.a("from").then(eu.a("block").then(eu.a("source", gp.a()).then(((RequiredArgumentBuilder)eu.a("sourceSlot", gb.a()).executes($$0 -> and.a((et)$$0.getSource(), gp.a((CommandContext<et>)$$0, "source"), gb.a((CommandContext<et>)$$0, "sourceSlot"), gp.a((CommandContext<et>)$$0, "pos"), gb.a((CommandContext<et>)$$0, "slot")))).then(eu.a("modifier", fv.b($$1)).suggests(g).executes($$0 -> and.a((et)$$0.getSource(), gp.a((CommandContext<et>)$$0, "source"), gb.a((CommandContext<et>)$$0, "sourceSlot"), gp.a((CommandContext<et>)$$0, "pos"), gb.a((CommandContext<et>)$$0, "slot"), fv.b((CommandContext<et>)$$0, "modifier")))))))).then(eu.a("entity").then(eu.a("source", fg.a()).then(((RequiredArgumentBuilder)eu.a("sourceSlot", gb.a()).executes($$0 -> and.a((et)$$0.getSource(), fg.a((CommandContext<et>)$$0, "source"), gb.a((CommandContext<et>)$$0, "sourceSlot"), gp.a((CommandContext<et>)$$0, "pos"), gb.a((CommandContext<et>)$$0, "slot")))).then(eu.a("modifier", fv.b($$1)).suggests(g).executes($$0 -> and.a((et)$$0.getSource(), fg.a((CommandContext<et>)$$0, "source"), gb.a((CommandContext<et>)$$0, "sourceSlot"), gp.a((CommandContext<et>)$$0, "pos"), gb.a((CommandContext<et>)$$0, "slot"), fv.b((CommandContext<et>)$$0, "modifier")))))))))))).then(eu.a("entity").then(eu.a("targets", fg.b()).then(((RequiredArgumentBuilder)eu.a("slot", gb.a()).then(eu.a("with").then(((RequiredArgumentBuilder)eu.a("item", hc.a($$1)).executes($$0 -> and.a((et)$$0.getSource(), fg.b((CommandContext<et>)$$0, "targets"), gb.a((CommandContext<et>)$$0, "slot"), hc.a($$0, "item").a(1, false)))).then(eu.a("count", IntegerArgumentType.integer((int)1, (int)99)).executes($$0 -> and.a((et)$$0.getSource(), fg.b((CommandContext<et>)$$0, "targets"), gb.a((CommandContext<et>)$$0, "slot"), hc.a($$0, "item").a(IntegerArgumentType.getInteger((CommandContext)$$0, (String)"count"), true))))))).then(((LiteralArgumentBuilder)eu.a("from").then(eu.a("block").then(eu.a("source", gp.a()).then(((RequiredArgumentBuilder)eu.a("sourceSlot", gb.a()).executes($$0 -> and.a((et)$$0.getSource(), gp.a((CommandContext<et>)$$0, "source"), gb.a((CommandContext<et>)$$0, "sourceSlot"), fg.b((CommandContext<et>)$$0, "targets"), gb.a((CommandContext<et>)$$0, "slot")))).then(eu.a("modifier", fv.b($$1)).suggests(g).executes($$0 -> and.a((et)$$0.getSource(), gp.a((CommandContext<et>)$$0, "source"), gb.a((CommandContext<et>)$$0, "sourceSlot"), fg.b((CommandContext<et>)$$0, "targets"), gb.a((CommandContext<et>)$$0, "slot"), fv.b((CommandContext<et>)$$0, "modifier")))))))).then(eu.a("entity").then(eu.a("source", fg.a()).then(((RequiredArgumentBuilder)eu.a("sourceSlot", gb.a()).executes($$0 -> and.a((et)$$0.getSource(), fg.a((CommandContext<et>)$$0, "source"), gb.a((CommandContext<et>)$$0, "sourceSlot"), fg.b((CommandContext<et>)$$0, "targets"), gb.a((CommandContext<et>)$$0, "slot")))).then(eu.a("modifier", fv.b($$1)).suggests(g).executes($$0 -> and.a((et)$$0.getSource(), fg.a((CommandContext<et>)$$0, "source"), gb.a((CommandContext<et>)$$0, "sourceSlot"), fg.b((CommandContext<et>)$$0, "targets"), gb.a((CommandContext<et>)$$0, "slot"), fv.b((CommandContext<et>)$$0, "modifier"))))))))))))).then(((LiteralArgumentBuilder)eu.a("modify").then(eu.a("block").then(eu.a("pos", gp.a()).then(eu.a("slot", gb.a()).then(eu.a("modifier", fv.b($$1)).suggests(g).executes($$0 -> and.a((et)$$0.getSource(), gp.a((CommandContext<et>)$$0, "pos"), gb.a((CommandContext<et>)$$0, "slot"), fv.b((CommandContext<et>)$$0, "modifier")))))))).then(eu.a("entity").then(eu.a("targets", fg.b()).then(eu.a("slot", gb.a()).then(eu.a("modifier", fv.b($$1)).suggests(g).executes($$0 -> and.a((et)$$0.getSource(), fg.b((CommandContext<et>)$$0, "targets"), gb.a((CommandContext<et>)$$0, "slot"), fv.b((CommandContext<et>)$$0, "modifier")))))))));
    }

    private static int a(et $$0, jd $$1, int $$2, jm<etf> $$3) throws CommandSyntaxException {
        bqk $$4 = and.a($$0, $$1, a);
        if ($$2 < 0 || $$2 >= $$4.b()) {
            throw c.create((Object)$$2);
        }
        cuq $$5 = and.a($$0, $$3, $$4.a($$2));
        $$4.a($$2, $$5);
        $$0.a(() -> wz.a("commands.item.block.set.success", $$1.u(), $$1.v(), $$1.w(), $$5.F()), true);
        return 1;
    }

    private static int a(et $$0, Collection<? extends bsr> $$1, int $$2, jm<etf> $$3) throws CommandSyntaxException {
        HashMap $$4 = Maps.newHashMapWithExpectedSize((int)$$1.size());
        for (bsr bsr2 : $$1) {
            cuq $$7;
            bug $$6 = bsr2.a_($$2);
            if ($$6 == bug.a || !$$6.a($$7 = and.a($$0, $$3, $$6.a().s()))) continue;
            $$4.put(bsr2, $$7);
            if (!(bsr2 instanceof aqv)) continue;
            ((aqv)bsr2).cd.d();
        }
        if ($$4.isEmpty()) {
            throw e.create((Object)$$2);
        }
        if ($$4.size() == 1) {
            Map.Entry $$8 = $$4.entrySet().iterator().next();
            $$0.a(() -> wz.a("commands.item.entity.set.success.single", ((bsr)$$8.getKey()).S_(), ((cuq)$$8.getValue()).F()), true);
        } else {
            $$0.a(() -> wz.a("commands.item.entity.set.success.multiple", $$4.size()), true);
        }
        return $$4.size();
    }

    private static int a(et $$0, jd $$1, int $$2, cuq $$3) throws CommandSyntaxException {
        bqk $$4 = and.a($$0, $$1, a);
        if ($$2 < 0 || $$2 >= $$4.b()) {
            throw c.create((Object)$$2);
        }
        $$4.a($$2, $$3);
        $$0.a(() -> wz.a("commands.item.block.set.success", $$1.u(), $$1.v(), $$1.w(), $$3.F()), true);
        return 1;
    }

    static bqk a(et $$0, jd $$1, Dynamic3CommandExceptionType $$2) throws CommandSyntaxException {
        dqh $$3 = $$0.e().c_($$1);
        if (!($$3 instanceof bqk)) {
            throw $$2.create((Object)$$1.u(), (Object)$$1.v(), (Object)$$1.w());
        }
        return (bqk)((Object)$$3);
    }

    private static int a(et $$0, Collection<? extends bsr> $$1, int $$2, cuq $$3) throws CommandSyntaxException {
        ArrayList $$4 = Lists.newArrayListWithCapacity((int)$$1.size());
        for (bsr bsr2 : $$1) {
            bug $$6 = bsr2.a_($$2);
            if ($$6 == bug.a || !$$6.a($$3.s())) continue;
            $$4.add(bsr2);
            if (!(bsr2 instanceof aqv)) continue;
            ((aqv)bsr2).cd.d();
        }
        if ($$4.isEmpty()) {
            throw f.create((Object)$$3.F(), (Object)$$2);
        }
        if ($$4.size() == 1) {
            $$0.a(() -> wz.a("commands.item.entity.set.success.single", ((bsr)$$4.iterator().next()).S_(), $$3.F()), true);
        } else {
            $$0.a(() -> wz.a("commands.item.entity.set.success.multiple", $$4.size(), $$3.F()), true);
        }
        return $$4.size();
    }

    private static int a(et $$0, jd $$1, int $$2, Collection<? extends bsr> $$3, int $$4) throws CommandSyntaxException {
        return and.a($$0, $$3, $$4, and.a($$0, $$1, $$2));
    }

    private static int a(et $$0, jd $$1, int $$2, Collection<? extends bsr> $$3, int $$4, jm<etf> $$5) throws CommandSyntaxException {
        return and.a($$0, $$3, $$4, and.a($$0, $$5, and.a($$0, $$1, $$2)));
    }

    private static int a(et $$0, jd $$1, int $$2, jd $$3, int $$4) throws CommandSyntaxException {
        return and.a($$0, $$3, $$4, and.a($$0, $$1, $$2));
    }

    private static int a(et $$0, jd $$1, int $$2, jd $$3, int $$4, jm<etf> $$5) throws CommandSyntaxException {
        return and.a($$0, $$3, $$4, and.a($$0, $$5, and.a($$0, $$1, $$2)));
    }

    private static int a(et $$0, bsr $$1, int $$2, jd $$3, int $$4) throws CommandSyntaxException {
        return and.a($$0, $$3, $$4, and.a($$1, $$2));
    }

    private static int a(et $$0, bsr $$1, int $$2, jd $$3, int $$4, jm<etf> $$5) throws CommandSyntaxException {
        return and.a($$0, $$3, $$4, and.a($$0, $$5, and.a($$1, $$2)));
    }

    private static int a(et $$0, bsr $$1, int $$2, Collection<? extends bsr> $$3, int $$4) throws CommandSyntaxException {
        return and.a($$0, $$3, $$4, and.a($$1, $$2));
    }

    private static int a(et $$0, bsr $$1, int $$2, Collection<? extends bsr> $$3, int $$4, jm<etf> $$5) throws CommandSyntaxException {
        return and.a($$0, $$3, $$4, and.a($$0, $$5, and.a($$1, $$2)));
    }

    private static cuq a(et $$0, jm<etf> $$1, cuq $$2) {
        aqu $$3 = $$0.e();
        eru $$4 = new eru.a($$3).a(eun.f, $$0.d()).b(eun.a, $$0.f()).a(eum.d);
        err $$5 = new err.a($$4).a(Optional.empty());
        $$5.b(err.a($$1.a()));
        cuq $$6 = (cuq)$$1.a().apply($$2, $$5);
        $$6.f($$6.j());
        return $$6;
    }

    private static cuq a(bsr $$0, int $$1) throws CommandSyntaxException {
        bug $$2 = $$0.a_($$1);
        if ($$2 == bug.a) {
            throw d.create((Object)$$1);
        }
        return $$2.a().s();
    }

    private static cuq a(et $$0, jd $$1, int $$2) throws CommandSyntaxException {
        bqk $$3 = and.a($$0, $$1, b);
        if ($$2 < 0 || $$2 >= $$3.b()) {
            throw d.create((Object)$$2);
        }
        return $$3.a($$2).s();
    }
}

