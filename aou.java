/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.SimpleCommandExceptionType
 *  com.mojang.brigadier.tree.CommandNode
 *  com.mojang.brigadier.tree.LiteralCommandNode
 *  javax.annotation.Nullable
 */
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.Message;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Locale;
import java.util.Set;
import javax.annotation.Nullable;

public class aou {
    private static final SimpleCommandExceptionType a = new SimpleCommandExceptionType((Message)wz.c("commands.teleport.invalidPosition"));

    public static void a(CommandDispatcher<et> $$02) {
        LiteralCommandNode $$1 = $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("teleport").requires($$0 -> $$0.c(2))).then(eu.a("location", gw.a()).executes($$0 -> aou.a((et)$$0.getSource(), Collections.singleton(((et)$$0.getSource()).g()), ((et)$$0.getSource()).e(), gw.b((CommandContext<et>)$$0, "location"), gy.d(), null)))).then(eu.a("destination", fg.a()).executes($$0 -> aou.a((et)$$0.getSource(), Collections.singleton(((et)$$0.getSource()).g()), fg.a((CommandContext<et>)$$0, "destination"))))).then(((RequiredArgumentBuilder)eu.a("targets", fg.b()).then(((RequiredArgumentBuilder)((RequiredArgumentBuilder)eu.a("location", gw.a()).executes($$0 -> aou.a((et)$$0.getSource(), fg.b((CommandContext<et>)$$0, "targets"), ((et)$$0.getSource()).e(), gw.b((CommandContext<et>)$$0, "location"), null, null))).then(eu.a("rotation", gt.a()).executes($$0 -> aou.a((et)$$0.getSource(), fg.b((CommandContext<et>)$$0, "targets"), ((et)$$0.getSource()).e(), gw.b((CommandContext<et>)$$0, "location"), gt.a((CommandContext<et>)$$0, "rotation"), null)))).then(((LiteralArgumentBuilder)eu.a("facing").then(eu.a("entity").then(((RequiredArgumentBuilder)eu.a("facingEntity", fg.a()).executes($$0 -> aou.a((et)$$0.getSource(), fg.b((CommandContext<et>)$$0, "targets"), ((et)$$0.getSource()).e(), gw.b((CommandContext<et>)$$0, "location"), null, new b(fg.a((CommandContext<et>)$$0, "facingEntity"), ff.a.a)))).then(eu.a("facingAnchor", ff.a()).executes($$0 -> aou.a((et)$$0.getSource(), fg.b((CommandContext<et>)$$0, "targets"), ((et)$$0.getSource()).e(), gw.b((CommandContext<et>)$$0, "location"), null, new b(fg.a((CommandContext<et>)$$0, "facingEntity"), ff.a((CommandContext<et>)$$0, "facingAnchor")))))))).then(eu.a("facingLocation", gw.a()).executes($$0 -> aou.a((et)$$0.getSource(), fg.b((CommandContext<et>)$$0, "targets"), ((et)$$0.getSource()).e(), gw.b((CommandContext<et>)$$0, "location"), null, new c(gw.a((CommandContext<et>)$$0, "facingLocation")))))))).then(eu.a("destination", fg.a()).executes($$0 -> aou.a((et)$$0.getSource(), fg.b((CommandContext<et>)$$0, "targets"), fg.a((CommandContext<et>)$$0, "destination"))))));
        $$02.register((LiteralArgumentBuilder)((LiteralArgumentBuilder)eu.a("tp").requires($$0 -> $$0.c(2))).redirect((CommandNode)$$1));
    }

    private static int a(et $$0, Collection<? extends bsr> $$1, bsr $$2) throws CommandSyntaxException {
        for (bsr bsr2 : $$1) {
            aou.a($$0, bsr2, (aqu)$$2.dO(), $$2.dt(), $$2.dv(), $$2.dz(), EnumSet.noneOf(buc.class), $$2.dE(), $$2.dG(), null);
        }
        if ($$1.size() == 1) {
            $$0.a(() -> wz.a("commands.teleport.success.entity.single", ((bsr)$$2.iterator().next()).S_(), $$2.S_()), true);
        } else {
            $$0.a(() -> wz.a("commands.teleport.success.entity.multiple", $$2.size(), $$2.S_()), true);
        }
        return $$1.size();
    }

    private static int a(et $$0, Collection<? extends bsr> $$1, aqu $$2, gr $$3, @Nullable gr $$4, @Nullable a $$5) throws CommandSyntaxException {
        exc $$6 = $$3.a($$0);
        exb $$7 = $$4 == null ? null : $$4.b($$0);
        EnumSet<buc> $$8 = EnumSet.noneOf(buc.class);
        if ($$3.a()) {
            $$8.add(buc.a);
        }
        if ($$3.b()) {
            $$8.add(buc.b);
        }
        if ($$3.c()) {
            $$8.add(buc.c);
        }
        if ($$4 == null) {
            $$8.add(buc.e);
            $$8.add(buc.d);
        } else {
            if ($$4.a()) {
                $$8.add(buc.e);
            }
            if ($$4.b()) {
                $$8.add(buc.d);
            }
        }
        for (bsr bsr2 : $$1) {
            if ($$4 == null) {
                aou.a($$0, bsr2, $$2, $$6.c, $$6.d, $$6.e, $$8, bsr2.dE(), bsr2.dG(), $$5);
                continue;
            }
            aou.a($$0, bsr2, $$2, $$6.c, $$6.d, $$6.e, $$8, $$7.j, $$7.i, $$5);
        }
        if ($$1.size() == 1) {
            $$0.a(() -> wz.a("commands.teleport.success.location.single", ((bsr)$$6.iterator().next()).S_(), aou.a($$1.c), aou.a($$1.d), aou.a($$1.e)), true);
        } else {
            $$0.a(() -> wz.a("commands.teleport.success.location.multiple", $$6.size(), aou.a($$1.c), aou.a($$1.d), aou.a($$1.e)), true);
        }
        return $$1.size();
    }

    private static String a(double $$0) {
        return String.format(Locale.ROOT, "%f", $$0);
    }

    private static void a(et $$0, bsr $$1, aqu $$2, double $$3, double $$4, double $$5, Set<buc> $$6, float $$7, float $$8, @Nullable a $$9) throws CommandSyntaxException {
        btn $$13;
        float $$12;
        jd $$10 = jd.a($$3, $$4, $$5);
        if (!dcw.l($$10)) {
            throw a.create();
        }
        float $$11 = ayo.g($$7);
        if (!$$1.a($$2, $$3, $$4, $$5, $$6, $$11, $$12 = ayo.g($$8))) {
            return;
        }
        if ($$9 != null) {
            $$9.perform($$0, $$1);
        }
        if (!($$1 instanceof btn) || !($$13 = (btn)$$1).fA()) {
            $$1.i($$1.dr().d(1.0, 0.0, 1.0));
            $$1.d(true);
        }
        if ($$1 instanceof btw) {
            btw $$14 = (btw)$$1;
            $$14.N().n();
        }
    }

    @FunctionalInterface
    static interface a {
        public void perform(et var1, bsr var2);
    }

    record c(exc a) implements a
    {
        @Override
        public void perform(et $$0, bsr $$1) {
            $$1.a($$0.m(), this.a);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "position", "a"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "position", "a"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "position", "a"}, this, $$0);
        }
    }

    record b(bsr a, ff.a b) implements a
    {
        @Override
        public void perform(et $$0, bsr $$1) {
            if ($$1 instanceof aqv) {
                aqv $$2 = (aqv)$$1;
                $$2.a($$0.m(), this.a, this.b);
            } else {
                $$1.a($$0.m(), this.b.a(this.a));
            }
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "entity;anchor", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "entity;anchor", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "entity;anchor", "a", "b"}, this, $$0);
        }
    }
}

