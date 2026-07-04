/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.ibm.icu.text.Collator
 *  javax.annotation.Nullable
 */
import com.ibm.icu.text.Collator;
import java.util.Comparator;
import java.util.Locale;
import java.util.Objects;
import java.util.function.Consumer;
import javax.annotation.Nullable;

public class fnd
extends fod {
    private static final wz a = wz.c("createWorld.customize.buffet.biome").b(-8355712);
    private static final int b = 8;
    private final flz c = new flz(this);
    private final fod r;
    private final Consumer<jm<ddw>> s;
    final jz<ddw> u;
    private a v;
    jm<ddw> w;
    private fim x;

    public fnd(fod $$0, ftk $$1, Consumer<jm<ddw>> $$2) {
        super(wz.c("createWorld.customize.buffet.title"));
        this.r = $$0;
        this.s = $$2;
        this.u = $$1.a().d(lu.aF);
        jm $$3 = this.u.b(ded.b).or(() -> this.u.i().findAny()).orElseThrow();
        this.w = $$1.e().a().d().c().stream().findFirst().orElse($$3);
    }

    @Override
    public void d() {
        this.l.a(this.r);
    }

    @Override
    protected void aT_() {
        fmd $$02 = this.c.a(fmd.d().a(8));
        $$02.c().b();
        $$02.a(new fjt(this.n(), this.o));
        $$02.a(new fjt(a, this.o));
        this.v = this.c.c(new a());
        fmd $$1 = this.c.b(fmd.e().a(8));
        this.x = $$1.a(fim.a(wy.d, (fim $$0) -> {
            this.s.accept(this.w);
            this.d();
        }).a());
        $$1.a(fim.a(wy.e, (fim $$0) -> this.d()).a());
        this.v.a((a.a)this.v.aK_().stream().filter($$0 -> Objects.equals($$0.b, this.w)).findFirst().orElse(null));
        this.c.a(this::c);
        this.c();
    }

    @Override
    protected void c() {
        this.c.a();
        this.v.a(this.m, this.c);
    }

    void m() {
        this.x.j = this.v.h() != null;
    }

    class fnd$a
    extends fji<a> {
        fnd$a() {
            super(fnd.this.l, fnd.this.m, fnd.this.n - 77, 40, 16);
            Collator $$02 = Collator.getInstance((Locale)Locale.getDefault());
            fnd.this.u.i().map($$0 -> new a((jm.c<ddw>)$$0)).sorted(Comparator.comparing($$0 -> $$0.c.getString(), $$02)).forEach($$1 -> this.b($$1));
        }

        @Override
        public void a(@Nullable a $$0) {
            super.a($$0);
            if ($$0 != null) {
                fnd.this.w = $$0.b;
            }
            fnd.this.m();
        }

        class a
        extends fji.a<a> {
            final jm.c<ddw> b;
            final wz c;

            public a(jm.c<ddw> $$0) {
                this.b = $$0;
                akr $$1 = $$0.h().a();
                String $$2 = $$1.h("biome");
                this.c = tw.a().b($$2) ? wz.c($$2) : wz.b($$1.toString());
            }

            @Override
            public wz a() {
                return wz.a("narrator.select", this.c);
            }

            @Override
            public void a(fhz $$0, int $$1, int $$2, int $$3, int $$4, int $$5, int $$6, int $$7, boolean $$8, float $$9) {
                $$0.b(fnd.this.o, this.c, $$3 + 5, $$2 + 2, 0xFFFFFF);
            }

            @Override
            public boolean a(double $$0, double $$1, int $$2) {
                a.this.a(this);
                return super.a($$0, $$1, $$2);
            }
        }
    }
}

