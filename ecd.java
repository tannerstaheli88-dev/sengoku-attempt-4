/*
 * Decompiled with CFR 0.152.
 */
public class ecd
extends ece<eep> {
    public static final int a = 4;
    public static final int b = 4;
    public static final int c = 1;
    public static final float d = 0.5f;
    private static final jd ao = jd.c;
    private final boolean ap;

    public static jd a(jd $$0) {
        return ao.a($$0);
    }

    public ecd(boolean $$0) {
        super(eep.a);
        this.ap = $$0;
    }

    @Override
    public boolean a(ecg<eep> $$0) {
        jd $$1 = $$0.e();
        dds $$2 = $$0.b();
        for (jd $$3 : jd.c(new jd($$1.u() - 4, $$1.v() - 1, $$1.w() - 4), new jd($$1.u() + 4, $$1.v() + 32, $$1.w() + 4))) {
            boolean $$4 = $$3.a($$1, 2.5);
            if (!$$4 && !$$3.a($$1, 3.5)) continue;
            if ($$3.v() < $$1.v()) {
                if ($$4) {
                    this.a($$2, $$3, dga.F.o());
                    continue;
                }
                if ($$3.v() >= $$1.v()) continue;
                this.a($$2, $$3, dga.fz.o());
                continue;
            }
            if ($$3.v() > $$1.v()) {
                this.a($$2, $$3, dga.a.o());
                continue;
            }
            if (!$$4) {
                this.a($$2, $$3, dga.F.o());
                continue;
            }
            if (this.ap) {
                this.a($$2, new jd($$3), dga.fx.o());
                continue;
            }
            this.a($$2, new jd($$3), dga.a.o());
        }
        for (int $$5 = 0; $$5 < 4; ++$$5) {
            this.a($$2, $$1.b($$5), dga.F.o());
        }
        jd $$6 = $$1.b(2);
        for (ji $$7 : ji.c.a) {
            this.a($$2, $$6.a($$7), (dtc)dga.cq.o().a(dpb.g, $$7));
        }
        return true;
    }
}

