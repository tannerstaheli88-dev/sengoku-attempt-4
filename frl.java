/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.Lists
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Optional;

public class frl
extends frh {
    private static final wz a = wz.c("options.videoTitle");
    private static final wz u = wz.c("options.graphics.fabulous").a(n.u);
    private static final wz v = wz.a("options.graphics.warning.message", u, u);
    private static final wz w = wz.c("options.graphics.warning.title").a(n.m);
    private static final wz x = wz.c("options.graphics.warning.accept");
    private static final wz y = wz.c("options.graphics.warning.cancel");
    private final get z;
    private final int A;

    private static fgr<?>[] a(fgs $$0) {
        return new fgr[]{$$0.j(), $$0.e(), $$0.l(), $$0.f(), $$0.k(), $$0.h(), $$0.N(), $$0.ab(), $$0.aq(), $$0.D(), $$0.ap(), $$0.i(), $$0.aa(), $$0.ar(), $$0.C(), $$0.O(), $$0.aj(), $$0.g(), $$0.ak(), $$0.af(), $$0.am(), $$0.an(), $$0.p()};
    }

    public frl(fod $$0, fgo $$1, fgs $$2) {
        super($$0, $$2, a);
        this.z = $$1.ai();
        this.z.i();
        if ($$2.j().c() == fgh.c) {
            this.z.e();
        }
        this.A = $$2.C().c();
    }

    @Override
    protected void m() {
        int $$5;
        int $$0 = -1;
        fam $$12 = this.l.aM();
        fah $$22 = $$12.u();
        if ($$22 == null) {
            int $$3 = -1;
        } else {
            Optional<fal> $$4 = $$12.g();
            $$5 = $$4.map($$22::a).orElse(-1);
        }
        fgr<Integer> $$6 = new fgr<Integer>("options.fullscreen.resolution", fgr.a(), ($$1, $$2) -> {
            if ($$22 == null) {
                return wz.c("options.fullscreen.unavailable");
            }
            if ($$2 == -1) {
                return fgs.a($$1, wz.c("options.fullscreen.current"));
            }
            fal $$3 = $$22.a((int)$$2);
            return fgs.a($$1, wz.a("options.fullscreen.entry", $$3.a(), $$3.b(), $$3.f(), $$3.c() + $$3.d() + $$3.e()));
        }, new fgr.f(-1, $$22 != null ? $$22.e() - 1 : -1), $$5, $$2 -> {
            if ($$22 == null) {
                return;
            }
            $$12.a($$2 == -1 ? Optional.empty() : Optional.of($$22.a((int)$$2)));
        });
        this.r.a((fgr<?>)$$6);
        this.r.a((fgr<?>)this.c.E());
        this.r.a(frl.a(this.c));
    }

    @Override
    public void d() {
        this.l.aM().h();
        super.d();
    }

    @Override
    public void j() {
        if (this.c.C().c() != this.A) {
            this.l.b(this.c.C().c());
            this.l.R();
        }
        super.j();
    }

    @Override
    public boolean a(double $$02, double $$1, int $$2) {
        if (super.a($$02, $$1, $$2)) {
            if (this.z.g()) {
                String $$6;
                String $$5;
                ArrayList $$3 = Lists.newArrayList((Object[])new wz[]{v, wy.s});
                String $$4 = this.z.j();
                if ($$4 != null) {
                    $$3.add(wy.s);
                    $$3.add(wz.a("options.graphics.warning.renderer", new Object[]{$$4}).a(n.h));
                }
                if (($$5 = this.z.l()) != null) {
                    $$3.add(wy.s);
                    $$3.add(wz.a("options.graphics.warning.vendor", new Object[]{$$5}).a(n.h));
                }
                if (($$6 = this.z.k()) != null) {
                    $$3.add(wy.s);
                    $$3.add(wz.a("options.graphics.warning.version", new Object[]{$$6}).a(n.h));
                }
                this.l.a(new frk(w, $$3, (ImmutableList<frk.a>)ImmutableList.of((Object)new frk.a(x, $$0 -> {
                    this.c.j().a(fgh.c);
                    fgo.Q().f.f();
                    this.z.e();
                    this.l.a(this);
                }), (Object)new frk.a(y, $$0 -> {
                    this.z.f();
                    this.l.a(this);
                }))));
            }
            return true;
        }
        return false;
    }

    @Override
    public boolean a(double $$0, double $$1, double $$2, double $$3) {
        if (fod.r()) {
            fgr<Integer> $$4 = this.c.aq();
            fgr.n<Integer> n2 = $$4.e();
            if (n2 instanceof fgr.c) {
                fit $$9;
                fgr.c $$5 = (fgr.c)n2;
                int $$6 = $$4.c();
                int $$7 = $$6 == 0 ? $$5.b() + 1 : $$6;
                int $$8 = $$7 + (int)Math.signum($$3);
                if ($$8 != 0 && $$8 <= $$5.b() && $$8 >= $$5.d() && ($$9 = (fit)this.r.b($$4)) != null) {
                    $$4.a($$8);
                    $$9.a(Integer.valueOf($$8));
                    this.r.b(0.0);
                    return true;
                }
            }
            return false;
        }
        return super.a($$0, $$1, $$2, $$3);
    }
}

