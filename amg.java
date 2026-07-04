/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.builder.ArgumentBuilder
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
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.Dynamic2CommandExceptionType;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.function.Predicate;
import javax.annotation.Nullable;

public class amg {
    private static final SimpleCommandExceptionType b = new SimpleCommandExceptionType((Message)wz.c("commands.clone.overlap"));
    private static final Dynamic2CommandExceptionType c = new Dynamic2CommandExceptionType(($$0, $$1) -> wz.b("commands.clone.toobig", $$0, $$1));
    private static final SimpleCommandExceptionType d = new SimpleCommandExceptionType((Message)wz.c("commands.clone.failed"));
    public static final Predicate<dtg> a = $$0 -> !$$0.a().i();

    public static void a(CommandDispatcher<et> $$02, ep $$1) {
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("clone").requires($$0 -> $$0.c(2))).then(amg.a($$1, (CommandContext<et> $$0) -> ((et)$$0.getSource()).e()))).then(eu.a("from").then(eu.a("sourceDimension", fe.a()).then(amg.a($$1, (CommandContext<et> $$0) -> fe.a((CommandContext<et>)$$0, "sourceDimension"))))));
    }

    private static ArgumentBuilder<et, ?> a(ep $$02, c<CommandContext<et>, aqu> $$1) {
        return eu.a("begin", gp.a()).then(((RequiredArgumentBuilder)eu.a("end", gp.a()).then(amg.a($$02, $$1, (CommandContext<et> $$0) -> ((et)$$0.getSource()).e()))).then(eu.a("to").then(eu.a("targetDimension", fe.a()).then(amg.a($$02, $$1, (CommandContext<et> $$0) -> fe.a((CommandContext<et>)$$0, "targetDimension"))))));
    }

    private static d a(CommandContext<et> $$0, aqu $$1, String $$2) throws CommandSyntaxException {
        jd $$3 = gp.a($$0, $$1, $$2);
        return new d($$1, $$3);
    }

    private static ArgumentBuilder<et, ?> a(ep $$03, c<CommandContext<et>, aqu> $$12, c<CommandContext<et>, aqu> $$2) {
        c<CommandContext<et>, d> $$32 = $$1 -> amg.a((CommandContext<et>)$$1, (aqu)$$12.apply((CommandContext<et>)$$1), "begin");
        c<CommandContext<et>, d> $$4 = $$1 -> amg.a((CommandContext<et>)$$1, (aqu)$$12.apply((CommandContext<et>)$$1), "end");
        c<CommandContext<et>, d> $$5 = $$1 -> amg.a((CommandContext<et>)$$1, (aqu)$$2.apply((CommandContext<et>)$$1), "destination");
        return ((RequiredArgumentBuilder)((RequiredArgumentBuilder)((RequiredArgumentBuilder)eu.a("destination", gp.a()).executes($$3 -> amg.a((et)$$3.getSource(), (d)$$32.apply($$3), (d)$$4.apply($$3), (d)$$5.apply($$3), $$0 -> true, e.c))).then(amg.a($$32, $$4, $$5, (CommandContext<et> $$02) -> $$0 -> true, eu.a("replace").executes($$3 -> amg.a((et)$$3.getSource(), (d)$$32.apply($$3), (d)$$4.apply($$3), (d)$$5.apply($$3), $$0 -> true, e.c))))).then(amg.a($$32, $$4, $$5, (CommandContext<et> $$0) -> a, eu.a("masked").executes($$3 -> amg.a((et)$$3.getSource(), (d)$$32.apply($$3), (d)$$4.apply($$3), (d)$$5.apply($$3), a, e.c))))).then(eu.a("filtered").then(amg.a($$32, $$4, $$5, (CommandContext<et> $$0) -> gl.a((CommandContext<et>)$$0, "filter"), eu.a("filter", gl.a($$03)).executes($$3 -> amg.a((et)$$3.getSource(), (d)$$32.apply($$3), (d)$$4.apply($$3), (d)$$5.apply($$3), gl.a((CommandContext<et>)$$3, "filter"), e.c)))));
    }

    private static ArgumentBuilder<et, ?> a(c<CommandContext<et>, d> $$0, c<CommandContext<et>, d> $$1, c<CommandContext<et>, d> $$2, c<CommandContext<et>, Predicate<dtg>> $$3, ArgumentBuilder<et, ?> $$42) {
        return $$42.then(eu.a("force").executes($$4 -> amg.a((et)$$4.getSource(), (d)$$0.apply($$4), (d)$$1.apply($$4), (d)$$2.apply($$4), (Predicate)$$3.apply($$4), e.a))).then(eu.a("move").executes($$4 -> amg.a((et)$$4.getSource(), (d)$$0.apply($$4), (d)$$1.apply($$4), (d)$$2.apply($$4), (Predicate)$$3.apply($$4), e.b))).then(eu.a("normal").executes($$4 -> amg.a((et)$$4.getSource(), (d)$$0.apply($$4), (d)$$1.apply($$4), (d)$$2.apply($$4), (Predicate)$$3.apply($$4), e.c)));
    }

    private static int a(et $$0, d $$1, d $$2, d $$3, Predicate<dtg> $$4, e $$5) throws CommandSyntaxException {
        int $$15;
        jd $$6 = $$1.b();
        jd $$7 = $$2.b();
        ejj $$8 = ejj.a($$6, $$7);
        jd $$9 = $$3.b();
        jd $$10 = $$9.a($$8.c());
        ejj $$11 = ejj.a($$9, $$10);
        aqu $$12 = $$1.a();
        aqu $$13 = $$3.a();
        if (!$$5.a() && $$12 == $$13 && $$11.a($$8)) {
            throw b.create();
        }
        int $$14 = $$8.d() * $$8.e() * $$8.f();
        if ($$14 > ($$15 = $$0.e().ab().c(dcs.z))) {
            throw c.create((Object)$$15, (Object)$$14);
        }
        if (!$$12.a($$6, $$7) || !$$13.a($$9, $$10)) {
            throw gp.a.create();
        }
        ArrayList $$16 = Lists.newArrayList();
        ArrayList $$17 = Lists.newArrayList();
        ArrayList $$18 = Lists.newArrayList();
        LinkedList $$19 = Lists.newLinkedList();
        jd $$20 = new jd($$11.h() - $$8.h(), $$11.i() - $$8.i(), $$11.j() - $$8.j());
        for (int $$21 = $$8.j(); $$21 <= $$8.m(); ++$$21) {
            for (int $$22 = $$8.i(); $$22 <= $$8.l(); ++$$22) {
                for (int $$23 = $$8.h(); $$23 <= $$8.k(); ++$$23) {
                    jd $$24 = new jd($$23, $$22, $$21);
                    jd $$25 = $$24.a($$20);
                    dtg $$26 = new dtg($$12, $$24, false);
                    dtc $$27 = $$26.a();
                    if (!$$4.test($$26)) continue;
                    dqh $$28 = $$12.c_($$24);
                    if ($$28 != null) {
                        a $$29 = new a($$28.e($$0.v()), $$28.t());
                        $$17.add(new b($$25, $$27, $$29));
                        $$19.addLast($$24);
                        continue;
                    }
                    if ($$27.i($$12, $$24) || $$27.r($$12, $$24)) {
                        $$16.add(new b($$25, $$27, null));
                        $$19.addLast($$24);
                        continue;
                    }
                    $$18.add(new b($$25, $$27, null));
                    $$19.addFirst($$24);
                }
            }
        }
        if ($$5 == e.b) {
            for (jd $$30 : $$19) {
                dqh $$31 = $$12.c_($$30);
                bqi.a_($$31);
                $$12.a($$30, dga.hW.o(), 2);
            }
            for (jd $$32 : $$19) {
                $$12.a($$32, dga.a.o(), 3);
            }
        }
        ArrayList $$33 = Lists.newArrayList();
        $$33.addAll($$16);
        $$33.addAll($$17);
        $$33.addAll($$18);
        List $$34 = Lists.reverse((List)$$33);
        for (Iterator $$35 : $$34) {
            dqh $$36 = $$13.c_(((b)((Object)$$35)).a);
            bqi.a_($$36);
            $$13.a(((b)((Object)$$35)).a, dga.hW.o(), 2);
        }
        int $$37 = 0;
        for (b $$38 : $$33) {
            if (!$$13.a($$38.a, $$38.b, 2)) continue;
            ++$$37;
        }
        for (b $$39 : $$17) {
            dqh $$40 = $$13.c_($$39.a);
            if ($$39.c != null && $$40 != null) {
                $$40.d($$39.c.a, $$13.H_());
                $$40.a($$39.c.b);
                $$40.e();
            }
            $$13.a($$39.a, $$39.b, 2);
        }
        for (b $$41 : $$34) {
            $$13.b($$41.a, $$41.b.b());
        }
        $$13.m().a($$12.m(), $$8, $$20);
        if ($$37 == 0) {
            throw d.create();
        }
        int $$42 = $$37;
        $$0.a(() -> wz.a("commands.clone.success", $$42), true);
        return $$37;
    }

    @FunctionalInterface
    static interface c<T, R> {
        public R apply(T var1) throws CommandSyntaxException;
    }

    record d(aqu a, jd b) {
        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{d.class, "dimension;position", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{d.class, "dimension;position", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{d.class, "dimension;position", "a", "b"}, this, $$0);
        }
    }

    static final class e
    extends Enum<e> {
        public static final /* enum */ e a = new e(true);
        public static final /* enum */ e b = new e(true);
        public static final /* enum */ e c = new e(false);
        private final boolean d;
        private static final /* synthetic */ e[] e;

        public static e[] values() {
            return (e[])e.clone();
        }

        public static e valueOf(String $$0) {
            return Enum.valueOf(e.class, $$0);
        }

        private e(boolean $$0) {
            this.d = $$0;
        }

        public boolean a() {
            return this.d;
        }

        private static /* synthetic */ e[] b() {
            return new e[]{a, b, c};
        }

        static {
            e = amg$e.b();
        }
    }

    static final class a
    extends Record {
        final ub a;
        final km b;

        a(ub $$0, km $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "tag;components", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "tag;components", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "tag;components", "a", "b"}, this, $$0);
        }

        public ub a() {
            return this.a;
        }

        public km b() {
            return this.b;
        }
    }

    static final class b
    extends Record {
        final jd a;
        final dtc b;
        @Nullable
        final a c;

        b(jd $$0, dtc $$1, @Nullable a $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "pos;state;blockEntityInfo", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "pos;state;blockEntityInfo", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "pos;state;blockEntityInfo", "a", "b", "c"}, this, $$0);
        }

        public jd a() {
            return this.a;
        }

        public dtc b() {
            return this.b;
        }

        @Nullable
        public a c() {
            return this.c;
        }
    }
}

