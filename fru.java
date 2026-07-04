/*
 * Decompiled with CFR 0.152.
 */
import java.util.Objects;

public class fru
extends fji<a> {
    static final akr a = akr.b("transferable_list/select_highlighted");
    static final akr m = akr.b("transferable_list/select");
    static final akr n = akr.b("transferable_list/unselect_highlighted");
    static final akr o = akr.b("transferable_list/unselect");
    static final akr p = akr.b("transferable_list/move_up_highlighted");
    static final akr q = akr.b("transferable_list/move_up");
    static final akr r = akr.b("transferable_list/move_down_highlighted");
    static final akr s = akr.b("transferable_list/move_down");
    static final wz u = wz.c("pack.incompatible");
    static final wz v = wz.c("pack.incompatible.confirm.title");
    private final wz w;
    final frt x;

    public fru(fgo $$0, frt $$1, int $$2, int $$3, wz $$4) {
        super($$0, $$2, $$3, 33, 36);
        this.x = $$1;
        this.w = $$4;
        this.e = false;
        Objects.requireNonNull($$0.h);
        this.a(true, (int)(9.0f * 1.5f));
    }

    @Override
    protected void a(fhz $$0, int $$1, int $$2) {
        xn $$3 = wz.i().b(this.w).a(n.t, n.r);
        $$0.a(this.c.h, (wz)$$3, $$1 + this.g / 2 - this.c.h.a($$3) / 2, Math.min(this.E() + 3, $$2), -1, false);
    }

    @Override
    public int b() {
        return this.g;
    }

    @Override
    protected int q() {
        return this.F() - 6;
    }

    @Override
    protected void a(fhz $$0, int $$1, int $$2, int $$3, int $$4, int $$5) {
        if (this.m()) {
            int $$6 = 2;
            int $$7 = this.s() - 2;
            int $$8 = this.F() - 6 - 1;
            int $$9 = $$1 - 2;
            int $$10 = $$1 + $$3 + 2;
            $$0.a($$7, $$9, $$8, $$10, $$4);
            $$0.a($$7 + 1, $$9 + 1, $$8 - 1, $$10 - 1, $$5);
        } else {
            super.a($$0, $$1, $$2, $$3, $$4, $$5);
        }
    }

    @Override
    public boolean a(int $$0, int $$1, int $$2) {
        if (this.h() != null) {
            switch ($$0) {
                case 32: 
                case 257: {
                    ((a)this.h()).c();
                    return true;
                }
            }
            if (fod.s()) {
                switch ($$0) {
                    case 265: {
                        ((a)this.h()).e();
                        return true;
                    }
                    case 264: {
                        ((a)this.h()).f();
                        return true;
                    }
                }
            }
        }
        return super.a($$0, $$1, $$2);
    }

    public static class a
    extends fji.a<a> {
        private static final int b = 157;
        private static final int c = 157;
        private static final String d = "...";
        private final fru e;
        protected final fgo a;
        private final frs.a f;
        private final aya g;
        private final fjf h;
        private final aya i;
        private final fjf j;

        public a(fgo $$0, fru $$1, frs.a $$2) {
            this.a = $$0;
            this.f = $$2;
            this.e = $$1;
            this.g = fru$a.a($$0, $$2.d());
            this.h = fru$a.b($$0, $$2.g());
            this.i = fru$a.a($$0, u);
            this.j = fru$a.b($$0, $$2.b().b());
        }

        private static aya a(fgo $$0, wz $$1) {
            int $$2 = $$0.h.a($$1);
            if ($$2 > 157) {
                xe $$3 = xe.a($$0.h.a($$1, 157 - $$0.h.b(d)), xe.e(d));
                return tw.a().a($$3);
            }
            return $$1.g();
        }

        private static fjf b(fgo $$0, wz $$1) {
            return fjf.a($$0.h, 157, 2, $$1);
        }

        @Override
        public wz a() {
            return wz.a("narrator.select", this.f.d());
        }

        @Override
        public void a(fhz $$0, int $$1, int $$2, int $$3, int $$4, int $$5, int $$6, int $$7, boolean $$8, float $$9) {
            atn $$10 = this.f.b();
            if (!$$10.a()) {
                int $$11 = $$3 + $$4 - 3 - (this.e.m() ? 7 : 0);
                $$0.a($$3 - 1, $$2 - 1, $$11, $$2 + $$5 + 1, -8978432);
            }
            $$0.a(this.f.a(), $$3, $$2, 0.0f, 0.0f, 32, 32, 32, 32);
            aya $$12 = this.g;
            fjf $$13 = this.h;
            if (this.d() && (this.a.m.Z().c().booleanValue() || $$8 || this.e.h() == this && this.e.aO_())) {
                $$0.a($$3, $$2, $$3 + 32, $$2 + 32, -1601138544);
                int $$14 = $$6 - $$3;
                int $$15 = $$7 - $$2;
                if (!this.f.b().a()) {
                    $$12 = this.i;
                    $$13 = this.j;
                }
                if (this.f.o()) {
                    if ($$14 < 32) {
                        $$0.a(a, $$3, $$2, 32, 32);
                    } else {
                        $$0.a(m, $$3, $$2, 32, 32);
                    }
                } else {
                    if (this.f.p()) {
                        if ($$14 < 16) {
                            $$0.a(n, $$3, $$2, 32, 32);
                        } else {
                            $$0.a(o, $$3, $$2, 32, 32);
                        }
                    }
                    if (this.f.q()) {
                        if ($$14 < 32 && $$14 > 16 && $$15 < 16) {
                            $$0.a(p, $$3, $$2, 32, 32);
                        } else {
                            $$0.a(q, $$3, $$2, 32, 32);
                        }
                    }
                    if (this.f.r()) {
                        if ($$14 < 32 && $$14 > 16 && $$15 > 16) {
                            $$0.a(r, $$3, $$2, 32, 32);
                        } else {
                            $$0.a(s, $$3, $$2, 32, 32);
                        }
                    }
                }
            }
            $$0.b(this.a.h, $$12, $$3 + 32 + 2, $$2 + 1, 0xFFFFFF);
            $$13.b($$0, $$3 + 32 + 2, $$2 + 12, 10, -8355712);
        }

        public String b() {
            return this.f.c();
        }

        private boolean d() {
            return !this.f.h() || !this.f.i();
        }

        public void c() {
            if (this.f.o() && this.h()) {
                this.e.x.a(this.e);
            } else if (this.f.p()) {
                this.f.k();
                this.e.x.a(this.e);
            }
        }

        void e() {
            if (this.f.q()) {
                this.f.l();
            }
        }

        void f() {
            if (this.f.r()) {
                this.f.m();
            }
        }

        private boolean h() {
            if (this.f.b().a()) {
                this.f.j();
                return true;
            }
            wz $$02 = this.f.b().c();
            this.a.a(new fnb($$0 -> {
                this.a.a(this.e.x);
                if ($$0) {
                    this.f.j();
                }
            }, v, $$02));
            return false;
        }

        @Override
        public boolean a(double $$0, double $$1, int $$2) {
            double $$3 = $$0 - (double)this.e.s();
            double $$4 = $$1 - (double)this.e.g(this.e.aK_().indexOf(this));
            if (this.d() && $$3 <= 32.0) {
                this.e.x.m();
                if (this.f.o()) {
                    this.h();
                    return true;
                }
                if ($$3 < 16.0 && this.f.p()) {
                    this.f.k();
                    return true;
                }
                if ($$3 > 16.0 && $$4 < 16.0 && this.f.q()) {
                    this.f.l();
                    return true;
                }
                if ($$3 > 16.0 && $$4 > 16.0 && this.f.r()) {
                    this.f.m();
                    return true;
                }
            }
            return super.a($$0, $$1, $$2);
        }
    }
}

