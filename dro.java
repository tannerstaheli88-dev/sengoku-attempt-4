/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 */
import com.google.common.annotations.VisibleForTesting;

public class dro
extends dqh
implements dyb.b<a> {
    private final a a;

    public dro(jd $$0, dtc $$1) {
        super(dqj.K, $$0, $$1);
        this.a = new a($$1, new dxv($$0));
    }

    public static void a(dcw $$0, jd $$1, dtc $$2, dro $$3) {
        $$3.a.d().a($$0, $$1, $$0.E_(), true);
    }

    @Override
    protected void a(ub $$0, jo.a $$1) {
        super.a($$0, $$1);
        this.a.b.a($$0);
    }

    @Override
    protected void b(ub $$0, jo.a $$1) {
        this.a.b.b($$0);
        super.b($$0, $$1);
    }

    public a b() {
        return this.a;
    }

    @Override
    public /* synthetic */ dyb c() {
        return this.b();
    }

    public static class a
    implements dyb {
        public static final int a = 8;
        final dmu b;
        private final dtc c;
        private final dyd d;

        public a(dtc $$0, dyd $$1) {
            this.c = $$0;
            this.d = $$1;
            this.b = dmu.a();
        }

        @Override
        public dyd a() {
            return this.d;
        }

        @Override
        public int b() {
            return 8;
        }

        @Override
        public dyb.a c() {
            return dyb.a.b;
        }

        @Override
        public boolean a(aqu $$0, jm<dxz> $$12, dxz.a $$2, exc $$3) {
            bsr bsr2;
            if ($$12.a(dxz.p) && (bsr2 = $$2.a()) instanceof btn) {
                btn $$4 = (btn)bsr2;
                if (!$$4.eD()) {
                    brk $$5 = $$4.ey();
                    int $$6 = $$4.a($$0, x.a($$5, brk::d));
                    if ($$4.ee() && $$6 > 0) {
                        this.b.a(jd.a($$3.a(ji.b, 0.5)), $$6);
                        this.a((dcw)$$0, $$4);
                    }
                    $$4.eC();
                    this.d.a($$0).ifPresent($$1 -> this.a($$0, jd.a($$1), this.c, $$0.E_()));
                }
                return true;
            }
            return false;
        }

        @VisibleForTesting
        public dmu d() {
            return this.b;
        }

        private void a(aqu $$0, jd $$1, dtc $$2, ayw $$3) {
            $$0.a($$1, (dtc)$$2.a(dmr.b, true), 3);
            $$0.a($$1, $$2.b(), 8);
            $$0.a(lm.I, (double)$$1.u() + 0.5, (double)$$1.v() + 1.15, (double)$$1.w() + 0.5, 2, 0.2, 0.0, 0.2, 0.0);
            $$0.a(null, $$1, avp.wa, avq.e, 2.0f, 0.6f + $$3.i() * 0.4f);
        }

        private void a(dcw $$0, btn $$1) {
            btn $$2 = $$1.ei();
            if ($$2 instanceof aqv) {
                aqv $$3 = (aqv)$$2;
                brk $$4 = $$1.ey() == null ? $$0.aj().a($$3) : $$1.ey();
                an.Z.a($$3, $$1, $$4);
            }
        }
    }
}

