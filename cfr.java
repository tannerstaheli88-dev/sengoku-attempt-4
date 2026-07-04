/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.DynamicOps
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.DynamicOps;
import java.util.Optional;
import java.util.UUID;
import javax.annotation.Nullable;

public class cfr
extends cfl
implements buf,
buo<a> {
    private static final ajw<String> cc = aka.a(cfr.class, ajy.e);
    private static final int cd = 1024;
    private static final String ce = "stew_effects";
    @Nullable
    private cxw cg;
    @Nullable
    private UUID ch;

    public cfr(bsx<? extends cfr> $$0, dcw $$1) {
        super((bsx<? extends cfl>)$$0, $$1);
    }

    @Override
    public float a(jd $$0, dcz $$1) {
        if ($$1.a_($$0.e()).a(dga.fl)) {
            return 10.0f;
        }
        return $$1.w($$0);
    }

    public static boolean c(bsx<cfr> $$0, dcx $$1, btr $$2, jd $$3, ayw $$4) {
        return $$1.a_($$3.e()).a(awe.cb) && cfr.a($$1, $$3);
    }

    @Override
    public void a(aqu $$0, btm $$1) {
        UUID $$2 = $$1.cz();
        if (!$$2.equals(this.ch)) {
            this.a(this.t() == a.a ? a.b : a.a);
            this.ch = $$2;
            this.a(avp.oO, 2.0f, 1.0f);
        }
    }

    @Override
    protected void a(aka.a $$0) {
        super.a($$0);
        $$0.a(cc, a.a.d);
    }

    @Override
    public bqr b(cmx $$0, bqq $$1) {
        cuq $$2 = $$0.b($$1);
        if ($$2.a(cut.ot) && !this.o_()) {
            avo $$8;
            cuq $$5;
            boolean $$3 = false;
            if (this.cg != null) {
                $$3 = true;
                cuq $$4 = new cuq(cut.vX);
                $$4.b(kq.H, this.cg);
                this.cg = null;
            } else {
                $$5 = new cuq(cut.pr);
            }
            cuq $$6 = cus.a($$2, $$0, $$5, false);
            $$0.a($$1, $$6);
            if ($$3) {
                avo $$7 = avp.oR;
            } else {
                $$8 = avp.oQ;
            }
            this.a($$8, 1.0f, 1.0f);
            return bqr.a(this.dO().B);
        }
        if ($$2.a(cut.rV) && this.a()) {
            this.a(avq.h);
            this.a(dxz.M, (bsr)$$0);
            if (!this.dO().B) {
                $$2.a(1, (btn)$$0, cfr.d($$1));
            }
            return bqr.a(this.dO().B);
        }
        if (this.t() == a.b && $$2.a(awn.O)) {
            if (this.cg != null) {
                for (int $$9 = 0; $$9 < 2; ++$$9) {
                    this.dO().a(lm.ae, this.dt() + this.ah.j() / 2.0, this.e(0.5), this.dz() + this.ah.j() / 2.0, 0.0, this.ah.j() / 5.0, 0.0);
                }
            } else {
                Optional<cxw> $$10 = this.n($$2);
                if ($$10.isEmpty()) {
                    return bqr.e;
                }
                $$2.a(1, (btn)$$0);
                for (int $$11 = 0; $$11 < 4; ++$$11) {
                    this.dO().a(lm.p, this.dt() + this.ah.j() / 2.0, this.e(0.5), this.dz() + this.ah.j() / 2.0, 0.0, this.ah.j() / 5.0, 0.0);
                }
                this.cg = $$10.get();
                this.a(avp.oP, 2.0f, 1.0f);
            }
            return bqr.a(this.dO().B);
        }
        return super.b($$0, $$1);
    }

    @Override
    public void a(avq $$0) {
        cfl $$1;
        this.dO().a(null, this, avp.oS, $$0, 1.0f, 1.0f);
        if (!this.dO().x_() && ($$1 = bsx.w.a(this.dO())) != null) {
            ((aqu)this.dO()).a(lm.w, this.dt(), this.e(0.5), this.dz(), 1, 0.0, 0.0, 0.0, 0.0);
            this.aq();
            $$1.b(this.dt(), this.dv(), this.dz(), this.dE(), this.dG());
            $$1.v(this.ew());
            $$1.aY = this.aY;
            if (this.ai()) {
                $$1.b(this.aj());
                $$1.p(this.cE());
            }
            if (this.fT()) {
                $$1.fR();
            }
            $$1.n(this.cv());
            this.dO().b($$1);
            for (int $$2 = 0; $$2 < 5; ++$$2) {
                this.dO().b(new cjh(this.dO(), this.dt(), this.e(1.0), this.dz(), new cuq(this.t().e.b())));
            }
        }
    }

    @Override
    public boolean a() {
        return this.bE() && !this.o_();
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        $$0.a("Type", this.t().c());
        if (this.cg != null) {
            cxw.b.encodeStart((DynamicOps)up.a, (Object)this.cg).ifSuccess($$1 -> $$0.a(ce, (uy)$$1));
        }
    }

    @Override
    public void a(ub $$02) {
        super.a($$02);
        this.a(a.a($$02.l("Type")));
        if ($$02.b(ce, 9)) {
            cxw.b.parse((DynamicOps)up.a, (Object)$$02.c(ce)).ifSuccess($$0 -> {
                this.cg = $$0;
            });
        }
    }

    private Optional<cxw> n(cuq $$0) {
        dob $$1 = dob.a($$0.g());
        if ($$1 != null) {
            return Optional.of($$1.b());
        }
        return Optional.empty();
    }

    @Override
    public void a(a $$0) {
        this.ao.a(cc, $$0.d);
    }

    public a t() {
        return a.a(this.ao.a(cc));
    }

    @Nullable
    public cfr c(aqu $$0, bsl $$1) {
        cfr $$2 = bsx.as.a($$0);
        if ($$2 != null) {
            $$2.a(this.a((cfr)$$1));
        }
        return $$2;
    }

    private a a(cfr $$0) {
        a $$4;
        a $$2;
        a $$1 = this.t();
        if ($$1 == ($$2 = $$0.t()) && this.ah.a(1024) == 0) {
            a $$3 = $$1 == a.b ? a.a : a.b;
        } else {
            $$4 = this.ah.h() ? $$1 : $$2;
        }
        return $$4;
    }

    @Override
    @Nullable
    public /* synthetic */ cfl b(aqu aqu2, bsl bsl2) {
        return this.c(aqu2, bsl2);
    }

    @Override
    @Nullable
    public /* synthetic */ bsl a(aqu aqu2, bsl bsl2) {
        return this.c(aqu2, bsl2);
    }

    @Override
    public /* synthetic */ Object d() {
        return this.t();
    }

    public static final class a
    extends Enum<a>
    implements azk {
        public static final /* enum */ a a = new a("red", dga.cg.o());
        public static final /* enum */ a b = new a("brown", dga.cf.o());
        public static final azk.a<a> c;
        final String d;
        final dtc e;
        private static final /* synthetic */ a[] f;

        public static a[] values() {
            return (a[])f.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(String $$0, dtc $$1) {
            this.d = $$0;
            this.e = $$1;
        }

        public dtc a() {
            return this.e;
        }

        @Override
        public String c() {
            return this.d;
        }

        static a a(String $$0) {
            return c.a($$0, a);
        }

        private static /* synthetic */ a[] b() {
            return new a[]{a, b};
        }

        static {
            f = cfr$a.b();
            c = azk.a(a::values);
        }
    }
}

