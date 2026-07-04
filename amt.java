/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  com.google.common.collect.Lists
 *  com.mojang.brigadier.Command
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.RedirectModifier
 *  com.mojang.brigadier.arguments.DoubleArgumentType
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.context.ContextChain
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  com.mojang.brigadier.suggestion.SuggestionProvider
 *  com.mojang.brigadier.tree.CommandNode
 *  com.mojang.brigadier.tree.LiteralCommandNode
 *  it.unimi.dsi.fastutil.ints.IntList
 *  javax.annotation.Nullable
 */
import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Lists;
import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.RedirectModifier;
import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.context.ContextChain;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import it.unimi.dsi.fastutil.ints.IntList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.function.Function;
import java.util.function.IntFunction;
import java.util.function.IntPredicate;
import java.util.function.Predicate;
import java.util.stream.Stream;
import javax.annotation.Nullable;

public class amt {
    private static final int b = 32768;
    private static final Dynamic2CommandExceptionType c = new Dynamic2CommandExceptionType(($$0, $$1) -> wz.b("commands.execute.blocks.toobig", $$0, $$1));
    private static final SimpleCommandExceptionType d = new SimpleCommandExceptionType((Message)wz.c("commands.execute.conditional.fail"));
    private static final DynamicCommandExceptionType e = new DynamicCommandExceptionType($$0 -> wz.b("commands.execute.conditional.fail_count", $$0));
    @VisibleForTesting
    public static final Dynamic2CommandExceptionType a = new Dynamic2CommandExceptionType(($$0, $$1) -> wz.b("commands.execute.function.instantiationFailure", $$0, $$1));
    private static final SuggestionProvider<et> f = ($$0, $$1) -> {
        alb.b $$2 = ((et)$$0.getSource()).l().be();
        return ey.a($$2.a(lu.be), $$1);
    };

    public static void a(CommandDispatcher<et> $$02, ep $$1) {
        LiteralCommandNode $$2 = $$02.register((LiteralArgumentBuilder)eu.a("execute").requires($$0 -> $$0.c(2)));
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("execute").requires($$0 -> $$0.c(2))).then(eu.a("run").redirect((CommandNode)$$02.getRoot()))).then(amt.a((CommandNode<et>)$$2, eu.a("if"), true, $$1))).then(amt.a((CommandNode<et>)$$2, eu.a("unless"), false, $$1))).then(eu.a("as").then(eu.a("targets", fg.b()).fork((CommandNode)$$2, $$0 -> {
            ArrayList $$1 = Lists.newArrayList();
            for (bsr bsr2 : fg.c((CommandContext<et>)$$0, "targets")) {
                $$1.add(((et)$$0.getSource()).a(bsr2));
            }
            return $$1;
        })))).then(eu.a("at").then(eu.a("targets", fg.b()).fork((CommandNode)$$2, $$0 -> {
            ArrayList $$1 = Lists.newArrayList();
            for (bsr bsr2 : fg.c((CommandContext<et>)$$0, "targets")) {
                $$1.add(((et)$$0.getSource()).a((aqu)bsr2.dO()).a(bsr2.dm()).a(bsr2.bN()));
            }
            return $$1;
        })))).then(((LiteralArgumentBuilder)eu.a("store").then(amt.a((LiteralCommandNode<et>)$$2, eu.a("result"), true))).then(amt.a((LiteralCommandNode<et>)$$2, eu.a("success"), false)))).then(((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("positioned").then(eu.a("pos", gw.a()).redirect((CommandNode)$$2, $$0 -> ((et)$$0.getSource()).a(gw.a((CommandContext<et>)$$0, "pos")).a(ff.a.a)))).then(eu.a("as").then(eu.a("targets", fg.b()).fork((CommandNode)$$2, $$0 -> {
            ArrayList $$1 = Lists.newArrayList();
            for (bsr bsr2 : fg.c((CommandContext<et>)$$0, "targets")) {
                $$1.add(((et)$$0.getSource()).a(bsr2.dm()));
            }
            return $$1;
        })))).then(eu.a("over").then(eu.a("heightmap", fj.a()).redirect((CommandNode)$$2, $$0 -> {
            exc $$1 = ((et)$$0.getSource()).d();
            aqu $$2 = ((et)$$0.getSource()).e();
            double $$3 = $$1.a();
            double $$4 = $$1.c();
            if (!$$2.b(kf.b($$3), kf.b($$4))) {
                throw gp.a.create();
            }
            int $$5 = $$2.a(fj.a((CommandContext<et>)$$0, "heightmap"), ayo.a($$3), ayo.a($$4));
            return ((et)$$0.getSource()).a(new exc($$3, $$5, $$4));
        }))))).then(((LiteralArgumentBuilder)eu.a("rotated").then(eu.a("rot", gt.a()).redirect((CommandNode)$$2, $$0 -> ((et)$$0.getSource()).a(gt.a((CommandContext<et>)$$0, "rot").b((et)$$0.getSource()))))).then(eu.a("as").then(eu.a("targets", fg.b()).fork((CommandNode)$$2, $$0 -> {
            ArrayList $$1 = Lists.newArrayList();
            for (bsr bsr2 : fg.c((CommandContext<et>)$$0, "targets")) {
                $$1.add(((et)$$0.getSource()).a(bsr2.bN()));
            }
            return $$1;
        }))))).then(((LiteralArgumentBuilder)eu.a("facing").then(eu.a("entity").then(eu.a("targets", fg.b()).then(eu.a("anchor", ff.a()).fork((CommandNode)$$2, $$0 -> {
            ArrayList $$1 = Lists.newArrayList();
            ff.a $$2 = ff.a((CommandContext<et>)$$0, "anchor");
            for (bsr bsr2 : fg.c((CommandContext<et>)$$0, "targets")) {
                $$1.add(((et)$$0.getSource()).a(bsr2, $$2));
            }
            return $$1;
        }))))).then(eu.a("pos", gw.a()).redirect((CommandNode)$$2, $$0 -> ((et)$$0.getSource()).b(gw.a((CommandContext<et>)$$0, "pos")))))).then(eu.a("align").then(eu.a("axes", gu.a()).redirect((CommandNode)$$2, $$0 -> ((et)$$0.getSource()).a(((et)$$0.getSource()).d().a(gu.a((CommandContext<et>)$$0, "axes"))))))).then(eu.a("anchored").then(eu.a("anchor", ff.a()).redirect((CommandNode)$$2, $$0 -> ((et)$$0.getSource()).a(ff.a((CommandContext<et>)$$0, "anchor")))))).then(eu.a("in").then(eu.a("dimension", fe.a()).redirect((CommandNode)$$2, $$0 -> ((et)$$0.getSource()).a(fe.a((CommandContext<et>)$$0, "dimension")))))).then(eu.a("summon").then(eu.a("entity", fs.a($$1, lu.z)).suggests(is.d).redirect((CommandNode)$$2, $$0 -> amt.a((et)$$0.getSource(), fs.e((CommandContext<et>)$$0, "entity")))))).then(amt.a((CommandNode<et>)$$2, eu.a("on"))));
    }

    private static ArgumentBuilder<et, ?> a(LiteralCommandNode<et> $$0, LiteralArgumentBuilder<et> $$12, boolean $$2) {
        $$12.then(eu.a("score").then(eu.a("targets", fy.b()).suggests(fy.a).then(eu.a("objective", fn.a()).redirect($$0, $$1 -> amt.a((et)$$1.getSource(), fy.c((CommandContext<et>)$$1, "targets"), fn.a((CommandContext<et>)$$1, "objective"), $$2)))));
        $$12.then(eu.a("bossbar").then(((RequiredArgumentBuilder)eu.a("id", fu.a()).suggests(amd.a).then(eu.a("value").redirect($$0, $$1 -> amt.a((et)$$1.getSource(), amd.a((CommandContext<et>)$$1), true, $$2)))).then(eu.a("max").redirect($$0, $$1 -> amt.a((et)$$1.getSource(), amd.a((CommandContext<et>)$$1), false, $$2)))));
        for (aph.c $$32 : aph.b) {
            $$32.a((ArgumentBuilder<et, ?>)$$12, $$3 -> $$3.then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)eu.a("path", fl.a()).then(eu.a("int").then(eu.a("scale", DoubleArgumentType.doubleArg()).redirect((CommandNode)$$0, $$2 -> amt.a((et)$$2.getSource(), $$32.a((CommandContext<et>)$$2), fl.a((CommandContext<et>)$$2, "path"), (int $$1) -> ug.a((int)((double)$$1 * DoubleArgumentType.getDouble((CommandContext)$$2, (String)"scale"))), $$2))))).then(eu.a("float").then(eu.a("scale", DoubleArgumentType.doubleArg()).redirect((CommandNode)$$0, $$2 -> amt.a((et)$$2.getSource(), $$32.a((CommandContext<et>)$$2), fl.a((CommandContext<et>)$$2, "path"), (int $$1) -> ue.a((float)((double)$$1 * DoubleArgumentType.getDouble((CommandContext)$$2, (String)"scale"))), $$2))))).then(eu.a("short").then(eu.a("scale", DoubleArgumentType.doubleArg()).redirect((CommandNode)$$0, $$2 -> amt.a((et)$$2.getSource(), $$32.a((CommandContext<et>)$$2), fl.a((CommandContext<et>)$$2, "path"), (int $$1) -> ut.a((short)((double)$$1 * DoubleArgumentType.getDouble((CommandContext)$$2, (String)"scale"))), $$2))))).then(eu.a("long").then(eu.a("scale", DoubleArgumentType.doubleArg()).redirect((CommandNode)$$0, $$2 -> amt.a((et)$$2.getSource(), $$32.a((CommandContext<et>)$$2), fl.a((CommandContext<et>)$$2, "path"), (int $$1) -> uj.a((long)((double)$$1 * DoubleArgumentType.getDouble((CommandContext)$$2, (String)"scale"))), $$2))))).then(eu.a("double").then(eu.a("scale", DoubleArgumentType.doubleArg()).redirect((CommandNode)$$0, $$2 -> amt.a((et)$$2.getSource(), $$32.a((CommandContext<et>)$$2), fl.a((CommandContext<et>)$$2, "path"), (int $$1) -> uc.a((double)$$1 * DoubleArgumentType.getDouble((CommandContext)$$2, (String)"scale")), $$2))))).then(eu.a("byte").then(eu.a("scale", DoubleArgumentType.doubleArg()).redirect((CommandNode)$$0, $$2 -> amt.a((et)$$2.getSource(), $$32.a((CommandContext<et>)$$2), fl.a((CommandContext<et>)$$2, "path"), (int $$1) -> tz.a((byte)((double)$$1 * DoubleArgumentType.getDouble((CommandContext)$$2, (String)"scale"))), $$2))))));
        }
        return $$12;
    }

    private static et a(et $$0, Collection<eyf> $$1, exy $$2, boolean $$3) {
        alk $$42 = $$0.l().aK();
        return $$0.a(($$4, $$5) -> {
            for (eyf $$6 : $$1) {
                eye $$7 = $$42.c($$6, $$2);
                int $$8 = $$3 ? $$5 : ($$4 ? 1 : 0);
                $$7.a($$8);
            }
        }, eq::chain);
    }

    private static et a(et $$0, als $$1, boolean $$2, boolean $$32) {
        return $$0.a(($$3, $$4) -> {
            int $$5;
            int n2 = $$32 ? $$4 : ($$5 = $$3 ? 1 : 0);
            if ($$2) {
                $$1.a($$5);
            } else {
                $$1.b($$5);
            }
        }, eq::chain);
    }

    private static et a(et $$0, apg $$1, fl.g $$2, IntFunction<uy> $$3, boolean $$42) {
        return $$0.a(($$4, $$5) -> {
            try {
                ub $$6 = $$1.a();
                int $$7 = $$42 ? $$5 : ($$4 ? 1 : 0);
                $$2.a((uy)$$6, (uy)$$3.apply($$7));
                $$1.a($$6);
            }
            catch (CommandSyntaxException commandSyntaxException) {
                // empty catch block
            }
        }, eq::chain);
    }

    private static boolean a(aqu $$0, jd $$1) {
        dcd $$2 = new dcd($$1);
        dvi $$3 = $$0.l().a($$2.e, $$2.f);
        if ($$3 != null) {
            return $$3.D() == aql.d && $$0.c($$2.a());
        }
        return false;
    }

    private static ArgumentBuilder<et, ?> a(CommandNode<et> $$03, LiteralArgumentBuilder<et> $$12, boolean $$2, ep $$32) {
        ((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)$$12.then(eu.a("block").then(eu.a("pos", gp.a()).then(amt.a($$03, eu.a("block", gl.a($$32)), $$2, (CommandContext<et> $$0) -> gl.a((CommandContext<et>)$$0, "block").test(new dtg(((et)$$0.getSource()).e(), gp.a((CommandContext<et>)$$0, "pos"), true))))))).then(eu.a("biome").then(eu.a("pos", gp.a()).then(amt.a($$03, eu.a("biome", fw.a($$32, lu.aF)), $$2, (CommandContext<et> $$0) -> fw.a((CommandContext<et>)$$0, "biome", lu.aF).test(((et)$$0.getSource()).e().t(gp.a((CommandContext<et>)$$0, "pos")))))))).then(eu.a("loaded").then(amt.a($$03, eu.a("pos", gp.a()), $$2, (CommandContext<et> $$0) -> amt.a(((et)$$0.getSource()).e(), gp.b((CommandContext<et>)$$0, "pos")))))).then(eu.a("dimension").then(amt.a($$03, eu.a("dimension", fe.a()), $$2, (CommandContext<et> $$0) -> fe.a((CommandContext<et>)$$0, "dimension") == ((et)$$0.getSource()).e())))).then(eu.a("score").then(eu.a("target", fy.a()).suggests(fy.a).then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)eu.a("targetObjective", fn.a()).then(eu.a("=").then(eu.a("source", fy.a()).suggests(fy.a).then(amt.a($$03, eu.a("sourceObjective", fn.a()), $$2, (CommandContext<et> $$02) -> amt.a((CommandContext<et>)$$02, (int $$0, int $$1) -> $$0 == $$1)))))).then(eu.a("<").then(eu.a("source", fy.a()).suggests(fy.a).then(amt.a($$03, eu.a("sourceObjective", fn.a()), $$2, (CommandContext<et> $$02) -> amt.a((CommandContext<et>)$$02, (int $$0, int $$1) -> $$0 < $$1)))))).then(eu.a("<=").then(eu.a("source", fy.a()).suggests(fy.a).then(amt.a($$03, eu.a("sourceObjective", fn.a()), $$2, (CommandContext<et> $$02) -> amt.a((CommandContext<et>)$$02, (int $$0, int $$1) -> $$0 <= $$1)))))).then(eu.a(">").then(eu.a("source", fy.a()).suggests(fy.a).then(amt.a($$03, eu.a("sourceObjective", fn.a()), $$2, (CommandContext<et> $$02) -> amt.a((CommandContext<et>)$$02, (int $$0, int $$1) -> $$0 > $$1)))))).then(eu.a(">=").then(eu.a("source", fy.a()).suggests(fy.a).then(amt.a($$03, eu.a("sourceObjective", fn.a()), $$2, (CommandContext<et> $$02) -> amt.a((CommandContext<et>)$$02, (int $$0, int $$1) -> $$0 >= $$1)))))).then(eu.a("matches").then(amt.a($$03, eu.a("range", fr.a()), $$2, (CommandContext<et> $$0) -> amt.a((CommandContext<et>)$$0, fr.b.a((CommandContext<et>)$$0, "range"))))))))).then(eu.a("blocks").then(eu.a("start", gp.a()).then(eu.a("end", gp.a()).then(((RequiredArgumentBuilder)eu.a("destination", gp.a()).then(amt.a($$03, eu.a("all"), $$2, false))).then(amt.a($$03, eu.a("masked"), $$2, true))))))).then(eu.a("entity").then(((RequiredArgumentBuilder)eu.a("entities", fg.b()).fork($$03, $$1 -> amt.a((CommandContext<et>)$$1, $$2, !fg.c((CommandContext<et>)$$1, "entities").isEmpty()))).executes(amt.a($$2, (CommandContext<et> $$0) -> fg.c((CommandContext<et>)$$0, "entities").size()))))).then(eu.a("predicate").then(amt.a($$03, eu.a("predicate", fv.c($$32)).suggests(f), $$2, (CommandContext<et> $$0) -> amt.a((et)$$0.getSource(), fv.c((CommandContext<et>)$$0, "predicate")))))).then(eu.a("function").then(eu.a("name", hb.a()).suggests(amy.b).fork($$03, (RedirectModifier)new d($$2))))).then(((LiteralArgumentBuilder)eu.a("items").then(eu.a("entity").then(eu.a("entities", fg.b()).then(eu.a("slots", gc.a()).then(((RequiredArgumentBuilder)eu.a("item_predicate", hf.a($$32)).fork($$03, $$1 -> amt.a((CommandContext<et>)$$1, $$2, amt.a(fg.b((CommandContext<et>)$$1, "entities"), gc.a((CommandContext<et>)$$1, "slots"), hf.a((CommandContext<et>)$$1, "item_predicate")) > 0))).executes(amt.a($$2, (CommandContext<et> $$0) -> amt.a(fg.b((CommandContext<et>)$$0, "entities"), gc.a((CommandContext<et>)$$0, "slots"), hf.a((CommandContext<et>)$$0, "item_predicate"))))))))).then(eu.a("block").then(eu.a("pos", gp.a()).then(eu.a("slots", gc.a()).then(((RequiredArgumentBuilder)eu.a("item_predicate", hf.a($$32)).fork($$03, $$1 -> amt.a((CommandContext<et>)$$1, $$2, amt.a((et)$$1.getSource(), gp.a((CommandContext<et>)$$1, "pos"), gc.a((CommandContext<et>)$$1, "slots"), hf.a((CommandContext<et>)$$1, "item_predicate")) > 0))).executes(amt.a($$2, (CommandContext<et> $$0) -> amt.a((et)$$0.getSource(), gp.a((CommandContext<et>)$$0, "pos"), gc.a((CommandContext<et>)$$0, "slots"), hf.a((CommandContext<et>)$$0, "item_predicate")))))))));
        for (aph.c $$4 : aph.c) {
            $$12.then($$4.a((ArgumentBuilder<et, ?>)eu.a("data"), $$3 -> $$3.then(((RequiredArgumentBuilder)eu.a("path", fl.a()).fork($$03, $$2 -> amt.a((CommandContext<et>)$$2, $$2, amt.a($$4.a((CommandContext<et>)$$2), fl.a((CommandContext<et>)$$2, "path")) > 0))).executes(amt.a($$2, (CommandContext<et> $$1) -> amt.a($$4.a((CommandContext<et>)$$1), fl.a((CommandContext<et>)$$1, "path")))))));
        }
        return $$12;
    }

    private static int a(Iterable<? extends bsr> $$0, crr $$1, Predicate<cuq> $$2) {
        int $$3 = 0;
        for (bsr bsr2 : $$0) {
            IntList $$5 = $$1.a();
            for (int $$6 = 0; $$6 < $$5.size(); ++$$6) {
                int $$7 = $$5.getInt($$6);
                bug $$8 = bsr2.a_($$7);
                cuq $$9 = $$8.a();
                if (!$$2.test($$9)) continue;
                $$3 += $$9.H();
            }
        }
        return $$3;
    }

    private static int a(et $$0, jd $$1, crr $$2, Predicate<cuq> $$3) throws CommandSyntaxException {
        int $$4 = 0;
        bqk $$5 = and.a($$0, $$1, and.b);
        int $$6 = $$5.b();
        IntList $$7 = $$2.a();
        for (int $$8 = 0; $$8 < $$7.size(); ++$$8) {
            cuq $$10;
            int $$9 = $$7.getInt($$8);
            if ($$9 < 0 || $$9 >= $$6 || !$$3.test($$10 = $$5.a($$9))) continue;
            $$4 += $$10.H();
        }
        return $$4;
    }

    private static Command<et> a(boolean $$0, b $$12) {
        if ($$0) {
            return $$1 -> {
                int $$2 = $$12.test((CommandContext<et>)$$1);
                if ($$2 > 0) {
                    ((et)$$1.getSource()).a(() -> wz.a("commands.execute.conditional.pass_count", $$2), false);
                    return $$2;
                }
                throw d.create();
            };
        }
        return $$1 -> {
            int $$2 = $$12.test((CommandContext<et>)$$1);
            if ($$2 == 0) {
                ((et)$$1.getSource()).a(() -> wz.c("commands.execute.conditional.pass"), false);
                return 1;
            }
            throw e.create((Object)$$2);
        };
    }

    private static int a(apg $$0, fl.g $$1) throws CommandSyntaxException {
        return $$1.b($$0.a());
    }

    private static boolean a(CommandContext<et> $$0, e $$1) throws CommandSyntaxException {
        eyf $$2 = fy.a($$0, "target");
        exy $$3 = fn.a($$0, "targetObjective");
        eyf $$4 = fy.a($$0, "source");
        exy $$5 = fn.a($$0, "sourceObjective");
        alk $$6 = ((et)$$0.getSource()).l().aK();
        eyc $$7 = $$6.d($$2, $$3);
        eyc $$8 = $$6.d($$4, $$5);
        if ($$7 == null || $$8 == null) {
            return false;
        }
        return $$1.test($$7.a(), $$8.a());
    }

    private static boolean a(CommandContext<et> $$0, dh.d $$1) throws CommandSyntaxException {
        eyf $$2 = fy.a($$0, "target");
        exy $$3 = fn.a($$0, "targetObjective");
        alk $$4 = ((et)$$0.getSource()).l().aK();
        eyc $$5 = $$4.d($$2, $$3);
        if ($$5 == null) {
            return false;
        }
        return $$1.d($$5.a());
    }

    private static boolean a(et $$0, jm<evc> $$1) {
        aqu $$2 = $$0.e();
        eru $$3 = new eru.a($$2).a(eun.f, $$0.d()).b(eun.a, $$0.f()).a(eum.d);
        err $$4 = new err.a($$3).a(Optional.empty());
        $$4.b(err.a($$1.a()));
        return $$1.a().test($$4);
    }

    private static Collection<et> a(CommandContext<et> $$0, boolean $$1, boolean $$2) {
        if ($$2 == $$1) {
            return Collections.singleton((et)$$0.getSource());
        }
        return Collections.emptyList();
    }

    private static ArgumentBuilder<et, ?> a(CommandNode<et> $$0, ArgumentBuilder<et, ?> $$1, boolean $$22, c $$3) {
        return $$1.fork($$0, $$2 -> amt.a((CommandContext<et>)$$2, $$22, $$3.test((CommandContext<et>)$$2))).executes($$2 -> {
            if ($$22 == $$3.test((CommandContext<et>)$$2)) {
                ((et)$$2.getSource()).a(() -> wz.c("commands.execute.conditional.pass"), false);
                return 1;
            }
            throw d.create();
        });
    }

    private static ArgumentBuilder<et, ?> a(CommandNode<et> $$0, ArgumentBuilder<et, ?> $$12, boolean $$22, boolean $$3) {
        return $$12.fork($$0, $$2 -> amt.a((CommandContext<et>)$$2, $$22, amt.c((CommandContext<et>)$$2, $$3).isPresent())).executes($$22 ? $$1 -> amt.a((CommandContext<et>)$$1, $$3) : $$1 -> amt.b((CommandContext<et>)$$1, $$3));
    }

    private static int a(CommandContext<et> $$0, boolean $$1) throws CommandSyntaxException {
        OptionalInt $$2 = amt.c($$0, $$1);
        if ($$2.isPresent()) {
            ((et)$$0.getSource()).a(() -> wz.a("commands.execute.conditional.pass_count", $$2.getAsInt()), false);
            return $$2.getAsInt();
        }
        throw d.create();
    }

    private static int b(CommandContext<et> $$0, boolean $$1) throws CommandSyntaxException {
        OptionalInt $$2 = amt.c($$0, $$1);
        if ($$2.isPresent()) {
            throw e.create((Object)$$2.getAsInt());
        }
        ((et)$$0.getSource()).a(() -> wz.c("commands.execute.conditional.pass"), false);
        return 1;
    }

    private static OptionalInt c(CommandContext<et> $$0, boolean $$1) throws CommandSyntaxException {
        return amt.a(((et)$$0.getSource()).e(), gp.a($$0, "start"), gp.a($$0, "end"), gp.a($$0, "destination"), $$1);
    }

    private static OptionalInt a(aqu $$0, jd $$1, jd $$2, jd $$3, boolean $$4) throws CommandSyntaxException {
        ejj $$5 = ejj.a($$1, $$2);
        ejj $$6 = ejj.a($$3, $$3.a($$5.c()));
        jd $$7 = new jd($$6.h() - $$5.h(), $$6.i() - $$5.i(), $$6.j() - $$5.j());
        int $$8 = $$5.d() * $$5.e() * $$5.f();
        if ($$8 > 32768) {
            throw c.create((Object)32768, (Object)$$8);
        }
        ka $$9 = $$0.H_();
        int $$10 = 0;
        for (int $$11 = $$5.j(); $$11 <= $$5.m(); ++$$11) {
            for (int $$12 = $$5.i(); $$12 <= $$5.l(); ++$$12) {
                for (int $$13 = $$5.h(); $$13 <= $$5.k(); ++$$13) {
                    jd $$14 = new jd($$13, $$12, $$11);
                    jd $$15 = $$14.a($$7);
                    dtc $$16 = $$0.a_($$14);
                    if ($$4 && $$16.a(dga.a)) continue;
                    if ($$16 != $$0.a_($$15)) {
                        return OptionalInt.empty();
                    }
                    dqh $$17 = $$0.c_($$14);
                    dqh $$18 = $$0.c_($$15);
                    if ($$17 != null) {
                        ub $$20;
                        if ($$18 == null) {
                            return OptionalInt.empty();
                        }
                        if ($$18.r() != $$17.r()) {
                            return OptionalInt.empty();
                        }
                        if (!$$17.t().equals($$18.t())) {
                            return OptionalInt.empty();
                        }
                        ub $$19 = $$17.e($$9);
                        if (!$$19.equals($$20 = $$18.e($$9))) {
                            return OptionalInt.empty();
                        }
                    }
                    ++$$10;
                }
            }
        }
        return OptionalInt.of($$10);
    }

    private static RedirectModifier<et> a(Function<bsr, Optional<bsr>> $$0) {
        return $$12 -> {
            et $$2 = (et)$$12.getSource();
            bsr $$3 = $$2.f();
            if ($$3 == null) {
                return List.of();
            }
            return ((Optional)$$0.apply($$3)).filter($$0 -> !$$0.dJ()).map($$1 -> List.of($$2.a((bsr)$$1))).orElse(List.of());
        };
    }

    private static RedirectModifier<et> b(Function<bsr, Stream<bsr>> $$0) {
        return $$1 -> {
            et $$2 = (et)$$1.getSource();
            bsr $$3 = $$2.f();
            if ($$3 == null) {
                return List.of();
            }
            return ((Stream)$$0.apply($$3)).filter($$0 -> !$$0.dJ()).map($$2::a).toList();
        };
    }

    private static LiteralArgumentBuilder<et> a(CommandNode<et> $$02, LiteralArgumentBuilder<et> $$1) {
        return (LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)$$1.then(eu.a("owner").fork($$02, amt.a((bsr $$0) -> {
            Optional<Object> optional;
            if ($$0 instanceof btv) {
                btv $$1 = (btv)((Object)$$0);
                optional = Optional.ofNullable($$1.T_());
            } else {
                optional = Optional.empty();
            }
            return optional;
        })))).then(eu.a("leasher").fork($$02, amt.a((bsr $$0) -> {
            Optional<Object> optional;
            if ($$0 instanceof btk) {
                btk $$1 = (btk)((Object)$$0);
                optional = Optional.ofNullable($$1.A());
            } else {
                optional = Optional.empty();
            }
            return optional;
        })))).then(eu.a("target").fork($$02, amt.a((bsr $$0) -> {
            Optional<Object> optional;
            if ($$0 instanceof bum) {
                bum $$1 = (bum)((Object)$$0);
                optional = Optional.ofNullable($$1.p());
            } else {
                optional = Optional.empty();
            }
            return optional;
        })))).then(eu.a("attacker").fork($$02, amt.a((bsr $$0) -> {
            Optional<Object> optional;
            if ($$0 instanceof bso) {
                bso $$1 = (bso)((Object)$$0);
                optional = Optional.ofNullable($$1.Y_());
            } else {
                optional = Optional.empty();
            }
            return optional;
        })))).then(eu.a("vehicle").fork($$02, amt.a((bsr $$0) -> Optional.ofNullable($$0.dc()))))).then(eu.a("controller").fork($$02, amt.a((bsr $$0) -> Optional.ofNullable($$0.cQ()))))).then(eu.a("origin").fork($$02, amt.a((bsr $$0) -> {
            Optional<Object> optional;
            if ($$0 instanceof bun) {
                bun $$1 = (bun)((Object)$$0);
                optional = Optional.ofNullable($$1.s());
            } else {
                optional = Optional.empty();
            }
            return optional;
        })))).then(eu.a("passengers").fork($$02, amt.b((bsr $$0) -> $$0.cS().stream())));
    }

    private static et a(et $$0, jm.c<bsx<?>> $$1) throws CommandSyntaxException {
        bsr $$2 = aoq.a($$0, $$1, $$0.d(), new ub(), true);
        return $$0.a($$2);
    }

    /*
     * Exception decompiling
     */
    public static <T extends ev<T>> void a(T $$0, List<T> $$1, Function<T, T> $$2, IntPredicate $$3, ContextChain<T> $$4, @Nullable ub $$5, ht<T> $$6, a<T, Collection<ig<T>>> $$7, hn $$8) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private static /* synthetic */ void a(List $$0, ev $$1, ht $$2) {
        for (ii $$3 : $$0) {
            $$2.a(new hz<ev>($$3, $$2.b().d(), true).bind($$1));
        }
        $$2.a(ic.a());
    }

    private static /* synthetic */ void a(IntPredicate $$0, List $$1, ev $$2, boolean $$3, int $$4) {
        if ($$0.test($$4)) {
            $$1.add($$2);
        }
    }

    @FunctionalInterface
    static interface c {
        public boolean test(CommandContext<et> var1) throws CommandSyntaxException;
    }

    @FunctionalInterface
    static interface b {
        public int test(CommandContext<et> var1) throws CommandSyntaxException;
    }

    static class d
    implements hq.a<et> {
        private final IntPredicate a;

        d(boolean $$02) {
            this.a = $$02 ? $$0 -> $$0 != 0 : $$0 -> $$0 == 0;
        }

        @Override
        public void a(et $$02, List<et> $$1, ContextChain<et> $$2, hn $$3, ht<et> $$4) {
            amt.a($$02, $$1, amy::a, this.a, $$2, null, $$4, $$0 -> hb.a((CommandContext<et>)$$0, "name"), $$3);
        }
    }

    @FunctionalInterface
    static interface e {
        public boolean test(int var1, int var2);
    }

    @FunctionalInterface
    public static interface a<T, R> {
        public R get(CommandContext<T> var1) throws CommandSyntaxException;
    }
}

