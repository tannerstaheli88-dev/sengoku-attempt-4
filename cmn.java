/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableSet;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.function.Predicate;
import javax.annotation.Nullable;

public final class cmn
extends Record {
    private final String q;
    private final Predicate<jm<cev>> r;
    private final Predicate<jm<cev>> s;
    private final ImmutableSet<cul> t;
    private final ImmutableSet<dfy> u;
    @Nullable
    private final avo v;
    public static final Predicate<jm<cev>> a = $$0 -> $$0.a(awp.a);
    public static final cmn b = cmn.a("none", cev.a, a, null);
    public static final cmn c = cmn.a("armorer", cew.a, avp.AZ);
    public static final cmn d = cmn.a("butcher", cew.b, avp.Ba);
    public static final cmn e = cmn.a("cartographer", cew.c, avp.Bb);
    public static final cmn f = cmn.a("cleric", cew.d, avp.Bc);
    public static final cmn g = cmn.a("farmer", cew.e, (ImmutableSet<cul>)ImmutableSet.of((Object)cut.pw, (Object)cut.pv, (Object)cut.vl, (Object)cut.ry), (ImmutableSet<dfy>)ImmutableSet.of((Object)dga.cC), avp.Bd);
    public static final cmn h = cmn.a("fisherman", cew.f, avp.Be);
    public static final cmn i = cmn.a("fletcher", cew.g, avp.Bf);
    public static final cmn j = cmn.a("leatherworker", cew.h, avp.Bg);
    public static final cmn k = cmn.a("librarian", cew.i, avp.Bh);
    public static final cmn l = cmn.a("mason", cew.j, avp.Bi);
    public static final cmn m = cmn.a("nitwit", cev.a, cev.a, null);
    public static final cmn n = cmn.a("shepherd", cew.k, avp.Bj);
    public static final cmn o = cmn.a("toolsmith", cew.l, avp.Bk);
    public static final cmn p = cmn.a("weaponsmith", cew.m, avp.Bl);

    public cmn(String $$0, Predicate<jm<cev>> $$1, Predicate<jm<cev>> $$2, ImmutableSet<cul> $$3, ImmutableSet<dfy> $$4, @Nullable avo $$5) {
        this.q = $$0;
        this.r = $$1;
        this.s = $$2;
        this.t = $$3;
        this.u = $$4;
        this.v = $$5;
    }

    @Override
    public String toString() {
        return this.q;
    }

    private static cmn a(String $$0, akq<cev> $$12, @Nullable avo $$2) {
        return cmn.a($$0, $$1 -> $$1.a($$12), $$1 -> $$1.a($$12), $$2);
    }

    private static cmn a(String $$0, Predicate<jm<cev>> $$1, Predicate<jm<cev>> $$2, @Nullable avo $$3) {
        return cmn.a($$0, $$1, $$2, (ImmutableSet<cul>)ImmutableSet.of(), (ImmutableSet<dfy>)ImmutableSet.of(), $$3);
    }

    private static cmn a(String $$0, akq<cev> $$12, ImmutableSet<cul> $$2, ImmutableSet<dfy> $$3, @Nullable avo $$4) {
        return cmn.a($$0, $$1 -> $$1.a($$12), $$1 -> $$1.a($$12), $$2, $$3, $$4);
    }

    private static cmn a(String $$0, Predicate<jm<cev>> $$1, Predicate<jm<cev>> $$2, ImmutableSet<cul> $$3, ImmutableSet<dfy> $$4, @Nullable avo $$5) {
        return jz.a(lt.x, akr.b($$0), new cmn($$0, $$1, $$2, $$3, $$4, $$5));
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cmn.class, "name;heldJobSite;acquirableJobSite;requestedItems;secondaryPoi;workSound", "q", "r", "s", "t", "u", "v"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cmn.class, "name;heldJobSite;acquirableJobSite;requestedItems;secondaryPoi;workSound", "q", "r", "s", "t", "u", "v"}, this, $$0);
    }

    public String a() {
        return this.q;
    }

    public Predicate<jm<cev>> b() {
        return this.r;
    }

    public Predicate<jm<cev>> c() {
        return this.s;
    }

    public ImmutableSet<cul> d() {
        return this.t;
    }

    public ImmutableSet<dfy> e() {
        return this.u;
    }

    @Nullable
    public avo f() {
        return this.v;
    }
}

