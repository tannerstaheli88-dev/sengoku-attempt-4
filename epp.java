/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.longs.Long2ObjectMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 *  javax.annotation.Nullable
 */
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.List;
import javax.annotation.Nullable;

public class epp
extends eqa {
    private final Long2ObjectMap<epv> l = new Long2ObjectOpenHashMap();
    private static final float m = 1.0f;
    private static final float n = 1.1f;
    private static final int o = 10;

    @Override
    public void a(ddj $$0, btp $$1) {
        super.a($$0, $$1);
        this.l.clear();
        $$1.E();
    }

    @Override
    public void b() {
        this.b.F();
        this.l.clear();
        super.b();
    }

    @Override
    public epq a() {
        jd $$4;
        int $$3;
        if (this.f() && this.b.bf()) {
            int $$0 = this.b.du();
            jd.a $$1 = new jd.a(this.b.dt(), (double)$$0, this.b.dz());
            dtc $$2 = this.a.a($$1);
            while ($$2.a(dga.G)) {
                $$1.b(this.b.dt(), (double)(++$$0), this.b.dz());
                $$2 = this.a.a($$1);
            }
        } else {
            $$3 = ayo.a(this.b.dv() + 0.5);
        }
        if (!this.a($$4 = jd.a(this.b.dt(), (double)$$3, this.b.dz()))) {
            for (jd $$5 : this.a(this.b)) {
                if (!this.a($$5)) continue;
                return super.c($$5);
            }
        }
        return super.c($$4);
    }

    @Override
    protected boolean a(jd $$0) {
        epv $$1 = this.b($$0.u(), $$0.v(), $$0.w());
        return this.b.a($$1) >= 0.0f;
    }

    @Override
    public epz a(double $$0, double $$1, double $$2) {
        return this.b($$0, $$1, $$2);
    }

    @Override
    public int a(epq[] $$0, epq $$1) {
        epq $$28;
        epq $$27;
        epq $$26;
        epq $$25;
        epq $$24;
        epq $$23;
        epq $$22;
        epq $$21;
        epq $$20;
        epq $$19;
        epq $$18;
        epq $$17;
        epq $$16;
        epq $$15;
        epq $$14;
        epq $$13;
        epq $$12;
        epq $$11;
        epq $$10;
        epq $$9;
        epq $$8;
        epq $$7;
        epq $$6;
        epq $$5;
        epq $$4;
        int $$2 = 0;
        epq $$3 = this.a($$1.a, $$1.b, $$1.c + 1);
        if (this.c($$3)) {
            $$0[$$2++] = $$3;
        }
        if (this.c($$4 = this.a($$1.a - 1, $$1.b, $$1.c))) {
            $$0[$$2++] = $$4;
        }
        if (this.c($$5 = this.a($$1.a + 1, $$1.b, $$1.c))) {
            $$0[$$2++] = $$5;
        }
        if (this.c($$6 = this.a($$1.a, $$1.b, $$1.c - 1))) {
            $$0[$$2++] = $$6;
        }
        if (this.c($$7 = this.a($$1.a, $$1.b + 1, $$1.c))) {
            $$0[$$2++] = $$7;
        }
        if (this.c($$8 = this.a($$1.a, $$1.b - 1, $$1.c))) {
            $$0[$$2++] = $$8;
        }
        if (this.c($$9 = this.a($$1.a, $$1.b + 1, $$1.c + 1)) && this.b($$3) && this.b($$7)) {
            $$0[$$2++] = $$9;
        }
        if (this.c($$10 = this.a($$1.a - 1, $$1.b + 1, $$1.c)) && this.b($$4) && this.b($$7)) {
            $$0[$$2++] = $$10;
        }
        if (this.c($$11 = this.a($$1.a + 1, $$1.b + 1, $$1.c)) && this.b($$5) && this.b($$7)) {
            $$0[$$2++] = $$11;
        }
        if (this.c($$12 = this.a($$1.a, $$1.b + 1, $$1.c - 1)) && this.b($$6) && this.b($$7)) {
            $$0[$$2++] = $$12;
        }
        if (this.c($$13 = this.a($$1.a, $$1.b - 1, $$1.c + 1)) && this.b($$3) && this.b($$8)) {
            $$0[$$2++] = $$13;
        }
        if (this.c($$14 = this.a($$1.a - 1, $$1.b - 1, $$1.c)) && this.b($$4) && this.b($$8)) {
            $$0[$$2++] = $$14;
        }
        if (this.c($$15 = this.a($$1.a + 1, $$1.b - 1, $$1.c)) && this.b($$5) && this.b($$8)) {
            $$0[$$2++] = $$15;
        }
        if (this.c($$16 = this.a($$1.a, $$1.b - 1, $$1.c - 1)) && this.b($$6) && this.b($$8)) {
            $$0[$$2++] = $$16;
        }
        if (this.c($$17 = this.a($$1.a + 1, $$1.b, $$1.c - 1)) && this.b($$6) && this.b($$5)) {
            $$0[$$2++] = $$17;
        }
        if (this.c($$18 = this.a($$1.a + 1, $$1.b, $$1.c + 1)) && this.b($$3) && this.b($$5)) {
            $$0[$$2++] = $$18;
        }
        if (this.c($$19 = this.a($$1.a - 1, $$1.b, $$1.c - 1)) && this.b($$6) && this.b($$4)) {
            $$0[$$2++] = $$19;
        }
        if (this.c($$20 = this.a($$1.a - 1, $$1.b, $$1.c + 1)) && this.b($$3) && this.b($$4)) {
            $$0[$$2++] = $$20;
        }
        if (this.c($$21 = this.a($$1.a + 1, $$1.b + 1, $$1.c - 1)) && this.b($$17) && this.b($$6) && this.b($$5) && this.b($$7) && this.b($$12) && this.b($$11)) {
            $$0[$$2++] = $$21;
        }
        if (this.c($$22 = this.a($$1.a + 1, $$1.b + 1, $$1.c + 1)) && this.b($$18) && this.b($$3) && this.b($$5) && this.b($$7) && this.b($$9) && this.b($$11)) {
            $$0[$$2++] = $$22;
        }
        if (this.c($$23 = this.a($$1.a - 1, $$1.b + 1, $$1.c - 1)) && this.b($$19) && this.b($$6) && this.b($$4) && this.b($$7) && this.b($$12) && this.b($$10)) {
            $$0[$$2++] = $$23;
        }
        if (this.c($$24 = this.a($$1.a - 1, $$1.b + 1, $$1.c + 1)) && this.b($$20) && this.b($$3) && this.b($$4) && this.b($$7) && this.b($$9) && this.b($$10)) {
            $$0[$$2++] = $$24;
        }
        if (this.c($$25 = this.a($$1.a + 1, $$1.b - 1, $$1.c - 1)) && this.b($$17) && this.b($$6) && this.b($$5) && this.b($$8) && this.b($$16) && this.b($$15)) {
            $$0[$$2++] = $$25;
        }
        if (this.c($$26 = this.a($$1.a + 1, $$1.b - 1, $$1.c + 1)) && this.b($$18) && this.b($$3) && this.b($$5) && this.b($$8) && this.b($$13) && this.b($$15)) {
            $$0[$$2++] = $$26;
        }
        if (this.c($$27 = this.a($$1.a - 1, $$1.b - 1, $$1.c - 1)) && this.b($$19) && this.b($$6) && this.b($$4) && this.b($$8) && this.b($$16) && this.b($$14)) {
            $$0[$$2++] = $$27;
        }
        if (this.c($$28 = this.a($$1.a - 1, $$1.b - 1, $$1.c + 1)) && this.b($$20) && this.b($$3) && this.b($$4) && this.b($$8) && this.b($$13) && this.b($$14)) {
            $$0[$$2++] = $$28;
        }
        return $$2;
    }

    private boolean b(@Nullable epq $$0) {
        return $$0 != null && $$0.k >= 0.0f;
    }

    private boolean c(@Nullable epq $$0) {
        return $$0 != null && !$$0.i;
    }

    @Nullable
    protected epq a(int $$0, int $$1, int $$2) {
        epq $$3 = null;
        epv $$4 = this.b($$0, $$1, $$2);
        float $$5 = this.b.a($$4);
        if ($$5 >= 0.0f) {
            $$3 = this.c($$0, $$1, $$2);
            $$3.l = $$4;
            $$3.k = Math.max($$3.k, $$5);
            if ($$4 == epv.c) {
                $$3.k += 1.0f;
            }
        }
        return $$3;
    }

    @Override
    protected epv b(int $$0, int $$1, int $$2) {
        return (epv)((Object)this.l.computeIfAbsent(jd.a($$0, $$1, $$2), $$3 -> this.a(this.a, $$0, $$1, $$2, this.b)));
    }

    @Override
    public epv a(epx $$0, int $$1, int $$2, int $$3) {
        epv $$4 = $$0.a($$1, $$2, $$3);
        if ($$4 == epv.b && $$2 >= $$0.a().I_() + 1) {
            jd $$5 = new jd($$1, $$2 - 1, $$3);
            epv $$6 = $$0.a($$5.u(), $$5.v(), $$5.w());
            if ($$6 == epv.o || $$6 == epv.i) {
                $$4 = epv.o;
            } else if ($$6 == epv.q) {
                $$4 = epv.q;
            } else if ($$6 == epv.x) {
                $$4 = epv.x;
            } else if ($$6 == epv.h) {
                if (!$$5.equals($$0.b())) {
                    $$4 = epv.h;
                }
            } else {
                epv epv2 = $$4 = $$6 == epv.c || $$6 == epv.b || $$6 == epv.j ? epv.b : epv.c;
            }
        }
        if ($$4 == epv.c || $$4 == epv.b) {
            $$4 = epp.a($$0, $$1, $$2, $$3, $$4);
        }
        return $$4;
    }

    private Iterable<jd> a(btp $$0) {
        boolean $$2;
        ewx $$1 = $$0.cK();
        boolean bl2 = $$2 = $$1.a() < 1.0;
        if (!$$2) {
            return List.of(jd.a($$1.a, (double)$$0.du(), $$1.c), jd.a($$1.a, (double)$$0.du(), $$1.f), jd.a($$1.d, (double)$$0.du(), $$1.c), jd.a($$1.d, (double)$$0.du(), $$1.f));
        }
        double $$3 = Math.max(0.0, (double)1.1f - $$1.d());
        double $$4 = Math.max(0.0, (double)1.1f - $$1.b());
        double $$5 = Math.max(0.0, (double)1.1f - $$1.c());
        ewx $$6 = $$1.c($$4, $$5, $$3);
        return jd.a($$0.dR(), 10, ayo.a($$6.a), ayo.a($$6.b), ayo.a($$6.c), ayo.a($$6.d), ayo.a($$6.e), ayo.a($$6.f));
    }
}

