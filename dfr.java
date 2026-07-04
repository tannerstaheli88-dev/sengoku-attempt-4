/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 *  org.apache.commons.lang3.ArrayUtils
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Optional;
import javax.annotation.Nullable;
import org.apache.commons.lang3.ArrayUtils;

public class dfr
extends dju
implements diq {
    public static final MapCodec<dfr> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)cti.q.fieldOf("color").forGetter(dfr::b), dfr.u()).apply((Applicative)$$0, dfr::new));
    public static final dua<dtp> b = dts.bb;
    public static final dtt c = dts.t;
    protected static final int d = 9;
    protected static final exv e = dfy.a(0.0, 3.0, 0.0, 16.0, 9.0, 16.0);
    private static final int n = 3;
    protected static final exv f = dfy.a(0.0, 0.0, 0.0, 3.0, 3.0, 3.0);
    protected static final exv g = dfy.a(0.0, 0.0, 13.0, 3.0, 3.0, 16.0);
    protected static final exv h = dfy.a(13.0, 0.0, 0.0, 16.0, 3.0, 3.0);
    protected static final exv i = dfy.a(13.0, 0.0, 13.0, 16.0, 3.0, 16.0);
    protected static final exv j = exs.a(e, f, h);
    protected static final exv k = exs.a(e, g, i);
    protected static final exv l = exs.a(e, f, g);
    protected static final exv m = exs.a(e, h, i);
    private final cti o;

    public MapCodec<dfr> a() {
        return a;
    }

    public dfr(cti $$0, dtb.d $$1) {
        super($$1);
        this.o = $$0;
        this.k((dtc)((dtc)((dtc)this.E.b()).a(b, dtp.b)).a(c, false));
    }

    @Nullable
    public static ji a(dcc $$0, jd $$1) {
        dtc $$2 = $$0.a_($$1);
        return $$2.b() instanceof dfr ? $$2.c(aE) : null;
    }

    @Override
    protected bqr a(dtc $$0, dcw $$12, jd $$2, cmx $$3, ewy $$4) {
        if ($$12.B) {
            return bqr.c;
        }
        if ($$0.c(b) != dtp.a && !($$0 = $$12.a_($$2 = $$2.a($$0.c(aE)))).a(this)) {
            return bqr.c;
        }
        if (!dfr.a($$12)) {
            $$12.a($$2, false);
            jd $$5 = $$2.a($$0.c(aE).g());
            if ($$12.a_($$5).a(this)) {
                $$12.a($$5, false);
            }
            exc $$6 = $$2.b();
            $$12.a(null, $$12.aj().a($$6), null, $$6, 5.0f, true, dcw.a.b);
            return bqr.a;
        }
        if ($$0.c(c).booleanValue()) {
            if (!this.a($$12, $$2)) {
                $$3.a(wz.c("block.minecraft.bed.occupied"), true);
            }
            return bqr.a;
        }
        $$3.a($$2).ifLeft($$1 -> {
            if ($$1.a() != null) {
                $$3.a($$1.a(), true);
            }
        });
        return bqr.a;
    }

    public static boolean a(dcw $$0) {
        return $$0.D_().l();
    }

    private boolean a(dcw $$0, jd $$1) {
        List<cmk> $$2 = $$0.a(cmk.class, new ewx($$1), btn::fH);
        if ($$2.isEmpty()) {
            return false;
        }
        $$2.get(0).fI();
        return true;
    }

    @Override
    public void a(dcw $$0, dtc $$1, jd $$2, bsr $$3, float $$4) {
        super.a($$0, $$1, $$2, $$3, $$4 * 0.5f);
    }

    @Override
    public void a(dcc $$0, bsr $$1) {
        if ($$1.bY()) {
            super.a($$0, $$1);
        } else {
            this.a($$1);
        }
    }

    private void a(bsr $$0) {
        exc $$1 = $$0.dr();
        if ($$1.d < 0.0) {
            double $$2 = $$0 instanceof btn ? 1.0 : 0.8;
            $$0.n($$1.c, -$$1.d * (double)0.66f * $$2, $$1.e);
        }
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$1 == dfr.a($$0.c(b), $$0.c(aE))) {
            if ($$2.a(this) && $$2.c(b) != $$0.c(b)) {
                return (dtc)$$0.a(c, $$2.c(c));
            }
            return dga.a.o();
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    private static ji a(dtp $$0, ji $$1) {
        return $$0 == dtp.b ? $$1 : $$1.g();
    }

    @Override
    public dtc a(dcw $$0, jd $$1, dtc $$2, cmx $$3) {
        jd $$5;
        dtc $$6;
        dtp $$4;
        if (!$$0.B && $$3.f() && ($$4 = $$2.c(b)) == dtp.b && ($$6 = $$0.a_($$5 = $$1.a(dfr.a($$4, $$2.c(aE))))).a(this) && $$6.c(b) == dtp.a) {
            $$0.a($$5, dga.a.o(), 35);
            $$0.a($$3, 2001, $$5, dfy.i($$6));
        }
        return super.a($$0, $$1, $$2, $$3);
    }

    @Override
    @Nullable
    public dtc a(cyd $$0) {
        ji $$1 = $$0.g();
        jd $$2 = $$0.a();
        jd $$3 = $$2.a($$1);
        dcw $$4 = $$0.q();
        if ($$4.a_($$3).a($$0) && $$4.C_().a($$3)) {
            return (dtc)this.o().a(aE, $$1);
        }
        return null;
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        ji $$4 = dfr.g($$0).g();
        switch ($$4) {
            case c: {
                return j;
            }
            case d: {
                return k;
            }
            case e: {
                return l;
            }
        }
        return m;
    }

    public static ji g(dtc $$0) {
        ji $$1 = $$0.c(aE);
        return $$0.c(b) == dtp.a ? $$1.g() : $$1;
    }

    public static dif.a h(dtc $$0) {
        dtp $$1 = $$0.c(b);
        if ($$1 == dtp.a) {
            return dif.a.b;
        }
        return dif.a.c;
    }

    private static boolean b(dcc $$0, jd $$1) {
        return $$0.a_($$1.e()).b() instanceof dfr;
    }

    public static Optional<exc> a(bsx<?> $$0, dcg $$1, jd $$2, ji $$3, float $$4) {
        ji $$6;
        ji $$5 = $$3.h();
        ji ji2 = $$6 = $$5.a($$4) ? $$5.g() : $$5;
        if (dfr.b($$1, $$2)) {
            return dfr.a($$0, $$1, $$2, $$3, $$6);
        }
        int[][] $$7 = dfr.a($$3, $$6);
        Optional<exc> $$8 = dfr.a($$0, $$1, $$2, $$7, true);
        if ($$8.isPresent()) {
            return $$8;
        }
        return dfr.a($$0, $$1, $$2, $$7, false);
    }

    private static Optional<exc> a(bsx<?> $$0, dcg $$1, jd $$2, ji $$3, ji $$4) {
        int[][] $$5 = dfr.b($$3, $$4);
        Optional<exc> $$6 = dfr.a($$0, $$1, $$2, $$5, true);
        if ($$6.isPresent()) {
            return $$6;
        }
        jd $$7 = $$2.e();
        Optional<exc> $$8 = dfr.a($$0, $$1, $$7, $$5, true);
        if ($$8.isPresent()) {
            return $$8;
        }
        int[][] $$9 = dfr.a($$3);
        Optional<exc> $$10 = dfr.a($$0, $$1, $$2, $$9, true);
        if ($$10.isPresent()) {
            return $$10;
        }
        Optional<exc> $$11 = dfr.a($$0, $$1, $$2, $$5, false);
        if ($$11.isPresent()) {
            return $$11;
        }
        Optional<exc> $$12 = dfr.a($$0, $$1, $$7, $$5, false);
        if ($$12.isPresent()) {
            return $$12;
        }
        return dfr.a($$0, $$1, $$2, $$9, false);
    }

    private static Optional<exc> a(bsx<?> $$0, dcg $$1, jd $$2, int[][] $$3, boolean $$4) {
        jd.a $$5 = new jd.a();
        for (int[] $$6 : $$3) {
            $$5.d($$2.u() + $$6[0], $$2.v(), $$2.w() + $$6[1]);
            exc $$7 = coy.a($$0, $$1, $$5, $$4);
            if ($$7 == null) continue;
            return Optional.of($$7);
        }
        return Optional.empty();
    }

    @Override
    protected dmf a_(dtc $$0) {
        return dmf.b;
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(aE, b, c);
    }

    @Override
    public dqh a(jd $$0, dtc $$1) {
        return new dqd($$0, $$1, this.o);
    }

    @Override
    public void a(dcw $$0, jd $$1, dtc $$2, @Nullable btn $$3, cuq $$4) {
        super.a($$0, $$1, $$2, $$3, $$4);
        if (!$$0.B) {
            jd $$5 = $$1.a($$2.c(aE));
            $$0.a($$5, (dtc)$$2.a(b, dtp.a), 3);
            $$0.b($$1, dga.a);
            $$2.a((dcx)$$0, $$1, 3);
        }
    }

    public cti b() {
        return this.o;
    }

    @Override
    protected long a(dtc $$0, jd $$1) {
        jd $$2 = $$1.a($$0.c(aE), $$0.c(b) == dtp.a ? 0 : 1);
        return ayo.b($$2.u(), $$1.v(), $$2.w());
    }

    @Override
    protected boolean a(dtc $$0, ept $$1) {
        return false;
    }

    private static int[][] a(ji $$0, ji $$1) {
        return (int[][])ArrayUtils.addAll((Object[])dfr.b($$0, $$1), (Object[])dfr.a($$0));
    }

    private static int[][] b(ji $$0, ji $$1) {
        return new int[][]{{$$1.j(), $$1.l()}, {$$1.j() - $$0.j(), $$1.l() - $$0.l()}, {$$1.j() - $$0.j() * 2, $$1.l() - $$0.l() * 2}, {-$$0.j() * 2, -$$0.l() * 2}, {-$$1.j() - $$0.j() * 2, -$$1.l() - $$0.l() * 2}, {-$$1.j() - $$0.j(), -$$1.l() - $$0.l()}, {-$$1.j(), -$$1.l()}, {-$$1.j() + $$0.j(), -$$1.l() + $$0.l()}, {$$0.j(), $$0.l()}, {$$1.j() + $$0.j(), $$1.l() + $$0.l()}};
    }

    private static int[][] a(ji $$0) {
        return new int[][]{{0, 0}, {-$$0.j(), -$$0.l()}};
    }
}

