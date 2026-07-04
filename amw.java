/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Lists;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.function.Predicate;
import javax.annotation.Nullable;

public class amw {
    private static final Dynamic2CommandExceptionType a = new Dynamic2CommandExceptionType(($$0, $$1) -> wz.b("commands.fill.toobig", $$0, $$1));
    static final gk b = new gk(dga.a.o(), Collections.emptySet(), null);
    private static final SimpleCommandExceptionType c = new SimpleCommandExceptionType((Message)wz.c("commands.fill.failed"));

    public static void a(CommandDispatcher<et> $$03, ep $$1) {
        $$03.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("fill").requires($$0 -> $$0.c(2))).then(eu.a("from", gp.a()).then(eu.a("to", gp.a()).then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)eu.a("block", gm.a($$1)).executes($$0 -> amw.a((et)$$0.getSource(), ejj.a(gp.a((CommandContext<et>)$$0, "from"), gp.a((CommandContext<et>)$$0, "to")), gm.a((CommandContext<et>)$$0, "block"), amw$a.a, null))).then(((LiteralArgumentBuilder)eu.a("replace").executes($$0 -> amw.a((et)$$0.getSource(), ejj.a(gp.a((CommandContext<et>)$$0, "from"), gp.a((CommandContext<et>)$$0, "to")), gm.a((CommandContext<et>)$$0, "block"), amw$a.a, null))).then(eu.a("filter", gl.a($$1)).executes($$0 -> amw.a((et)$$0.getSource(), ejj.a(gp.a((CommandContext<et>)$$0, "from"), gp.a((CommandContext<et>)$$0, "to")), gm.a((CommandContext<et>)$$0, "block"), amw$a.a, gl.a((CommandContext<et>)$$0, "filter")))))).then(eu.a("keep").executes($$02 -> amw.a((et)$$02.getSource(), ejj.a(gp.a((CommandContext<et>)$$02, "from"), gp.a((CommandContext<et>)$$02, "to")), gm.a((CommandContext<et>)$$02, "block"), amw$a.a, $$0 -> $$0.c().u($$0.d()))))).then(eu.a("outline").executes($$0 -> amw.a((et)$$0.getSource(), ejj.a(gp.a((CommandContext<et>)$$0, "from"), gp.a((CommandContext<et>)$$0, "to")), gm.a((CommandContext<et>)$$0, "block"), amw$a.b, null)))).then(eu.a("hollow").executes($$0 -> amw.a((et)$$0.getSource(), ejj.a(gp.a((CommandContext<et>)$$0, "from"), gp.a((CommandContext<et>)$$0, "to")), gm.a((CommandContext<et>)$$0, "block"), amw$a.c, null)))).then(eu.a("destroy").executes($$0 -> amw.a((et)$$0.getSource(), ejj.a(gp.a((CommandContext<et>)$$0, "from"), gp.a((CommandContext<et>)$$0, "to")), gm.a((CommandContext<et>)$$0, "block"), amw$a.d, null)))))));
    }

    private static int a(et $$0, ejj $$1, gk $$2, a $$3, @Nullable Predicate<dtg> $$4) throws CommandSyntaxException {
        int $$6;
        int $$5 = $$1.d() * $$1.e() * $$1.f();
        if ($$5 > ($$6 = $$0.e().ab().c(dcs.z))) {
            throw a.create((Object)$$6, (Object)$$5);
        }
        ArrayList $$7 = Lists.newArrayList();
        aqu $$8 = $$0.e();
        int $$9 = 0;
        for (jd $$10 : jd.b($$1.h(), $$1.i(), $$1.j(), $$1.k(), $$1.l(), $$1.m())) {
            gk $$11;
            if ($$4 != null && !$$4.test(new dtg($$8, $$10, true)) || ($$11 = $$3.e.filter($$1, $$10, $$2, $$8)) == null) continue;
            dqh $$12 = $$8.c_($$10);
            bqi.a_($$12);
            if (!$$11.a($$8, $$10, 2)) continue;
            $$7.add($$10.j());
            ++$$9;
        }
        for (jd $$13 : $$7) {
            dfy $$14 = $$8.a_($$13).b();
            $$8.b($$13, $$14);
        }
        if ($$9 == 0) {
            throw c.create();
        }
        int $$15 = $$9;
        $$0.a(() -> wz.a("commands.fill.success", $$15), true);
        return $$9;
    }

    static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a(($$0, $$1, $$2, $$3) -> $$2);
        public static final /* enum */ a b = new a(($$0, $$1, $$2, $$3) -> {
            if ($$1.u() == $$0.h() || $$1.u() == $$0.k() || $$1.v() == $$0.i() || $$1.v() == $$0.l() || $$1.w() == $$0.j() || $$1.w() == $$0.m()) {
                return $$2;
            }
            return null;
        });
        public static final /* enum */ a c = new a(($$0, $$1, $$2, $$3) -> {
            if ($$1.u() == $$0.h() || $$1.u() == $$0.k() || $$1.v() == $$0.i() || $$1.v() == $$0.l() || $$1.w() == $$0.j() || $$1.w() == $$0.m()) {
                return $$2;
            }
            return b;
        });
        public static final /* enum */ a d = new a(($$0, $$1, $$2, $$3) -> {
            $$3.b($$1, true);
            return $$2;
        });
        public final aoh.a e;
        private static final /* synthetic */ a[] f;

        public static a[] values() {
            return (a[])f.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(aoh.a $$0) {
            this.e = $$0;
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c, d};
        }

        static {
            f = amw$a.a();
        }
    }
}

