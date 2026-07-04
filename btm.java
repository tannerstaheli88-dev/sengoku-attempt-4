/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Sets;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Stream;
import javax.annotation.Nullable;

public class btm
extends bsr {
    private static final int c = 2;
    private static final double d = 3.0;
    private static final double e = 15.0;
    private int f;
    public long b;
    private int g;
    private boolean h;
    @Nullable
    private aqv i;
    private final Set<bsr> j = Sets.newHashSet();
    private int k;

    public btm(bsx<? extends btm> $$0, dcw $$1) {
        super($$0, $$1);
        this.au = true;
        this.f = 2;
        this.b = this.ah.g();
        this.g = this.ah.a(3) + 1;
    }

    public void a(boolean $$0) {
        this.h = $$0;
    }

    @Override
    public avq de() {
        return avq.d;
    }

    @Nullable
    public aqv p() {
        return this.i;
    }

    public void b(@Nullable aqv $$0) {
        this.i = $$0;
    }

    private void v() {
        jd $$0 = this.w();
        dtc $$1 = this.dO().a_($$0);
        if ($$1.a(dga.ss)) {
            ((dkn)$$1.b()).d($$1, this.dO(), $$0);
        }
    }

    @Override
    public void l() {
        super.l();
        if (this.f == 2) {
            if (this.dO().x_()) {
                this.dO().a(this.dt(), this.dv(), this.dz(), avp.nW, avq.d, 10000.0f, 0.8f + this.ah.i() * 0.2f, false);
                this.dO().a(this.dt(), this.dv(), this.dz(), avp.nV, avq.d, 2.0f, 0.5f + this.ah.i() * 0.2f, false);
            } else {
                bqo $$02 = this.dO().al();
                if ($$02 == bqo.c || $$02 == bqo.d) {
                    this.b(4);
                }
                this.v();
                btm.b(this.dO(), this.w());
                this.a(dxz.G);
            }
        }
        --this.f;
        if (this.f < 0) {
            if (this.g == 0) {
                if (this.dO() instanceof aqu) {
                    List<bsr> $$1 = this.dO().a((bsr)this, new ewx(this.dt() - 15.0, this.dv() - 15.0, this.dz() - 15.0, this.dt() + 15.0, this.dv() + 6.0 + 15.0, this.dz() + 15.0), (? super bsr $$0) -> $$0.bE() && !this.j.contains($$0));
                    for (aqv $$2 : ((aqu)this.dO()).a((? super aqv $$0) -> $$0.f(this) < 256.0f)) {
                        an.V.a($$2, this, $$1);
                    }
                }
                this.aq();
            } else if (this.f < -this.ah.a(10)) {
                --this.g;
                this.f = 1;
                this.b = this.ah.g();
                this.b(0);
            }
        }
        if (this.f >= 0) {
            if (!(this.dO() instanceof aqu)) {
                this.dO().c(2);
            } else if (!this.h) {
                List<bsr> $$3 = this.dO().a((bsr)this, new ewx(this.dt() - 3.0, this.dv() - 3.0, this.dz() - 3.0, this.dt() + 3.0, this.dv() + 6.0 + 3.0, this.dz() + 3.0), bsr::bE);
                for (bsr $$4 : $$3) {
                    $$4.a((aqu)this.dO(), this);
                }
                this.j.addAll($$3);
                if (this.i != null) {
                    an.F.a(this.i, $$3);
                }
            }
        }
    }

    private jd w() {
        exc $$0 = this.dm();
        return jd.a($$0.c, $$0.d - 1.0E-6, $$0.e);
    }

    private void b(int $$0) {
        if (this.h || this.dO().B || !this.dO().ab().b(dcs.b)) {
            return;
        }
        jd $$1 = this.do();
        dtc $$2 = dfl.a(this.dO(), $$1);
        if (this.dO().a_($$1).i() && $$2.a((dcz)this.dO(), $$1)) {
            this.dO().b($$1, $$2);
            ++this.k;
        }
        for (int $$3 = 0; $$3 < $$0; ++$$3) {
            jd $$4 = $$1.b(this.ah.a(3) - 1, this.ah.a(3) - 1, this.ah.a(3) - 1);
            $$2 = dfl.a(this.dO(), $$4);
            if (!this.dO().a_($$4).i() || !$$2.a((dcz)this.dO(), $$4)) continue;
            this.dO().b($$4, $$2);
            ++this.k;
        }
    }

    private static void b(dcw $$0, jd $$1) {
        dtc $$6;
        jd $$5;
        dtc $$2 = $$0.a_($$1);
        if ($$2.a(dga.ss)) {
            jd $$3 = $$1.a($$2.c(dkn.a).g());
            dtc $$4 = $$0.a_($$3);
        } else {
            $$5 = $$1;
            $$6 = $$2;
        }
        if (!($$6.b() instanceof dpe)) {
            return;
        }
        $$0.b($$5, dpe.c($$0.a_($$5)));
        jd.a $$7 = $$1.k();
        int $$8 = $$0.z.a(3) + 3;
        for (int $$9 = 0; $$9 < $$8; ++$$9) {
            int $$10 = $$0.z.a(8) + 1;
            btm.a($$0, $$5, $$7, $$10);
        }
    }

    private static void a(dcw $$0, jd $$1, jd.a $$2, int $$3) {
        Optional<jd> $$5;
        $$2.g($$1);
        for (int $$4 = 0; $$4 < $$3 && !($$5 = btm.c($$0, $$2)).isEmpty(); ++$$4) {
            $$2.g($$5.get());
        }
    }

    private static Optional<jd> c(dcw $$0, jd $$1) {
        for (jd $$22 : jd.a($$0.z, 10, $$1, 1)) {
            dtc $$3 = $$0.a_($$22);
            if (!($$3.b() instanceof dpe)) continue;
            dpe.b($$3).ifPresent($$2 -> $$0.b($$22, (dtc)$$2));
            $$0.c(3002, $$22, -1);
            return Optional.of($$22);
        }
        return Optional.empty();
    }

    @Override
    public boolean a(double $$0) {
        double $$1 = 64.0 * btm.cD();
        return $$0 < $$1 * $$1;
    }

    @Override
    protected void a(aka.a $$0) {
    }

    @Override
    protected void a(ub $$0) {
    }

    @Override
    protected void b(ub $$0) {
    }

    public int s() {
        return this.k;
    }

    public Stream<bsr> t() {
        return this.j.stream().filter(bsr::bE);
    }
}

