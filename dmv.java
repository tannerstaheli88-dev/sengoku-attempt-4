/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;
import java.util.Collection;

public class dmv
extends dky
implements dmp,
dna {
    public static final MapCodec<dmv> c = dmv.b(dmv::new);
    private static final dtt d = dts.C;
    private final dkz e = new dkz(new a(this, dkz.a));
    private final dkz f = new dkz(new a(this, dkz.e.a));

    public MapCodec<dmv> a() {
        return c;
    }

    public dmv(dtb.d $$0) {
        super($$0);
        this.k((dtc)this.o().a(d, false));
    }

    @Override
    public dkz c() {
        return this.e;
    }

    public dkz m() {
        return this.f;
    }

    public static boolean a(dcx $$0, jd $$1, dtc $$2, Collection<ji> $$3) {
        boolean $$4 = false;
        dtc $$5 = dga.qT.o();
        for (ji $$6 : $$3) {
            jd $$7;
            if (!dmv.a($$0, $$6, $$7 = $$1.a($$6), $$0.a_($$7))) continue;
            $$5 = (dtc)$$5.a(dmv.b($$6), true);
            $$4 = true;
        }
        if (!$$4) {
            return false;
        }
        if (!$$2.u().c()) {
            $$5 = (dtc)$$5.a(d, true);
        }
        $$0.a($$1, $$5, 3);
        return true;
    }

    @Override
    public void a(dcx $$0, dtc $$1, jd $$2, ayw $$3) {
        if (!$$1.a(this)) {
            return;
        }
        for (ji $$4 : b) {
            dtt $$5 = dmv.b($$4);
            if (!$$1.c($$5).booleanValue() || !$$0.a_($$2.a($$4)).a(dga.qS)) continue;
            $$1 = (dtc)$$1.a($$5, false);
        }
        if (!dmv.n($$1)) {
            epe $$6 = $$0.b_($$2);
            $$1 = ($$6.c() ? dga.a : dga.G).o();
        }
        $$0.a($$2, $$1, 3);
        dmp.super.a($$0, $$1, $$2, $$3);
    }

    @Override
    public int a(dmu.a $$0, dcx $$1, jd $$2, ayw $$3, dmu $$4, boolean $$5) {
        if ($$5 && this.a($$4, $$1, $$0.a(), $$3)) {
            return $$0.b() - 1;
        }
        return $$3.a($$4.f()) == 0 ? ayo.d((float)$$0.b() * 0.5f) : $$0.b();
    }

    private boolean a(dmu $$0, dcx $$1, jd $$2, ayw $$3) {
        dtc $$4 = $$1.a_($$2);
        awu<dfy> $$5 = $$0.c();
        for (ji $$6 : ji.a($$3)) {
            jd $$7;
            dtc $$8;
            if (!dmv.a($$4, $$6) || !($$8 = $$1.a_($$7 = $$2.a($$6))).a($$5)) continue;
            dtc $$9 = dga.qS.o();
            $$1.a($$7, $$9, 3);
            dfy.a($$8, $$9, $$1, $$7);
            $$1.a(null, $$7, avp.vT, avq.e, 1.0f, 1.0f);
            this.e.a($$9, $$1, $$7, $$0.h());
            ji $$10 = $$6.g();
            for (ji $$11 : b) {
                jd $$12;
                dtc $$13;
                if ($$11 == $$10 || !($$13 = $$1.a_($$12 = $$7.a($$11))).a(this)) continue;
                this.a($$1, $$13, $$12, $$3);
            }
            return true;
        }
        return false;
    }

    public static boolean a(dcx $$0, dtc $$1, jd $$2) {
        if (!$$1.a(dga.qT)) {
            return false;
        }
        for (ji $$3 : b) {
            if (!dmv.a($$1, $$3) || !$$0.a_($$2.a($$3)).a(awe.bT)) continue;
            return true;
        }
        return false;
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$0.c(d).booleanValue()) {
            $$3.a($$4, epf.c, epf.c.a($$3));
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        super.a($$0);
        $$0.a(new duf[]{d});
    }

    @Override
    protected boolean a(dtc $$0, cyd $$1) {
        return !$$1.n().a(cut.gi) || super.a($$0, $$1);
    }

    @Override
    protected epe b_(dtc $$0) {
        if ($$0.c(d).booleanValue()) {
            return epf.c.a(false);
        }
        return super.b_($$0);
    }

    class a
    extends dkz.a {
        private final dkz.e[] b;

        public a(dmv dmv2, dkz.e ... $$0) {
            super(dmv2);
            this.b = $$0;
        }

        @Override
        public boolean a(dcc $$0, jd $$1, jd $$2, ji $$3, dtc $$4) {
            jd $$6;
            dtc $$5 = $$0.a_($$2.a($$3));
            if ($$5.a(dga.qS) || $$5.a(dga.qU) || $$5.a(dga.bQ)) {
                return false;
            }
            if ($$1.k($$2) == 2 && $$0.a_($$6 = $$1.a($$3.g())).d($$0, $$6, $$3)) {
                return false;
            }
            epe $$7 = $$4.u();
            if (!$$7.c() && !$$7.b(epf.c)) {
                return false;
            }
            if ($$4.a(awe.aL)) {
                return false;
            }
            return $$4.r() || super.a($$0, $$1, $$2, $$3, $$4);
        }

        @Override
        public dkz.e[] a() {
            return this.b;
        }

        @Override
        public boolean a(dtc $$0) {
            return !$$0.a(dga.qT);
        }
    }
}

