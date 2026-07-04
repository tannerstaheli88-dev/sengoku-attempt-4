/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Lists;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Predicate;
import javax.annotation.Nullable;

public abstract class coj
extends cke {
    protected static final ajw<Boolean> c = aka.a(coj.class, ajy.k);
    static final Predicate<cjh> b = $$0 -> !$$0.y() && $$0.bE() && cuq.a($$0.p(), coi.a($$0.dQ().b(lu.d)));
    @Nullable
    protected coi d;
    private int e;
    private boolean cc;
    private int cd;

    protected coj(bsx<? extends coj> $$0, dcw $$1) {
        super((bsx<? extends cke>)$$0, $$1);
    }

    @Override
    protected void B() {
        super.B();
        this.bW.a(1, new b(this, this));
        this.bW.a(3, new cbg<coj>(this));
        this.bW.a(4, new d(this, 1.05f, 1));
        this.bW.a(5, new c(this));
    }

    @Override
    protected void a(aka.a $$0) {
        super.a($$0);
        $$0.a(c, false);
    }

    public abstract void a(aqu var1, int var2, boolean var3);

    public boolean gx() {
        return this.cc;
    }

    public void A(boolean $$0) {
        this.cc = $$0;
    }

    @Override
    public void m_() {
        if (this.dO() instanceof aqu && this.bE()) {
            coi $$0 = this.gy();
            if (this.gx()) {
                if ($$0 == null) {
                    coi $$1;
                    if (this.dO().Z() % 20L == 0L && ($$1 = ((aqu)this.dO()).d(this.do())) != null && cok.a(this, $$1)) {
                        $$1.a($$1.k(), this, null, true);
                    }
                } else {
                    btn $$2 = this.p();
                    if ($$2 != null && ($$2.am() == bsx.by || $$2.am() == bsx.af)) {
                        this.bf = 0;
                    }
                }
            }
        }
        super.m_();
    }

    @Override
    protected void gp() {
        this.bf += 2;
    }

    @Override
    public void a(brk $$0) {
        if (this.dO() instanceof aqu) {
            bsr $$1 = $$0.d();
            coi $$2 = this.gy();
            if ($$2 != null) {
                if (this.go()) {
                    $$2.c(this.gC());
                }
                if ($$1 != null && $$1.am() == bsx.by) {
                    $$2.a($$1);
                }
                $$2.a(this, false);
            }
        }
        super.a($$0);
    }

    @Override
    public boolean gr() {
        return !this.gB();
    }

    public void a(@Nullable coi $$0) {
        this.d = $$0;
    }

    @Nullable
    public coi gy() {
        return this.d;
    }

    public boolean gz() {
        cuq $$0 = this.a(bsy.f);
        boolean $$1 = !$$0.e() && cuq.a($$0, coi.a(this.dQ().b(lu.d)));
        boolean $$2 = this.go();
        return $$1 && $$2;
    }

    /*
     * WARNING - void declaration
     */
    public boolean gA() {
        void $$1;
        dcw dcw2 = this.dO();
        if (!(dcw2 instanceof aqu)) {
            return false;
        }
        aqu $$0 = (aqu)dcw2;
        return this.gy() != null || $$1.d(this.do()) != null;
    }

    public boolean gB() {
        return this.gy() != null && this.gy().u();
    }

    public void b(int $$0) {
        this.e = $$0;
    }

    public int gC() {
        return this.e;
    }

    public boolean gD() {
        return this.ao.a(c);
    }

    public void B(boolean $$0) {
        this.ao.a(c, $$0);
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        $$0.a("Wave", this.e);
        $$0.a("CanJoinRaid", this.cc);
        if (this.d != null) {
            $$0.a("RaidId", this.d.t());
        }
    }

    @Override
    public void a(ub $$0) {
        super.a($$0);
        this.e = $$0.h("Wave");
        this.cc = $$0.q("CanJoinRaid");
        if ($$0.b("RaidId", 3)) {
            if (this.dO() instanceof aqu) {
                this.d = ((aqu)this.dO()).z().a($$0.h("RaidId"));
            }
            if (this.d != null) {
                this.d.a(this.e, this, false);
                if (this.go()) {
                    this.d.a(this.e, this);
                }
            }
        }
    }

    @Override
    protected void b(cjh $$0) {
        boolean $$2;
        cuq $$1 = $$0.p();
        boolean bl2 = $$2 = this.gB() && this.gy().b(this.gC()) != null;
        if (this.gB() && !$$2 && cuq.a($$1, coi.a(this.dQ().b(lu.d)))) {
            bsy $$3 = bsy.f;
            cuq $$4 = this.a($$3);
            double $$5 = this.f($$3);
            if (!$$4.e() && (double)Math.max(this.ah.i() - 0.1f, 0.0f) < $$5) {
                this.b($$4);
            }
            this.a($$0);
            this.a($$3, $$1);
            this.a((bsr)$$0, $$1.H());
            $$0.aq();
            this.gy().a(this.gC(), this);
            this.x(true);
        } else {
            super.b($$0);
        }
    }

    @Override
    public boolean h(double $$0) {
        if (this.gy() == null) {
            return super.h($$0);
        }
        return false;
    }

    @Override
    public boolean Y() {
        return super.Y() || this.gy() != null;
    }

    public int gE() {
        return this.cd;
    }

    public void c(int $$0) {
        this.cd = $$0;
    }

    @Override
    public boolean a(brk $$0, float $$1) {
        if (this.gB()) {
            this.gy().p();
        }
        return super.a($$0, $$1);
    }

    @Override
    @Nullable
    public buh a(ddl $$0, bqp $$1, btr $$2, @Nullable buh $$3) {
        this.A(this.am() != bsx.bo || $$2 != btr.a);
        return super.a($$0, $$1, $$2, $$3);
    }

    public abstract avo ai_();

    public class b<T extends coj>
    extends cam {
        private final T a;

        /*
         * WARNING - Possible parameter corruption
         */
        public b(T $$1) {
            this.a = $$1;
            this.a(EnumSet.of(cam.a.a));
        }

        @Override
        public boolean b() {
            List<cjh> $$2;
            coi $$0 = ((coj)this.a).gy();
            if (!((coj)this.a).gB() || ((coj)this.a).gy().a() || !((cke)this.a).gl() || cuq.a(((btp)this.a).a(bsy.f), coi.a(((bsr)this.a).dQ().b(lu.d)))) {
                return false;
            }
            coj $$1 = $$0.b(((coj)this.a).gC());
            if (!($$1 != null && $$1.bE() || ($$2 = ((bsr)this.a).dO().a(cjh.class, ((bsr)this.a).cK().c(16.0, 8.0, 16.0), b)).isEmpty())) {
                return ((btp)this.a).N().a((bsr)$$2.get(0), (double)1.15f);
            }
            return false;
        }

        @Override
        public void a() {
            List<cjh> $$0;
            if (((btp)this.a).N().h().a(((bsr)this.a).dm(), 1.414) && !($$0 = ((bsr)this.a).dO().a(cjh.class, ((bsr)this.a).cK().c(4.0, 4.0, 4.0), b)).isEmpty()) {
                ((coj)this.a).b($$0.get(0));
            }
        }
    }

    static class d
    extends cam {
        private final coj a;
        private final double b;
        private jd c;
        private final List<jd> d = Lists.newArrayList();
        private final int e;
        private boolean f;

        public d(coj $$0, double $$1, int $$2) {
            this.a = $$0;
            this.b = $$1;
            this.e = $$2;
            this.a(EnumSet.of(cam.a.a));
        }

        @Override
        public boolean b() {
            this.k();
            return this.h() && this.i() && this.a.p() == null;
        }

        private boolean h() {
            return this.a.gB() && !this.a.gy().a();
        }

        private boolean i() {
            aqu $$02 = (aqu)this.a.dO();
            jd $$1 = this.a.do();
            Optional<jd> $$2 = $$02.y().a($$0 -> $$0.a(cew.n), this::a, ces.b.c, $$1, 48, this.a.ah);
            if ($$2.isEmpty()) {
                return false;
            }
            this.c = $$2.get().j();
            return true;
        }

        @Override
        public boolean c() {
            if (this.a.N().l()) {
                return false;
            }
            return this.a.p() == null && !this.c.a(this.a.dm(), (double)(this.a.dj() + (float)this.e)) && !this.f;
        }

        @Override
        public void e() {
            if (this.c.a(this.a.dm(), (double)this.e)) {
                this.d.add(this.c);
            }
        }

        @Override
        public void d() {
            super.d();
            this.a.o(0);
            this.a.N().a((double)this.c.u(), (double)this.c.v(), (double)this.c.w(), this.b);
            this.f = false;
        }

        @Override
        public void a() {
            if (this.a.N().l()) {
                exc $$0 = exc.c(this.c);
                exc $$1 = cej.a((btw)this.a, 16, 7, $$0, 0.3141592741012573);
                if ($$1 == null) {
                    $$1 = cej.a((btw)this.a, 8, 7, $$0, 1.5707963705062866);
                }
                if ($$1 == null) {
                    this.f = true;
                    return;
                }
                this.a.N().a($$1.c, $$1.d, $$1.e, this.b);
            }
        }

        private boolean a(jd $$0) {
            for (jd $$1 : this.d) {
                if (!Objects.equals($$0, $$1)) continue;
                return false;
            }
            return true;
        }

        private void k() {
            if (this.d.size() > 2) {
                this.d.remove(0);
            }
        }
    }

    public class c
    extends cam {
        private final coj b;

        c(coj $$1) {
            this.b = $$1;
            this.a(EnumSet.of(cam.a.a));
        }

        @Override
        public boolean b() {
            coi $$0 = this.b.gy();
            return this.b.bE() && this.b.p() == null && $$0 != null && $$0.f();
        }

        @Override
        public void d() {
            this.b.B(true);
            super.d();
        }

        @Override
        public void e() {
            this.b.B(false);
            super.e();
        }

        @Override
        public void a() {
            if (!this.b.aX() && this.b.ah.a(this.a(100)) == 0) {
                coj.this.b(coj.this.ai_());
            }
            if (!this.b.bS() && this.b.ah.a(this.a(50)) == 0) {
                this.b.L().a();
            }
            super.a();
        }
    }

    protected class a
    extends cam {
        private final coj b;
        private final float c;
        public final cef a = cef.b().a(8.0).d().e();

        public a(coj $$0, cjk $$1, float $$2) {
            this.b = $$1;
            this.c = $$2 * $$2;
            this.a(EnumSet.of(cam.a.a, cam.a.b));
        }

        @Override
        public boolean b() {
            btn $$0 = this.b.ei();
            return this.b.gy() == null && this.b.gt() && this.b.p() != null && !this.b.gb() && ($$0 == null || $$0.am() != bsx.by);
        }

        @Override
        public void d() {
            super.d();
            this.b.N().n();
            List<coj> $$0 = this.b.dO().a(coj.class, this.a, this.b, this.b.cK().c(8.0, 8.0, 8.0));
            for (coj $$1 : $$0) {
                $$1.h(this.b.p());
            }
        }

        @Override
        public void e() {
            super.e();
            btn $$0 = this.b.p();
            if ($$0 != null) {
                List<coj> $$1 = this.b.dO().a(coj.class, this.a, this.b, this.b.cK().c(8.0, 8.0, 8.0));
                for (coj $$2 : $$1) {
                    $$2.h($$0);
                    $$2.w(true);
                }
                this.b.w(true);
            }
        }

        @Override
        public boolean V_() {
            return true;
        }

        @Override
        public void a() {
            btn $$0 = this.b.p();
            if ($$0 == null) {
                return;
            }
            if (this.b.g((bsr)$$0) > (double)this.c) {
                this.b.I().a($$0, 30.0f, 30.0f);
                if (this.b.ah.a(50) == 0) {
                    this.b.S();
                }
            } else {
                this.b.w(true);
            }
            super.a();
        }
    }
}

