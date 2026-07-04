/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  io.netty.buffer.ByteBuf
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.Lists;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class dqe
extends dqh {
    private static final Logger c = LogUtils.getLogger();
    private static final String d = "flower_pos";
    private static final String e = "bees";
    static final List<String> f = Arrays.asList("Air", "ArmorDropChances", "ArmorItems", "Brain", "CanPickUpLoot", "DeathTime", "FallDistance", "FallFlying", "Fire", "HandDropChances", "HandItems", "HurtByTimestamp", "HurtTime", "LeftHanded", "Motion", "NoGravity", "OnGround", "PortalCooldown", "Pos", "Rotation", "SleepingX", "SleepingY", "SleepingZ", "CannotEnterHiveTicks", "TicksSincePollination", "CropsGrownSincePollination", "hive_pos", "Passengers", "leash", "UUID");
    public static final int a = 3;
    private static final int g = 400;
    private static final int h = 2400;
    public static final int b = 600;
    private final List<a> i = Lists.newArrayList();
    @Nullable
    private jd j;

    public dqe(jd $$0, dtc $$1) {
        super(dqj.H, $$0, $$1);
    }

    @Override
    public void e() {
        if (this.b()) {
            this.a(null, this.n.a_(this.aD_()), dqe$b.c);
        }
        super.e();
    }

    public boolean b() {
        if (this.n == null) {
            return false;
        }
        for (jd $$0 : jd.c(this.o.b(-1, -1, -1), this.o.b(1, 1, 1))) {
            if (!(this.n.a_($$0).b() instanceof diy)) continue;
            return true;
        }
        return false;
    }

    public boolean c() {
        return this.i.isEmpty();
    }

    public boolean d() {
        return this.i.size() == 3;
    }

    public void a(@Nullable cmx $$0, dtc $$1, b $$2) {
        List<bsr> $$3 = this.a($$1, $$2);
        if ($$0 != null) {
            for (bsr $$4 : $$3) {
                if (!($$4 instanceof cff)) continue;
                cff $$5 = (cff)$$4;
                if (!($$0.dm().g($$4.dm()) <= 16.0)) continue;
                if (!this.j()) {
                    $$5.h($$0);
                    continue;
                }
                $$5.t(400);
            }
        }
    }

    private List<bsr> a(dtc $$0, b $$1) {
        ArrayList $$2 = Lists.newArrayList();
        this.i.removeIf($$3 -> dqe.a(this.n, this.o, $$0, $$3.b(), $$2, $$1, this.j));
        if (!$$2.isEmpty()) {
            super.e();
        }
        return $$2;
    }

    @azt
    public int f() {
        return this.i.size();
    }

    public static int a(dtc $$0) {
        return $$0.c(dfs.c);
    }

    @azt
    public boolean j() {
        return dgm.a(this.n, this.aD_());
    }

    public void a(bsr $$0) {
        if (this.i.size() >= 3) {
            return;
        }
        $$0.ad();
        $$0.bI();
        this.a(dqe$c.a($$0));
        if (this.n != null) {
            cff $$1;
            if ($$0 instanceof cff && ($$1 = (cff)$$0).t() && (!this.k() || this.n.z.h())) {
                this.j = $$1.s();
            }
            jd $$2 = this.aD_();
            this.n.a(null, (double)$$2.u(), (double)$$2.v(), (double)$$2.w(), avp.bV, avq.e, 1.0f, 1.0f);
            this.n.a(dxz.c, $$2, dxz.a.a($$0, this.n()));
        }
        $$0.aq();
        super.e();
    }

    public void a(c $$0) {
        this.i.add(new a($$0));
    }

    private static boolean a(dcw $$02, jd $$1, dtc $$2, c $$3, @Nullable List<bsr> $$4, b $$5, @Nullable jd $$6) {
        boolean $$9;
        if (($$02.S() || $$02.ad()) && $$5 != dqe$b.c) {
            return false;
        }
        ji $$7 = $$2.c(dfs.b);
        jd $$8 = $$1.a($$7);
        boolean bl2 = $$9 = !$$02.a_($$8).k($$02, $$8).c();
        if ($$9 && $$5 != dqe$b.c) {
            return false;
        }
        bsr $$10 = $$3.a($$02, $$1);
        if ($$10 != null) {
            if ($$10 instanceof cff) {
                cff $$11 = (cff)$$10;
                if ($$6 != null && !$$11.t() && $$02.z.i() < 0.9f) {
                    $$11.h($$6);
                }
                if ($$5 == dqe$b.a) {
                    int $$12;
                    $$11.gy();
                    if ($$2.a(awe.aH, (dtb.a $$0) -> $$0.b(dfs.c)) && ($$12 = dqe.a($$2)) < 5) {
                        int $$13;
                        int n2 = $$13 = $$02.z.a(100) == 0 ? 2 : 1;
                        if ($$12 + $$13 > 5) {
                            --$$13;
                        }
                        $$02.b($$1, (dtc)$$2.a(dfs.c, $$12 + $$13));
                    }
                }
                if ($$4 != null) {
                    $$4.add($$11);
                }
                float $$14 = $$10.dj();
                double $$15 = $$9 ? 0.0 : 0.55 + (double)($$14 / 2.0f);
                double $$16 = (double)$$1.u() + 0.5 + $$15 * (double)$$7.j();
                double $$17 = (double)$$1.v() + 0.5 - (double)($$10.dk() / 2.0f);
                double $$18 = (double)$$1.w() + 0.5 + $$15 * (double)$$7.l();
                $$10.b($$16, $$17, $$18, $$10.dE(), $$10.dG());
            }
            $$02.a(null, $$1, avp.bW, avq.e, 1.0f, 1.0f);
            $$02.a(dxz.c, $$1, dxz.a.a($$10, $$02.a_($$1)));
            return $$02.b($$10);
        }
        return false;
    }

    private boolean k() {
        return this.j != null;
    }

    private static void a(dcw $$0, jd $$1, dtc $$2, List<a> $$3, @Nullable jd $$4) {
        boolean $$5 = false;
        Iterator<a> $$6 = $$3.iterator();
        while ($$6.hasNext()) {
            b $$8;
            a $$7 = $$6.next();
            if (!$$7.a()) continue;
            b b2 = $$8 = $$7.c() ? dqe$b.a : dqe$b.b;
            if (!dqe.a($$0, $$1, $$2, $$7.b(), null, $$8, $$4)) continue;
            $$5 = true;
            $$6.remove();
        }
        if ($$5) {
            dqe.a($$0, $$1, $$2);
        }
    }

    public static void a(dcw $$0, jd $$1, dtc $$2, dqe $$3) {
        dqe.a($$0, $$1, $$2, $$3.i, $$3.j);
        if (!$$3.i.isEmpty() && $$0.E_().j() < 0.005) {
            double $$4 = (double)$$1.u() + 0.5;
            double $$5 = $$1.v();
            double $$6 = (double)$$1.w() + 0.5;
            $$0.a(null, $$4, $$5, $$6, avp.bY, avq.e, 1.0f, 1.0f);
        }
        agf.a($$0, $$1, $$2, $$3);
    }

    @Override
    protected void a(ub $$02, jo.a $$1) {
        super.a($$02, $$1);
        this.i.clear();
        if ($$02.e(e)) {
            dqe$c.b.parse((DynamicOps)up.a, (Object)$$02.c(e)).resultOrPartial($$0 -> c.error("Failed to parse bees: '{}'", $$0)).ifPresent($$0 -> $$0.forEach(this::a));
        }
        this.j = uq.a($$02, d).orElse(null);
    }

    @Override
    protected void b(ub $$0, jo.a $$1) {
        super.b($$0, $$1);
        $$0.a(e, (uy)dqe$c.b.encodeStart((DynamicOps)up.a, this.l()).getOrThrow());
        if (this.k()) {
            $$0.a(d, uq.a(this.j));
        }
    }

    @Override
    protected void a(dqh.b $$0) {
        super.a($$0);
        this.i.clear();
        List $$1 = $$0.a(kq.ad, List.of());
        $$1.forEach(this::a);
    }

    @Override
    protected void a(km.a $$0) {
        super.a($$0);
        $$0.a(kq.ad, this.l());
    }

    @Override
    public void a(ub $$0) {
        super.a($$0);
        $$0.r(e);
    }

    private List<c> l() {
        return this.i.stream().map(a::b).toList();
    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a = new b();
        public static final /* enum */ b b = new b();
        public static final /* enum */ b c = new b();
        private static final /* synthetic */ b[] d;

        public static b[] values() {
            return (b[])d.clone();
        }

        public static b valueOf(String $$0) {
            return Enum.valueOf(b.class, $$0);
        }

        private static /* synthetic */ b[] a() {
            return new b[]{a, b, c};
        }

        static {
            d = dqe$b.a();
        }
    }

    public static final class c
    extends Record {
        final cxh d;
        private final int e;
        final int f;
        public static final Codec<c> a = RecordCodecBuilder.create($$0 -> $$0.group((App)cxh.b.optionalFieldOf("entity_data", (Object)cxh.a).forGetter(c::a), (App)Codec.INT.fieldOf("ticks_in_hive").forGetter(c::b), (App)Codec.INT.fieldOf("min_ticks_in_hive").forGetter(c::c)).apply((Applicative)$$0, c::new));
        public static final Codec<List<c>> b = a.listOf();
        public static final yx<ByteBuf, c> c = yx.a(cxh.d, c::a, yv.g, c::b, yv.g, c::c, c::new);

        public c(cxh $$0, int $$1, int $$2) {
            this.d = $$0;
            this.e = $$1;
            this.f = $$2;
        }

        public static c a(bsr $$0) {
            ub $$1 = new ub();
            $$0.e($$1);
            f.forEach($$1::r);
            boolean $$2 = $$1.q("HasNectar");
            return new c(cxh.a($$1), 0, $$2 ? 2400 : 600);
        }

        public static c a(int $$0) {
            ub $$1 = new ub();
            $$1.a("id", lt.f.b(bsx.h).toString());
            return new c(cxh.a($$1), $$0, 600);
        }

        @Nullable
        public bsr a(dcw $$02, jd $$1) {
            ub $$2 = this.d.c();
            f.forEach($$2::r);
            bsr $$3 = bsx.a($$2, $$02, $$0 -> $$0);
            if ($$3 == null || !$$3.am().a(awi.e)) {
                return null;
            }
            $$3.f(true);
            if ($$3 instanceof cff) {
                cff $$4 = (cff)$$3;
                $$4.i($$1);
                dqe$c.a(this.e, $$4);
            }
            return $$3;
        }

        private static void a(int $$0, cff $$1) {
            int $$2 = $$1.g();
            if ($$2 < 0) {
                $$1.c_(Math.min(0, $$2 + $$0));
            } else if ($$2 > 0) {
                $$1.c_(Math.max(0, $$2 - $$0));
            }
            $$1.s(Math.max(0, $$1.gq() - $$0));
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "entityData;ticksInHive;minTicksInHive", "d", "e", "f"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "entityData;ticksInHive;minTicksInHive", "d", "e", "f"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "entityData;ticksInHive;minTicksInHive", "d", "e", "f"}, this, $$0);
        }

        public cxh a() {
            return this.d;
        }

        public int b() {
            return this.e;
        }

        public int c() {
            return this.f;
        }
    }

    static class a {
        private final c a;
        private int b;

        a(c $$0) {
            this.a = $$0;
            this.b = $$0.b();
        }

        public boolean a() {
            return this.b++ > this.a.f;
        }

        public c b() {
            return new c(this.a.d, this.b, this.a.f);
        }

        public boolean c() {
            return this.a.d.d().q("HasNectar");
        }
    }
}

