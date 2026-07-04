/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import java.util.Objects;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class aqw {
    private static final Logger a = LogUtils.getLogger();
    protected aqu c;
    protected final aqv d;
    private dct b = dct.e;
    @Nullable
    private dct e;
    private boolean f;
    private int g;
    private jd h = jd.c;
    private int i;
    private boolean j;
    private jd k = jd.c;
    private int l;
    private int m = -1;

    public aqw(aqv $$0) {
        this.d = $$0;
        this.c = $$0.A();
    }

    public boolean a(dct $$0) {
        if ($$0 == this.b) {
            return false;
        }
        this.a($$0, this.e);
        this.d.z();
        this.d.d.ah().a(new aea(aea.a.c, this.d));
        this.c.e();
        if ($$0 == dct.b) {
            this.d.gC();
        }
        return true;
    }

    protected void a(dct $$0, @Nullable dct $$1) {
        this.e = $$1;
        this.b = $$0;
        $$0.a(this.d.fZ());
    }

    public dct b() {
        return this.b;
    }

    @Nullable
    public dct c() {
        return this.e;
    }

    public boolean d() {
        return this.b.h();
    }

    public boolean e() {
        return this.b.g();
    }

    public void a() {
        ++this.i;
        if (this.j) {
            dtc $$0 = this.c.a_(this.k);
            if ($$0.i()) {
                this.j = false;
            } else {
                float $$1 = this.a($$0, this.k, this.l);
                if ($$1 >= 1.0f) {
                    this.j = false;
                    this.a(this.k);
                }
            }
        } else if (this.f) {
            dtc $$2 = this.c.a_(this.h);
            if ($$2.i()) {
                this.c.a(this.d.an(), this.h, -1);
                this.m = -1;
                this.f = false;
            } else {
                this.a($$2, this.h, this.g);
            }
        }
    }

    private float a(dtc $$0, jd $$1, int $$2) {
        int $$3 = this.i - $$2;
        float $$4 = $$0.a(this.d, this.d.dO(), $$1) * (float)($$3 + 1);
        int $$5 = (int)($$4 * 10.0f);
        if ($$5 != this.m) {
            this.c.a(this.d.an(), $$1, $$5);
            this.m = $$5;
        }
        return $$4;
    }

    private void a(jd $$0, boolean $$1, int $$2, String $$3) {
    }

    public void a(jd $$02, ahm.a $$1, ji $$2, int $$3, int $$4) {
        if (!this.d.a($$02, 1.0)) {
            this.a($$02, false, $$4, "too far");
            return;
        }
        if ($$02.v() >= $$3) {
            this.d.c.b(new acd($$02, this.c.a_($$02)));
            this.a($$02, false, $$4, "too high");
            return;
        }
        if ($$1 == ahm.a.a) {
            if (!this.c.a((cmx)this.d, $$02)) {
                this.d.c.b(new acd($$02, this.c.a_($$02)));
                this.a($$02, false, $$4, "may not interact");
                return;
            }
            if (this.e()) {
                this.a($$02, $$4, "creative destroy");
                return;
            }
            if (this.d.a((dcw)this.c, $$02, this.b)) {
                this.d.c.b(new acd($$02, this.c.a_($$02)));
                this.a($$02, false, $$4, "block action restricted");
                return;
            }
            this.g = this.i;
            float $$5 = 1.0f;
            dtc $$6 = this.c.a_($$02);
            if (!$$6.i()) {
                dae.a(this.c, this.d.eT(), this.d, this.d, bsy.a, exc.b($$02), $$6, $$0 -> this.d.a((cul)$$0, bsy.a));
                $$6.a((dcw)this.c, $$02, this.d);
                $$5 = $$6.a(this.d, this.d.dO(), $$02);
            }
            if (!$$6.i() && $$5 >= 1.0f) {
                this.a($$02, $$4, "insta mine");
            } else {
                if (this.f) {
                    this.d.c.b(new acd(this.h, this.c.a_(this.h)));
                    this.a($$02, false, $$4, "abort destroying since another started (client insta mine, server disagreed)");
                }
                this.f = true;
                this.h = $$02.j();
                int $$7 = (int)($$5 * 10.0f);
                this.c.a(this.d.an(), $$02, $$7);
                this.a($$02, true, $$4, "actual start of destroying");
                this.m = $$7;
            }
        } else if ($$1 == ahm.a.c) {
            if ($$02.equals(this.h)) {
                int $$8 = this.i - this.g;
                dtc $$9 = this.c.a_($$02);
                if (!$$9.i()) {
                    float $$10 = $$9.a(this.d, this.d.dO(), $$02) * (float)($$8 + 1);
                    if ($$10 >= 0.7f) {
                        this.f = false;
                        this.c.a(this.d.an(), $$02, -1);
                        this.a($$02, $$4, "destroyed");
                        return;
                    }
                    if (!this.j) {
                        this.f = false;
                        this.j = true;
                        this.k = $$02;
                        this.l = this.g;
                    }
                }
            }
            this.a($$02, true, $$4, "stopped destroying");
        } else if ($$1 == ahm.a.b) {
            this.f = false;
            if (!Objects.equals(this.h, $$02)) {
                a.warn("Mismatch in destroy block pos: {} {}", (Object)this.h, (Object)$$02);
                this.c.a(this.d.an(), this.h, -1);
                this.a($$02, true, $$4, "aborted mismatched destroying");
            }
            this.c.a(this.d.an(), $$02, -1);
            this.a($$02, true, $$4, "aborted destroying");
        }
    }

    public void a(jd $$0, int $$1, String $$2) {
        if (this.a($$0)) {
            this.a($$0, true, $$1, $$2);
        } else {
            this.d.c.b(new acd($$0, this.c.a_($$0)));
            this.a($$0, false, $$1, $$2);
        }
    }

    public boolean a(jd $$0) {
        dtc $$1 = this.c.a_($$0);
        if (!this.d.eT().g().a($$1, (dcw)this.c, $$0, (cmx)this.d)) {
            return false;
        }
        dqh $$2 = this.c.c_($$0);
        dfy $$3 = $$1.b();
        if ($$3 instanceof djg && !this.d.gv()) {
            this.c.a($$0, $$1, $$1, 3);
            return false;
        }
        if (this.d.a((dcw)this.c, $$0, this.b)) {
            return false;
        }
        dtc $$4 = $$3.a((dcw)this.c, $$0, $$1, this.d);
        boolean $$5 = this.c.a($$0, false);
        if ($$5) {
            $$3.a((dcx)this.c, $$0, $$4);
        }
        if (this.e()) {
            return true;
        }
        cuq $$6 = this.d.eT();
        cuq $$7 = $$6.s();
        boolean $$8 = this.d.d($$4);
        $$6.a((dcw)this.c, $$4, $$0, this.d);
        if ($$5 && $$8) {
            $$3.a(this.c, this.d, $$0, $$4, $$2, $$7);
        }
        return true;
    }

    public bqr a(aqv $$0, dcw $$1, cuq $$2, bqq $$3) {
        if (this.b == dct.d) {
            return bqr.e;
        }
        if ($$0.gt().a($$2.g())) {
            return bqr.e;
        }
        int $$4 = $$2.H();
        int $$5 = $$2.n();
        bqs<cuq> $$6 = $$2.a($$1, (cmx)$$0, $$3);
        cuq $$7 = $$6.b();
        if ($$7 == $$2 && $$7.H() == $$4 && $$7.a($$0) <= 0 && $$7.n() == $$5) {
            return $$6.a();
        }
        if ($$6.a() == bqr.f && $$7.a($$0) > 0 && !$$0.fr()) {
            return $$6.a();
        }
        if ($$2 != $$7) {
            $$0.a($$3, $$7);
        }
        if ($$7.e()) {
            $$0.a($$3, cuq.l);
        }
        if (!$$0.fr()) {
            $$0.cc.b();
        }
        return $$6.a();
    }

    public bqr a(aqv $$0, dcw $$1, cuq $$2, bqq $$3, ewy $$4) {
        bqr $$16;
        jd $$5 = $$4.a();
        dtc $$6 = $$1.a_($$5);
        if (!$$6.b().a($$1.J())) {
            return bqr.f;
        }
        if (this.b == dct.d) {
            bqv $$7 = $$6.b($$1, $$5);
            if ($$7 != null) {
                $$0.a($$7);
                return bqr.a;
            }
            return bqr.e;
        }
        boolean $$8 = !$$0.eT().e() || !$$0.eU().e();
        boolean $$9 = $$0.fN() && $$8;
        cuq $$10 = $$2.s();
        if (!$$9) {
            bqr $$12;
            bqt $$11 = $$6.a($$0.b($$3), $$1, $$0, $$3, $$4);
            if ($$11.a()) {
                an.N.a($$0, $$5, $$10);
                return $$11.b();
            }
            if ($$11 == bqt.d && $$3 == bqq.a && ($$12 = $$6.a($$1, $$0, $$4)).a()) {
                an.O.a($$0, $$5);
                return $$12;
            }
        }
        if ($$2.e() || $$0.gt().a($$2.g())) {
            return bqr.e;
        }
        cyf $$13 = new cyf($$0, $$3, $$4);
        if (this.e()) {
            int $$14 = $$2.H();
            bqr $$15 = $$2.a($$13);
            $$2.e($$14);
        } else {
            $$16 = $$2.a($$13);
        }
        if ($$16.a()) {
            an.N.a($$0, $$5, $$10);
        }
        return $$16;
    }

    public void a(aqu $$0) {
        this.c = $$0;
    }
}

