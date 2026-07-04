/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.mojang.serialization.MapCodec;
import java.util.HashSet;
import java.util.Map;
import javax.annotation.Nullable;

public class dmb
extends dfy {
    public static final MapCodec<dmb> a = dmb.b(dmb::new);
    public static final dua<duh> b = dts.ab;
    public static final dua<duh> c = dts.aa;
    public static final dua<duh> d = dts.ac;
    public static final dua<duh> e = dts.ad;
    public static final duc f = dts.aT;
    public static final Map<ji, dua<duh>> g = Maps.newEnumMap((Map)ImmutableMap.of((Object)ji.c, b, (Object)ji.f, c, (Object)ji.d, d, (Object)ji.e, e));
    protected static final int h = 1;
    protected static final int i = 3;
    protected static final int j = 13;
    protected static final int k = 3;
    protected static final int l = 13;
    private static final exv m = dfy.a(3.0, 0.0, 3.0, 13.0, 1.0, 13.0);
    private static final Map<ji, exv> n = Maps.newEnumMap((Map)ImmutableMap.of((Object)ji.c, (Object)dfy.a(3.0, 0.0, 0.0, 13.0, 1.0, 13.0), (Object)ji.d, (Object)dfy.a(3.0, 0.0, 3.0, 13.0, 1.0, 16.0), (Object)ji.f, (Object)dfy.a(3.0, 0.0, 3.0, 16.0, 1.0, 13.0), (Object)ji.e, (Object)dfy.a(0.0, 0.0, 3.0, 13.0, 1.0, 13.0)));
    private static final Map<ji, exv> o = Maps.newEnumMap((Map)ImmutableMap.of((Object)ji.c, (Object)exs.a(n.get(ji.c), dfy.a(3.0, 0.0, 0.0, 13.0, 16.0, 1.0)), (Object)ji.d, (Object)exs.a(n.get(ji.d), dfy.a(3.0, 0.0, 15.0, 13.0, 16.0, 16.0)), (Object)ji.f, (Object)exs.a(n.get(ji.f), dfy.a(15.0, 0.0, 3.0, 16.0, 16.0, 13.0)), (Object)ji.e, (Object)exs.a(n.get(ji.e), dfy.a(0.0, 0.0, 3.0, 1.0, 16.0, 13.0))));
    private static final Map<dtc, exv> F = Maps.newHashMap();
    private static final exc[] G = ad.a(new exc[16], (? super T $$0) -> {
        for (int $$1 = 0; $$1 <= 15; ++$$1) {
            float $$2;
            float $$3 = $$2 * 0.6f + (($$2 = (float)$$1 / 15.0f) > 0.0f ? 0.4f : 0.3f);
            float $$4 = ayo.a($$2 * $$2 * 0.7f - 0.5f, 0.0f, 1.0f);
            float $$5 = ayo.a($$2 * $$2 * 0.6f - 0.7f, 0.0f, 1.0f);
            $$0[$$1] = new exc($$3, $$4, $$5);
        }
    });
    private static final float H = 0.2f;
    private final dtc I;
    private boolean J = true;

    public MapCodec<dmb> a() {
        return a;
    }

    public dmb(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)((dtc)((dtc)((dtc)((dtc)this.E.b()).a(b, duh.c)).a(c, duh.c)).a(d, duh.c)).a(e, duh.c)).a(f, 0));
        this.I = (dtc)((dtc)((dtc)((dtc)this.o().a(b, duh.b)).a(c, duh.b)).a(d, duh.b)).a(e, duh.b);
        for (dtc $$1 : this.l().a()) {
            if ($$1.c(f) != 0) continue;
            F.put($$1, this.n($$1));
        }
    }

    private exv n(dtc $$0) {
        exv $$1 = m;
        for (ji $$2 : ji.c.a) {
            duh $$3 = (duh)$$0.c(g.get($$2));
            if ($$3 == duh.b) {
                $$1 = exs.a($$1, n.get($$2));
                continue;
            }
            if ($$3 != duh.a) continue;
            $$1 = exs.a($$1, o.get($$2));
        }
        return $$1;
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return F.get($$0.a(f, 0));
    }

    @Override
    public dtc a(cyd $$0) {
        return this.a((dcc)$$0.q(), this.I, $$0.a());
    }

    private dtc a(dcc $$0, dtc $$1, jd $$2) {
        boolean $$9;
        boolean $$3 = dmb.p($$1);
        $$1 = this.b($$0, (dtc)this.o().a(f, $$1.c(f)), $$2);
        if ($$3 && dmb.p($$1)) {
            return $$1;
        }
        boolean $$4 = $$1.c(b).a();
        boolean $$5 = $$1.c(d).a();
        boolean $$6 = $$1.c(c).a();
        boolean $$7 = $$1.c(e).a();
        boolean $$8 = !$$4 && !$$5;
        boolean bl2 = $$9 = !$$6 && !$$7;
        if (!$$7 && $$8) {
            $$1 = (dtc)$$1.a(e, duh.b);
        }
        if (!$$6 && $$8) {
            $$1 = (dtc)$$1.a(c, duh.b);
        }
        if (!$$4 && $$9) {
            $$1 = (dtc)$$1.a(b, duh.b);
        }
        if (!$$5 && $$9) {
            $$1 = (dtc)$$1.a(d, duh.b);
        }
        return $$1;
    }

    private dtc b(dcc $$0, dtc $$1, jd $$2) {
        boolean $$3 = !$$0.a_($$2.d()).g($$0, $$2);
        for (ji $$4 : ji.c.a) {
            if (((duh)$$1.c(g.get($$4))).a()) continue;
            duh $$5 = this.a($$0, $$2, $$4, $$3);
            $$1 = (dtc)$$1.a(g.get($$4), $$5);
        }
        return $$1;
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$1 == ji.a) {
            if (!this.a((dcc)$$3, $$5, $$2)) {
                return dga.a.o();
            }
            return $$0;
        }
        if ($$1 == ji.b) {
            return this.a((dcc)$$3, $$0, $$4);
        }
        duh $$6 = this.a((dcc)$$3, $$4, $$1);
        if ($$6.a() == ((duh)$$0.c(g.get($$1))).a() && !dmb.o($$0)) {
            return (dtc)$$0.a(g.get($$1), $$6);
        }
        return this.a((dcc)$$3, (dtc)((dtc)this.I.a(f, $$0.c(f))).a(g.get($$1), $$6), $$4);
    }

    private static boolean o(dtc $$0) {
        return $$0.c(b).a() && $$0.c(d).a() && $$0.c(c).a() && $$0.c(e).a();
    }

    private static boolean p(dtc $$0) {
        return !$$0.c(b).a() && !$$0.c(d).a() && !$$0.c(c).a() && !$$0.c(e).a();
    }

    @Override
    protected void a(dtc $$0, dcx $$1, jd $$2, int $$3, int $$4) {
        jd.a $$5 = new jd.a();
        for (ji $$6 : ji.c.a) {
            duh $$7 = (duh)$$0.c(g.get($$6));
            if ($$7 == duh.c || $$1.a_($$5.a((kh)$$2, $$6)).a(this)) continue;
            $$5.c(ji.a);
            dtc $$8 = $$1.a_($$5);
            if ($$8.a(this)) {
                jd $$9 = $$5.a($$6.g());
                $$1.a($$6.g(), $$1.a_($$9), $$5, $$9, $$3, $$4);
            }
            $$5.a((kh)$$2, $$6).c(ji.b);
            dtc $$10 = $$1.a_($$5);
            if (!$$10.a(this)) continue;
            jd $$11 = $$5.a($$6.g());
            $$1.a($$6.g(), $$1.a_($$11), $$5, $$11, $$3, $$4);
        }
    }

    private duh a(dcc $$0, jd $$1, ji $$2) {
        return this.a($$0, $$1, $$2, !$$0.a_($$1.d()).g($$0, $$1));
    }

    private duh a(dcc $$0, jd $$1, ji $$2, boolean $$3) {
        jd $$4 = $$1.a($$2);
        dtc $$5 = $$0.a_($$4);
        if ($$3) {
            boolean $$6;
            boolean bl2 = $$6 = $$5.b() instanceof dom || this.a($$0, $$4, $$5);
            if ($$6 && dmb.m($$0.a_($$4.d()))) {
                if ($$5.d($$0, $$4, $$2.g())) {
                    return duh.a;
                }
                return duh.b;
            }
        }
        if (dmb.a($$5, $$2) || !$$5.g($$0, $$4) && dmb.m($$0.a_($$4.e()))) {
            return duh.b;
        }
        return duh.c;
    }

    @Override
    protected boolean a(dtc $$0, dcz $$1, jd $$2) {
        jd $$3 = $$2.e();
        dtc $$4 = $$1.a_($$3);
        return this.a((dcc)$$1, $$3, $$4);
    }

    private boolean a(dcc $$0, jd $$1, dtc $$2) {
        return $$2.d($$0, $$1, ji.b) || $$2.a(dga.hc);
    }

    private void a(dcw $$0, jd $$1, dtc $$2) {
        int $$3 = this.a($$0, $$1);
        if ($$2.c(f) != $$3) {
            if ($$0.a_($$1) == $$2) {
                $$0.a($$1, (dtc)$$2.a(f, $$3), 2);
            }
            HashSet $$4 = Sets.newHashSet();
            $$4.add($$1);
            for (ji $$5 : ji.values()) {
                $$4.add($$1.a($$5));
            }
            for (jd $$6 : $$4) {
                $$0.a($$6, this);
            }
        }
    }

    private int a(dcw $$0, jd $$1) {
        this.J = false;
        int $$2 = $$0.D($$1);
        this.J = true;
        int $$3 = 0;
        if ($$2 < 15) {
            for (ji $$4 : ji.c.a) {
                jd $$5 = $$1.a($$4);
                dtc $$6 = $$0.a_($$5);
                $$3 = Math.max($$3, this.q($$6));
                jd $$7 = $$1.d();
                if ($$6.g($$0, $$5) && !$$0.a_($$7).g($$0, $$7)) {
                    $$3 = Math.max($$3, this.q($$0.a_($$5.d())));
                    continue;
                }
                if ($$6.g($$0, $$5)) continue;
                $$3 = Math.max($$3, this.q($$0.a_($$5.e())));
            }
        }
        return Math.max($$2, $$3 - 1);
    }

    private int q(dtc $$0) {
        return $$0.a(this) ? $$0.c(f) : 0;
    }

    private void b(dcw $$0, jd $$1) {
        if (!$$0.a_($$1).a(this)) {
            return;
        }
        $$0.a($$1, this);
        for (ji $$2 : ji.values()) {
            $$0.a($$1.a($$2), this);
        }
    }

    @Override
    protected void b(dtc $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
        if ($$3.a($$0.b()) || $$1.B) {
            return;
        }
        this.a($$1, $$2, $$0);
        for (ji $$5 : ji.c.b) {
            $$1.a($$2.a($$5), this);
        }
        this.c($$1, $$2);
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
        if ($$4 || $$0.a($$3.b())) {
            return;
        }
        super.a($$0, $$1, $$2, $$3, $$4);
        if ($$1.B) {
            return;
        }
        for (ji $$5 : ji.values()) {
            $$1.a($$2.a($$5), this);
        }
        this.a($$1, $$2, $$0);
        this.c($$1, $$2);
    }

    private void c(dcw $$0, jd $$1) {
        for (ji $$2 : ji.c.a) {
            this.b($$0, $$1.a($$2));
        }
        for (ji $$3 : ji.c.a) {
            jd $$4 = $$1.a($$3);
            if ($$0.a_($$4).g($$0, $$4)) {
                this.b($$0, $$4.d());
                continue;
            }
            this.b($$0, $$4.e());
        }
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dfy $$3, jd $$4, boolean $$5) {
        if ($$1.B) {
            return;
        }
        if ($$0.a((dcz)$$1, $$2)) {
            this.a($$1, $$2, $$0);
        } else {
            dmb.c($$0, $$1, $$2);
            $$1.a($$2, false);
        }
    }

    @Override
    protected int b(dtc $$0, dcc $$1, jd $$2, ji $$3) {
        if (!this.J) {
            return 0;
        }
        return $$0.b($$1, $$2, $$3);
    }

    @Override
    protected int a(dtc $$0, dcc $$1, jd $$2, ji $$3) {
        if (!this.J || $$3 == ji.a) {
            return 0;
        }
        int $$4 = $$0.c(f);
        if ($$4 == 0) {
            return 0;
        }
        if ($$3 == ji.b || ((duh)this.a($$1, $$0, $$2).c(g.get($$3.g()))).a()) {
            return $$4;
        }
        return 0;
    }

    protected static boolean m(dtc $$0) {
        return dmb.a($$0, null);
    }

    protected static boolean a(dtc $$0, @Nullable ji $$1) {
        if ($$0.a(dga.cw)) {
            return true;
        }
        if ($$0.a(dga.eh)) {
            ji $$2 = $$0.c(dmg.aE);
            return $$2 == $$1 || $$2.g() == $$1;
        }
        if ($$0.a(dga.kO)) {
            return $$1 == $$0.c(dlj.a);
        }
        return $$0.m() && $$1 != null;
    }

    @Override
    protected boolean e_(dtc $$0) {
        return this.J;
    }

    public static int b(int $$0) {
        exc $$1 = G[$$0];
        return ayo.f((float)$$1.a(), (float)$$1.b(), (float)$$1.c());
    }

    private void a(dcw $$0, ayw $$1, jd $$2, exc $$3, ji $$4, ji $$5, float $$6, float $$7) {
        float $$8 = $$7 - $$6;
        if ($$1.i() >= 0.2f * $$8) {
            return;
        }
        float $$9 = 0.4375f;
        float $$10 = $$6 + $$8 * $$1.i();
        double $$11 = 0.5 + (double)(0.4375f * (float)$$4.j()) + (double)($$10 * (float)$$5.j());
        double $$12 = 0.5 + (double)(0.4375f * (float)$$4.k()) + (double)($$10 * (float)$$5.k());
        double $$13 = 0.5 + (double)(0.4375f * (float)$$4.l()) + (double)($$10 * (float)$$5.l());
        $$0.a(new lh($$3.j(), 1.0f), (double)$$2.u() + $$11, (double)$$2.v() + $$12, (double)$$2.w() + $$13, 0.0, 0.0, 0.0);
    }

    @Override
    public void a(dtc $$0, dcw $$1, jd $$2, ayw $$3) {
        int $$4 = $$0.c(f);
        if ($$4 == 0) {
            return;
        }
        block4: for (ji $$5 : ji.c.a) {
            duh $$6 = (duh)$$0.c(g.get($$5));
            switch ($$6) {
                case a: {
                    this.a($$1, $$3, $$2, G[$$4], $$5, ji.b, -0.5f, 0.5f);
                }
                case b: {
                    this.a($$1, $$3, $$2, G[$$4], ji.a, $$5, 0.0f, 0.5f);
                    continue block4;
                }
            }
            this.a($$1, $$3, $$2, G[$$4], ji.a, $$5, 0.0f, 0.3f);
        }
    }

    @Override
    protected dtc a(dtc $$0, dmm $$1) {
        switch ($$1) {
            case c: {
                return (dtc)((dtc)((dtc)((dtc)$$0.a(b, $$0.c(d))).a(c, $$0.c(e))).a(d, $$0.c(b))).a(e, $$0.c(c));
            }
            case d: {
                return (dtc)((dtc)((dtc)((dtc)$$0.a(b, $$0.c(c))).a(c, $$0.c(d))).a(d, $$0.c(e))).a(e, $$0.c(b));
            }
            case b: {
                return (dtc)((dtc)((dtc)((dtc)$$0.a(b, $$0.c(e))).a(c, $$0.c(b))).a(d, $$0.c(c))).a(e, $$0.c(d));
            }
        }
        return $$0;
    }

    @Override
    protected dtc a(dtc $$0, dkv $$1) {
        switch ($$1) {
            case b: {
                return (dtc)((dtc)$$0.a(b, $$0.c(d))).a(d, $$0.c(b));
            }
            case c: {
                return (dtc)((dtc)$$0.a(c, $$0.c(e))).a(e, $$0.c(c));
            }
        }
        return super.a($$0, $$1);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(b, c, d, e, f);
    }

    @Override
    protected bqr a(dtc $$0, dcw $$1, jd $$2, cmx $$3, ewy $$4) {
        if (!$$3.fZ().e) {
            return bqr.e;
        }
        if (dmb.o($$0) || dmb.p($$0)) {
            dtc $$5 = dmb.o($$0) ? this.o() : this.I;
            $$5 = (dtc)$$5.a(f, $$0.c(f));
            if (($$5 = this.a((dcc)$$1, $$5, $$2)) != $$0) {
                $$1.a($$2, $$5, 3);
                this.a($$1, $$2, $$0, $$5);
                return bqr.a;
            }
        }
        return bqr.e;
    }

    private void a(dcw $$0, jd $$1, dtc $$2, dtc $$3) {
        for (ji $$4 : ji.c.a) {
            jd $$5 = $$1.a($$4);
            if (((duh)$$2.c(g.get($$4))).a() == ((duh)$$3.c(g.get($$4))).a() || !$$0.a_($$5).g($$0, $$5)) continue;
            $$0.a($$5, $$3.b(), $$4.g());
        }
    }
}

