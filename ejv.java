/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.DynamicOps
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.ImmutableSet;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.DynamicOps;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public abstract class ejv {
    private static final Logger a = LogUtils.getLogger();
    protected static final dtc e = dga.nc.o();
    protected ejj f;
    @Nullable
    private ji b;
    private dkv c;
    private dmm d;
    protected int g;
    private final eki h;
    private static final Set<dfy> i = ImmutableSet.builder().add((Object)dga.fo).add((Object)dga.cp).add((Object)dga.cq).add((Object)dga.dU).add((Object)dga.kd).add((Object)dga.ki).add((Object)dga.kg).add((Object)dga.ke).add((Object)dga.kf).add((Object)dga.cO).add((Object)dga.eW).build();

    protected ejv(eki $$0, int $$1, ejj $$2) {
        this.h = $$0;
        this.g = $$1;
        this.f = $$2;
    }

    public ejv(eki $$02, ub $$1) {
        this($$02, $$1.h("GD"), (ejj)ejj.a.parse((DynamicOps)up.a, (Object)$$1.c("BB")).getOrThrow($$0 -> new IllegalArgumentException("Invalid boundingbox: " + $$0)));
        int $$2 = $$1.h("O");
        this.a($$2 == -1 ? null : ji.b($$2));
    }

    protected static ejj a(int $$0, int $$1, int $$2, ji $$3, int $$4, int $$5, int $$6) {
        if ($$3.o() == ji.a.c) {
            return new ejj($$0, $$1, $$2, $$0 + $$4 - 1, $$1 + $$5 - 1, $$2 + $$6 - 1);
        }
        return new ejj($$0, $$1, $$2, $$0 + $$6 - 1, $$1 + $$5 - 1, $$2 + $$4 - 1);
    }

    protected static ji a(ayw $$0) {
        return ji.c.a.a($$0);
    }

    public final ub a(ekh $$0) {
        ub $$12 = new ub();
        $$12.a("id", lt.Q.b(this.k()).toString());
        ejj.a.encodeStart((DynamicOps)up.a, (Object)this.f).resultOrPartial(arg_0 -> ((Logger)a).error(arg_0)).ifPresent($$1 -> $$12.a("BB", (uy)$$1));
        ji $$2 = this.i();
        $$12.a("O", $$2 == null ? -1 : $$2.e());
        $$12.a("GD", this.g);
        this.a($$0, $$12);
        return $$12;
    }

    protected abstract void a(ekh var1, ub var2);

    public void a(ejv $$0, ejw $$1, ayw $$2) {
    }

    public abstract void a(dds var1, ddq var2, duz var3, ayw var4, ejj var5, dcd var6, jd var7);

    public ejj f() {
        return this.f;
    }

    public int g() {
        return this.g;
    }

    public void a(int $$0) {
        this.g = $$0;
    }

    public boolean a(dcd $$0, int $$1) {
        int $$2 = $$0.d();
        int $$3 = $$0.e();
        return this.f.a($$2 - $$1, $$3 - $$1, $$2 + 15 + $$1, $$3 + 15 + $$1);
    }

    public jd h() {
        return new jd(this.f.g());
    }

    protected jd.a b(int $$0, int $$1, int $$2) {
        return new jd.a(this.a($$0, $$2), this.b($$1), this.b($$0, $$2));
    }

    protected int a(int $$0, int $$1) {
        ji $$2 = this.i();
        if ($$2 == null) {
            return $$0;
        }
        switch ($$2) {
            case c: 
            case d: {
                return this.f.h() + $$0;
            }
            case e: {
                return this.f.k() - $$1;
            }
            case f: {
                return this.f.h() + $$1;
            }
        }
        return $$0;
    }

    protected int b(int $$0) {
        if (this.i() == null) {
            return $$0;
        }
        return $$0 + this.f.i();
    }

    protected int b(int $$0, int $$1) {
        ji $$2 = this.i();
        if ($$2 == null) {
            return $$1;
        }
        switch ($$2) {
            case c: {
                return this.f.m() - $$1;
            }
            case d: {
                return this.f.j() + $$1;
            }
            case e: 
            case f: {
                return this.f.j() + $$0;
            }
        }
        return $$1;
    }

    protected void a(dds $$0, dtc $$1, int $$2, int $$3, int $$4, ejj $$5) {
        jd.a $$6 = this.b($$2, $$3, $$4);
        if (!$$5.b($$6)) {
            return;
        }
        if (!this.a($$0, $$2, $$3, $$4, $$5)) {
            return;
        }
        if (this.c != dkv.a) {
            $$1 = $$1.a(this.c);
        }
        if (this.d != dmm.a) {
            $$1 = $$1.a(this.d);
        }
        $$0.a((jd)$$6, $$1, 2);
        epe $$7 = $$0.b_($$6);
        if (!$$7.c()) {
            $$0.a((jd)$$6, $$7.a(), 0);
        }
        if (i.contains($$1.b())) {
            $$0.y($$6).e($$6);
        }
    }

    protected boolean a(dcz $$0, int $$1, int $$2, int $$3, ejj $$4) {
        return true;
    }

    protected dtc a(dcc $$0, int $$1, int $$2, int $$3, ejj $$4) {
        jd.a $$5 = this.b($$1, $$2, $$3);
        if (!$$4.b($$5)) {
            return dga.a.o();
        }
        return $$0.a_($$5);
    }

    protected boolean b(dcz $$0, int $$1, int $$2, int $$3, ejj $$4) {
        jd.a $$5 = this.b($$1, $$2 + 1, $$3);
        if (!$$4.b($$5)) {
            return false;
        }
        return $$5.v() < $$0.a(dyy.a.c, $$5.u(), $$5.w());
    }

    protected void a(dds $$0, ejj $$1, int $$2, int $$3, int $$4, int $$5, int $$6, int $$7) {
        for (int $$8 = $$3; $$8 <= $$6; ++$$8) {
            for (int $$9 = $$2; $$9 <= $$5; ++$$9) {
                for (int $$10 = $$4; $$10 <= $$7; ++$$10) {
                    this.a($$0, dga.a.o(), $$9, $$8, $$10, $$1);
                }
            }
        }
    }

    protected void a(dds $$0, ejj $$1, int $$2, int $$3, int $$4, int $$5, int $$6, int $$7, dtc $$8, dtc $$9, boolean $$10) {
        for (int $$11 = $$3; $$11 <= $$6; ++$$11) {
            for (int $$12 = $$2; $$12 <= $$5; ++$$12) {
                for (int $$13 = $$4; $$13 <= $$7; ++$$13) {
                    if ($$10 && this.a((dcc)$$0, $$12, $$11, $$13, $$1).i()) continue;
                    if ($$11 == $$3 || $$11 == $$6 || $$12 == $$2 || $$12 == $$5 || $$13 == $$4 || $$13 == $$7) {
                        this.a($$0, $$8, $$12, $$11, $$13, $$1);
                        continue;
                    }
                    this.a($$0, $$9, $$12, $$11, $$13, $$1);
                }
            }
        }
    }

    protected void a(dds $$0, ejj $$1, ejj $$2, dtc $$3, dtc $$4, boolean $$5) {
        this.a($$0, $$1, $$2.h(), $$2.i(), $$2.j(), $$2.k(), $$2.l(), $$2.m(), $$3, $$4, $$5);
    }

    protected void a(dds $$0, ejj $$1, int $$2, int $$3, int $$4, int $$5, int $$6, int $$7, boolean $$8, ayw $$9, a $$10) {
        for (int $$11 = $$3; $$11 <= $$6; ++$$11) {
            for (int $$12 = $$2; $$12 <= $$5; ++$$12) {
                for (int $$13 = $$4; $$13 <= $$7; ++$$13) {
                    if ($$8 && this.a((dcc)$$0, $$12, $$11, $$13, $$1).i()) continue;
                    $$10.a($$9, $$12, $$11, $$13, $$11 == $$3 || $$11 == $$6 || $$12 == $$2 || $$12 == $$5 || $$13 == $$4 || $$13 == $$7);
                    this.a($$0, $$10.a(), $$12, $$11, $$13, $$1);
                }
            }
        }
    }

    protected void a(dds $$0, ejj $$1, ejj $$2, boolean $$3, ayw $$4, a $$5) {
        this.a($$0, $$1, $$2.h(), $$2.i(), $$2.j(), $$2.k(), $$2.l(), $$2.m(), $$3, $$4, $$5);
    }

    protected void a(dds $$0, ejj $$1, ayw $$2, float $$3, int $$4, int $$5, int $$6, int $$7, int $$8, int $$9, dtc $$10, dtc $$11, boolean $$12, boolean $$13) {
        for (int $$14 = $$5; $$14 <= $$8; ++$$14) {
            for (int $$15 = $$4; $$15 <= $$7; ++$$15) {
                for (int $$16 = $$6; $$16 <= $$9; ++$$16) {
                    if ($$2.i() > $$3 || $$12 && this.a((dcc)$$0, $$15, $$14, $$16, $$1).i() || $$13 && !this.b($$0, $$15, $$14, $$16, $$1)) continue;
                    if ($$14 == $$5 || $$14 == $$8 || $$15 == $$4 || $$15 == $$7 || $$16 == $$6 || $$16 == $$9) {
                        this.a($$0, $$10, $$15, $$14, $$16, $$1);
                        continue;
                    }
                    this.a($$0, $$11, $$15, $$14, $$16, $$1);
                }
            }
        }
    }

    protected void a(dds $$0, ejj $$1, ayw $$2, float $$3, int $$4, int $$5, int $$6, dtc $$7) {
        if ($$2.i() < $$3) {
            this.a($$0, $$7, $$4, $$5, $$6, $$1);
        }
    }

    protected void a(dds $$0, ejj $$1, int $$2, int $$3, int $$4, int $$5, int $$6, int $$7, dtc $$8, boolean $$9) {
        float $$10 = $$5 - $$2 + 1;
        float $$11 = $$6 - $$3 + 1;
        float $$12 = $$7 - $$4 + 1;
        float $$13 = (float)$$2 + $$10 / 2.0f;
        float $$14 = (float)$$4 + $$12 / 2.0f;
        for (int $$15 = $$3; $$15 <= $$6; ++$$15) {
            float $$16 = (float)($$15 - $$3) / $$11;
            for (int $$17 = $$2; $$17 <= $$5; ++$$17) {
                float $$18 = ((float)$$17 - $$13) / ($$10 * 0.5f);
                for (int $$19 = $$4; $$19 <= $$7; ++$$19) {
                    float $$21;
                    float $$20 = ((float)$$19 - $$14) / ($$12 * 0.5f);
                    if ($$9 && this.a((dcc)$$0, $$17, $$15, $$19, $$1).i() || !(($$21 = $$18 * $$18 + $$16 * $$16 + $$20 * $$20) <= 1.05f)) continue;
                    this.a($$0, $$8, $$17, $$15, $$19, $$1);
                }
            }
        }
    }

    protected void b(dds $$0, dtc $$1, int $$2, int $$3, int $$4, ejj $$5) {
        jd.a $$6 = this.b($$2, $$3, $$4);
        if (!$$5.b($$6)) {
            return;
        }
        while (this.a($$0.a_($$6)) && $$6.v() > $$0.I_() + 1) {
            $$0.a((jd)$$6, $$1, 2);
            $$6.c(ji.a);
        }
    }

    protected boolean a(dtc $$0) {
        return $$0.i() || $$0.k() || $$0.a(dga.fg) || $$0.a(dga.bw) || $$0.a(dga.bx);
    }

    protected boolean a(dds $$0, ejj $$1, ayw $$2, int $$3, int $$4, int $$5, akq<erw> $$6) {
        return this.a((ddl)$$0, $$1, $$2, this.b($$3, $$4, $$5), $$6, null);
    }

    public static dtc a(dcc $$0, jd $$1, dtc $$2) {
        ji $$3 = null;
        for (ji $$4 : ji.c.a) {
            jd $$5 = $$1.a($$4);
            dtc $$6 = $$0.a_($$5);
            if ($$6.a(dga.cv)) {
                return $$2;
            }
            if (!$$6.i($$0, $$5)) continue;
            if ($$3 == null) {
                $$3 = $$4;
                continue;
            }
            $$3 = null;
            break;
        }
        if ($$3 != null) {
            return (dtc)$$2.a(dju.aE, $$3.g());
        }
        ji $$7 = $$2.c(dju.aE);
        jd $$8 = $$1.a($$7);
        if ($$0.a_($$8).i($$0, $$8)) {
            $$7 = $$7.g();
            $$8 = $$1.a($$7);
        }
        if ($$0.a_($$8).i($$0, $$8)) {
            $$7 = $$7.h();
            $$8 = $$1.a($$7);
        }
        if ($$0.a_($$8).i($$0, $$8)) {
            $$7 = $$7.g();
            $$8 = $$1.a($$7);
        }
        return (dtc)$$2.a(dju.aE, $$7);
    }

    protected boolean a(ddl $$0, ejj $$1, ayw $$2, jd $$3, akq<erw> $$4, @Nullable dtc $$5) {
        if (!$$1.b($$3) || $$0.a_($$3).a(dga.cv)) {
            return false;
        }
        if ($$5 == null) {
            $$5 = ejv.a($$0, $$3, dga.cv.o());
        }
        $$0.a($$3, $$5, 2);
        dqh $$6 = $$0.c_($$3);
        if ($$6 instanceof dqo) {
            ((dqo)$$6).a($$4, $$2.g());
        }
        return true;
    }

    protected boolean a(dds $$0, ejj $$1, ayw $$2, int $$3, int $$4, int $$5, ji $$6, akq<erw> $$7) {
        jd.a $$8 = this.b($$3, $$4, $$5);
        if ($$1.b($$8) && !$$0.a_($$8).a(dga.aU)) {
            this.a($$0, (dtc)dga.aU.o().a(did.b, $$6), $$3, $$4, $$5, $$1);
            dqh $$9 = $$0.c_($$8);
            if ($$9 instanceof dra) {
                ((dra)$$9).a($$7, $$2.g());
            }
            return true;
        }
        return false;
    }

    public void a(int $$0, int $$1, int $$2) {
        this.f.a($$0, $$1, $$2);
    }

    public static ejj a(Stream<ejv> $$0) {
        return ejj.b($$0.map(ejv::f)::iterator).orElseThrow(() -> new IllegalStateException("Unable to calculate boundingbox without pieces"));
    }

    @Nullable
    public static ejv a(List<ejv> $$0, ejj $$1) {
        for (ejv $$2 : $$0) {
            if (!$$2.f().a($$1)) continue;
            return $$2;
        }
        return null;
    }

    @Nullable
    public ji i() {
        return this.b;
    }

    public void a(@Nullable ji $$0) {
        this.b = $$0;
        if ($$0 == null) {
            this.d = dmm.a;
            this.c = dkv.a;
        } else {
            switch ($$0) {
                case d: {
                    this.c = dkv.b;
                    this.d = dmm.a;
                    break;
                }
                case e: {
                    this.c = dkv.b;
                    this.d = dmm.b;
                    break;
                }
                case f: {
                    this.c = dkv.a;
                    this.d = dmm.b;
                    break;
                }
                default: {
                    this.c = dkv.a;
                    this.d = dmm.a;
                }
            }
        }
    }

    public dmm a() {
        return this.d;
    }

    public dkv j() {
        return this.c;
    }

    public eki k() {
        return this.h;
    }

    public static abstract class a {
        protected dtc a = dga.a.o();

        public abstract void a(ayw var1, int var2, int var3, int var4, boolean var5);

        public dtc a() {
            return this.a;
        }
    }
}

