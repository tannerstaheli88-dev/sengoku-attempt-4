/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.List;
import javax.annotation.Nullable;

public class cah
extends cam {
    private int a;
    private final btw b;
    @Nullable
    private cmx c;
    private bzv d;

    public cah(btw $$0) {
        this.b = $$0;
    }

    @Override
    public boolean b() {
        List<cov> $$0 = this.b.dO().a(cov.class, this.b.cK().g(5.0));
        boolean $$1 = false;
        for (cov $$2 : $$0) {
            btn $$3 = $$2.cQ();
            if (!($$3 instanceof cmx) || !(ayo.e(((cmx)$$3).bo) > 0.0f) && !(ayo.e(((cmx)$$3).bq) > 0.0f)) continue;
            $$1 = true;
            break;
        }
        return this.c != null && (ayo.e(this.c.bo) > 0.0f || ayo.e(this.c.bq) > 0.0f) || $$1;
    }

    @Override
    public boolean U_() {
        return true;
    }

    @Override
    public boolean c() {
        return this.c != null && this.c.bS() && (ayo.e(this.c.bo) > 0.0f || ayo.e(this.c.bq) > 0.0f);
    }

    @Override
    public void d() {
        List<cov> $$0 = this.b.dO().a(cov.class, this.b.cK().g(5.0));
        for (cov $$1 : $$0) {
            cmx $$2;
            btn btn2 = $$1.cQ();
            if (!(btn2 instanceof cmx)) continue;
            this.c = $$2 = (cmx)btn2;
            break;
        }
        this.a = 0;
        this.d = bzv.a;
    }

    @Override
    public void e() {
        this.c = null;
    }

    @Override
    public void a() {
        boolean $$0;
        boolean bl2 = $$0 = ayo.e(this.c.bo) > 0.0f || ayo.e(this.c.bq) > 0.0f;
        float $$1 = this.d == bzv.b ? ($$0 ? 0.01f : 0.0f) : 0.015f;
        this.b.a($$1, new exc(this.b.bo, this.b.bp, this.b.bq));
        this.b.a(bts.a, this.b.dr());
        if (--this.a > 0) {
            return;
        }
        this.a = this.a(10);
        if (this.d == bzv.a) {
            jd $$2 = this.c.do().a(this.c.cH().g());
            $$2 = $$2.b(0, -1, 0);
            this.b.N().a((double)$$2.u(), (double)$$2.v(), (double)$$2.w(), 1.0);
            if (this.b.f((bsr)this.c) < 4.0f) {
                this.a = 0;
                this.d = bzv.b;
            }
        } else if (this.d == bzv.b) {
            ji $$3 = this.c.cI();
            jd $$4 = this.c.do().a($$3, 10);
            this.b.N().a((double)$$4.u(), (double)($$4.v() - 1), (double)$$4.w(), 1.0);
            if (this.b.f((bsr)this.c) > 12.0f) {
                this.a = 0;
                this.d = bzv.a;
            }
        }
    }
}

