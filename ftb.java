/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.booleans.BooleanConsumer
 *  javax.annotation.Nullable
 */
import it.unimi.dsi.fastutil.booleans.BooleanConsumer;
import java.util.Collection;
import javax.annotation.Nullable;

public class ftb
extends fod {
    private static final wz a = wz.c("selectWorld.experimental.title");
    private static final wz b = wz.c("selectWorld.experimental.message");
    private static final wz c = wz.c("selectWorld.experimental.details");
    private static final int r = 10;
    private static final int s = 100;
    private final BooleanConsumer u;
    final Collection<atm> v;
    private final fly w = new fly().a(10).b(20);

    public ftb(Collection<atm> $$0, BooleanConsumer $$1) {
        super(a);
        this.v = $$0;
        this.u = $$1;
    }

    @Override
    public wz i() {
        return wy.a(new wz[]{super.i(), b});
    }

    @Override
    protected void aT_() {
        super.aT_();
        fly.b $$02 = this.w.d(2);
        fmc $$12 = $$02.b().b();
        $$02.a(new fjt(this.k, this.o), 2, $$12);
        fjg $$2 = $$02.a(new fjg(b, this.o).b(true), 2, $$12);
        $$2.d(310);
        $$02.a(fim.a(c, (fim $$0) -> this.l.a(new a())).a(100).a(), 2, $$12);
        $$02.a(fim.a(wy.i, (fim $$0) -> this.u.accept(true)).a());
        $$02.a(fim.a(wy.k, (fim $$0) -> this.u.accept(false)).a());
        this.w.a((fik $$1) -> {
            fik cfr_ignored_0 = (fik)this.c($$1);
        });
        this.w.a();
        this.c();
    }

    @Override
    protected void c() {
        flx.a(this.w, 0, 0, this.m, this.n, 0.5f, 0.5f);
    }

    @Override
    public void d() {
        this.u.accept(false);
    }

    class ftb$a
    extends fod {
        private static final wz b = wz.c("selectWorld.experimental.details.title");
        final flz c;
        @Nullable
        private a r;

        ftb$a() {
            super(b);
            this.c = new flz(this);
        }

        @Override
        protected void aT_() {
            this.c.a(b, this.o);
            this.r = this.c.c(new a(this, this.l, ftb.this.v));
            this.c.b(fim.a(wy.k, (fim $$0) -> this.d()).a());
            this.c.a($$1 -> {
                fik cfr_ignored_0 = (fik)this.c($$1);
            });
            this.c();
        }

        @Override
        protected void c() {
            if (this.r != null) {
                this.r.a(this.m, this.c);
            }
            this.c.a();
        }

        @Override
        public void d() {
            this.l.a(ftb.this);
        }

        class a
        extends fji<b> {
            public a(ftb$a a2, fgo $$0, Collection<atm> $$1) {
                super($$0, a2.m, a2.c.d(), a2.c.c(), ($$0.h.b + 2) * 3);
                for (atm $$2 : $$1) {
                    String $$3 = cpn.a(cpn.f, $$2.e());
                    if ($$3.isEmpty()) continue;
                    xn $$4 = xc.a($$2.b().f(), xw.a.a(true));
                    xn $$5 = wz.a("selectWorld.experimental.details.entry", new Object[]{$$3});
                    this.b(a2.new b($$4, $$5, fjf.a(a2.o, (wz)$$5, this.b())));
                }
            }

            @Override
            public int b() {
                return this.g * 3 / 4;
            }
        }

        class b
        extends fji.a<b> {
            private final wz b;
            private final wz c;
            private final fjf d;

            b(wz $$0, wz $$1, fjf $$2) {
                this.b = $$0;
                this.c = $$1;
                this.d = $$2;
            }

            @Override
            public void a(fhz $$0, int $$1, int $$2, int $$3, int $$4, int $$5, int $$6, int $$7, boolean $$8, float $$9) {
                $$0.b(((ftb$a)a.this).l.h, this.b, $$3, $$2, -1);
                this.d.b($$0, $$3, $$2 + 12, ((ftb$a)a.this).o.b, -1);
            }

            @Override
            public wz a() {
                return wz.a("narrator.select", wy.a(new wz[]{this.b, this.c}));
            }
        }
    }
}

