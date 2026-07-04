/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap
 *  javax.annotation.Nullable
 */
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import java.util.Optional;
import javax.annotation.Nullable;

public class gto
implements gtk {
    private static final int a = 40;
    private static final float b = 0.001f;
    private final geb c;
    private final gvf d;
    private final ddy e;
    private final ayw f;
    private final Object2ObjectArrayMap<ddw, a> g = new Object2ObjectArrayMap();
    private Optional<ddu> h = Optional.empty();
    private Optional<ddt> i = Optional.empty();
    private float j;
    @Nullable
    private ddw k;

    public gto(geb $$0, gvf $$1, ddy $$2) {
        this.f = $$0.dO().E_();
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
    }

    public float b() {
        return this.j;
    }

    @Override
    public void a() {
        this.g.values().removeIf(gtj::m);
        ddw $$02 = this.e.a(this.c.dt(), this.c.dv(), this.c.dz()).a();
        if ($$02 != this.k) {
            this.k = $$02;
            this.h = $$02.m();
            this.i = $$02.n();
            this.g.values().forEach(a::o);
            $$02.l().ifPresent($$12 -> this.g.compute((Object)$$02, ($$1, $$2) -> {
                if ($$2 == null) {
                    $$2 = new a((avo)$$12.a());
                    this.d.a((gua)$$2);
                }
                $$2.p();
                return $$2;
            }));
        }
        this.i.ifPresent($$0 -> {
            if (this.f.j() < $$0.b()) {
                this.d.a(gtv.b($$0.a().a()));
            }
        });
        this.h.ifPresent($$0 -> {
            dcw $$1 = this.c.dO();
            int $$2 = $$0.c() * 2 + 1;
            jd $$3 = jd.a(this.c.dt() + (double)this.f.a($$2) - (double)$$0.c(), this.c.dx() + (double)this.f.a($$2) - (double)$$0.c(), this.c.dz() + (double)this.f.a($$2) - (double)$$0.c());
            int $$4 = $$1.a(ddf.a, $$3);
            this.j = $$4 > 0 ? (this.j -= (float)$$4 / (float)$$1.Q() * 0.001f) : (this.j -= (float)($$1.a(ddf.b, $$3) - 1) / (float)$$0.b());
            if (this.j >= 1.0f) {
                double $$5 = (double)$$3.u() + 0.5;
                double $$6 = (double)$$3.v() + 0.5;
                double $$7 = (double)$$3.w() + 0.5;
                double $$8 = $$5 - this.c.dt();
                double $$9 = $$6 - this.c.dx();
                double $$10 = $$7 - this.c.dz();
                double $$11 = Math.sqrt($$8 * $$8 + $$9 * $$9 + $$10 * $$10);
                double $$12 = $$11 + $$0.d();
                gtv $$13 = gtv.a($$0.a().a(), this.f, this.c.dt() + $$8 / $$11 * $$12, this.c.dx() + $$9 / $$11 * $$12, this.c.dz() + $$10 / $$11 * $$12);
                this.d.a($$13);
                this.j = 0.0f;
            } else {
                this.j = Math.max(this.j, 0.0f);
            }
        });
    }

    public static class a
    extends gtj {
        private int n;
        private int o;

        public a(avo $$0) {
            super($$0, avq.i, gua.t());
            this.i = true;
            this.j = 0;
            this.d = 1.0f;
            this.l = true;
        }

        @Override
        public void q() {
            if (this.o < 0) {
                this.n();
            }
            this.o += this.n;
            this.d = ayo.a((float)this.o / 40.0f, 0.0f, 1.0f);
        }

        public void o() {
            this.o = Math.min(this.o, 40);
            this.n = -1;
        }

        public void p() {
            this.o = Math.max(0, this.o);
            this.n = 1;
        }
    }
}

