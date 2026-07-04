/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.datafixers.util.Either
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Either;
import com.mojang.logging.LogUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class fen
extends gwq {
    static final Logger a = LogUtils.getLogger();
    static final akr b = akr.b("widget/slot_frame");
    private static final wz c = wz.c("mco.template.button.select");
    private static final wz B = wz.c("mco.template.button.trailer");
    private static final wz C = wz.c("mco.template.button.publisher");
    private static final int D = 100;
    private static final int E = 10;
    private final flz F = new flz(this);
    final Consumer<fde> G;
    b H;
    private final fcp.d I;
    private fim J;
    private fim K;
    private fim L;
    @Nullable
    fde M = null;
    @Nullable
    String N;
    @Nullable
    private wz[] O;
    @Nullable
    List<ffe.a> P;

    public fen(wz $$0, Consumer<fde> $$1, fcp.d $$2) {
        this($$0, $$1, $$2, null);
    }

    public fen(wz $$0, Consumer<fde> $$1, fcp.d $$2, @Nullable fdf $$3) {
        super($$0);
        this.G = $$1;
        this.I = $$2;
        if ($$3 == null) {
            this.H = new b();
            this.a(new fdf(10));
        } else {
            this.H = new b(Lists.newArrayList($$3.a));
            this.a($$3);
        }
    }

    public void a(wz ... $$0) {
        this.O = $$0;
    }

    @Override
    public void aT_() {
        this.F.a(this.k, this.o);
        this.H = this.F.c(new b(this.H.d()));
        fmd $$02 = this.F.b(fmd.e().a(10));
        $$02.c().b();
        this.K = $$02.a(fim.a(B, (fim $$0) -> this.E()).a(100).a());
        this.J = $$02.a(fim.a(c, (fim $$0) -> this.D()).a(100).a());
        $$02.a(fim.a(wy.e, (fim $$0) -> this.d()).a(100).a());
        this.L = $$02.a(fim.a(C, (fim $$0) -> this.F()).a(100).a());
        this.C();
        this.F.a($$1 -> {
            fik cfr_ignored_0 = (fik)this.c($$1);
        });
        this.c();
    }

    @Override
    protected void c() {
        this.H.b(this.m, this.n - this.F.b() - this.G());
        this.F.a();
    }

    @Override
    public wz i() {
        ArrayList $$0 = Lists.newArrayListWithCapacity((int)2);
        $$0.add(this.k);
        if (this.O != null) {
            $$0.addAll(Arrays.asList(this.O));
        }
        return wy.a($$0);
    }

    void C() {
        this.L.k = this.M != null && !this.M.e.isEmpty();
        this.K.k = this.M != null && !this.M.g.isEmpty();
        this.J.j = this.M != null;
    }

    @Override
    public void d() {
        this.G.accept(null);
    }

    private void D() {
        if (this.M != null) {
            this.G.accept(this.M);
        }
    }

    private void E() {
        if (this.M != null && !this.M.g.isBlank()) {
            fna.a((fod)this, this.M.g);
        }
    }

    private void F() {
        if (this.M != null && !this.M.e.isBlank()) {
            fna.a((fod)this, this.M.e);
        }
    }

    private void a(final fdf $$0) {
        new Thread("realms-template-fetcher"){

            @Override
            public void run() {
                fdf $$02 = $$0;
                fby $$1 = fby.a();
                while ($$02 != null) {
                    Either<fdf, Exception> $$2 = fen.this.a($$02, $$1);
                    $$02 = fen.this.l.a(() -> {
                        if ($$2.right().isPresent()) {
                            a.error("Couldn't fetch templates", (Throwable)$$2.right().get());
                            if (fen.this.H.c()) {
                                fen.this.P = ffe.a(grr.a("mco.template.select.failure", new Object[0]), new ffe.b[0]);
                            }
                            return null;
                        }
                        fdf $$1 = (fdf)$$2.left().get();
                        for (fde $$2 : $$1.a) {
                            fen.this.H.a($$2);
                        }
                        if ($$1.a.isEmpty()) {
                            if (fen.this.H.c()) {
                                String $$3 = grr.a("mco.template.select.none", "%link");
                                ffe.b $$4 = ffe.b.a(grr.a("mco.template.select.none.linkTitle", new Object[0]), axj.t.toString());
                                fen.this.P = ffe.a($$3, $$4);
                            }
                            return null;
                        }
                        return $$1;
                    }).join();
                }
            }
        }.start();
    }

    Either<fdf, Exception> a(fdf $$0, fby $$1) {
        try {
            return Either.left((Object)$$1.a($$0.b + 1, $$0.c, this.I));
        }
        catch (fdj $$2) {
            return Either.right((Object)$$2);
        }
    }

    @Override
    public void a(fhz $$0, int $$1, int $$2, float $$3) {
        super.a($$0, $$1, $$2, $$3);
        this.N = null;
        if (this.P != null) {
            this.a($$0, $$1, $$2, this.P);
        }
        if (this.O != null) {
            for (int $$4 = 0; $$4 < this.O.length; ++$$4) {
                wz $$5 = this.O[$$4];
                $$0.a(this.o, $$5, this.m / 2, fen.g(-1 + $$4), -6250336);
            }
        }
    }

    private void a(fhz $$02, int $$1, int $$2, List<ffe.a> $$3) {
        for (int $$4 = 0; $$4 < $$3.size(); ++$$4) {
            ffe.a $$5 = $$3.get($$4);
            int $$6 = fen.g(4 + $$4);
            int $$7 = $$5.a.stream().mapToInt($$0 -> this.o.b($$0.a())).sum();
            int $$8 = this.m / 2 - $$7 / 2;
            for (ffe.b $$9 : $$5.a) {
                int $$10 = $$9.b() ? 0x3366BB : -1;
                int $$11 = $$02.b(this.o, $$9.a(), $$8, $$6, $$10);
                if ($$9.b() && $$1 > $$8 && $$1 < $$11 && $$2 > $$6 - 3 && $$2 < $$6 + 8) {
                    this.d(wz.b($$9.c()));
                    this.N = $$9.c();
                }
                $$8 = $$11;
            }
        }
    }

    int G() {
        return this.O != null ? fen.g(1) : 33;
    }

    class b
    extends gwp<a> {
        public b() {
            this(Collections.emptyList());
        }

        public b(Iterable<fde> $$0) {
            super(fen.this.m, fen.this.n - 33 - fen.this.G(), fen.this.G(), 46);
            $$0.forEach(this::a);
        }

        @Override
        public void a(fde $$0) {
            this.a(new a($$0));
        }

        @Override
        public boolean a(double $$0, double $$1, int $$2) {
            if (fen.this.N != null) {
                fna.a((fod)fen.this, fen.this.N);
                return true;
            }
            return super.a($$0, $$1, $$2);
        }

        @Override
        public void a(@Nullable a $$0) {
            super.a($$0);
            fen.this.M = $$0 == null ? null : $$0.a;
            fen.this.C();
        }

        @Override
        public int a() {
            return this.l() * 46;
        }

        @Override
        public int b() {
            return 300;
        }

        public boolean c() {
            return this.l() == 0;
        }

        public List<fde> d() {
            return this.aK_().stream().map($$0 -> $$0.a).collect(Collectors.toList());
        }
    }

    class a
    extends fji.a<a> {
        private static final fjz c = new fjz(akr.b("icon/link"), akr.b("icon/link_highlighted"));
        private static final fjz d = new fjz(akr.b("icon/video_link"), akr.b("icon/video_link_highlighted"));
        private static final wz e = wz.c("mco.template.info.tooltip");
        private static final wz f = wz.c("mco.template.trailer.tooltip");
        public final fde a;
        private long g;
        @Nullable
        private fiy h;
        @Nullable
        private fiy i;

        public a(fde $$0) {
            this.a = $$0;
            if (!$$0.e.isBlank()) {
                this.h = new fiy(15, 15, c, fna.b((fod)fen.this, $$0.e), e);
                this.h.a(fjx.a(e));
            }
            if (!$$0.g.isBlank()) {
                this.i = new fiy(15, 15, d, fna.b((fod)fen.this, $$0.g), f);
                this.i.a(fjx.a(f));
            }
        }

        @Override
        public boolean a(double $$0, double $$1, int $$2) {
            fen.this.M = this.a;
            fen.this.C();
            if (ad.c() - this.g < 250L && this.aO_()) {
                fen.this.G.accept(this.a);
            }
            this.g = ad.c();
            if (this.h != null) {
                this.h.a($$0, $$1, $$2);
            }
            if (this.i != null) {
                this.i.a($$0, $$1, $$2);
            }
            return super.a($$0, $$1, $$2);
        }

        @Override
        public void a(fhz $$0, int $$1, int $$2, int $$3, int $$4, int $$5, int $$6, int $$7, boolean $$8, float $$9) {
            $$0.a(ffc.a(this.a.a, this.a.f), $$3 + 1, $$2 + 1 + 1, 0.0f, 0.0f, 38, 38, 38, 38);
            $$0.a(b, $$3, $$2 + 1, 40, 40);
            int $$10 = 5;
            int $$11 = fen.this.o.b(this.a.c);
            if (this.h != null) {
                this.h.c($$3 + $$4 - $$11 - this.h.y() - 10, $$2);
                this.h.a($$0, $$6, $$7, $$9);
            }
            if (this.i != null) {
                this.i.c($$3 + $$4 - $$11 - this.i.y() * 2 - 15, $$2);
                this.i.a($$0, $$6, $$7, $$9);
            }
            int $$12 = $$3 + 45 + 20;
            int $$13 = $$2 + 5;
            $$0.a(fen.this.o, this.a.b, $$12, $$13, -1, false);
            $$0.a(fen.this.o, this.a.c, $$3 + $$4 - $$11 - 5, $$13, 0x6C6C6C, false);
            $$0.a(fen.this.o, this.a.d, $$12, $$13 + ((fen)fen.this).o.b + 5, -6250336, false);
            if (!this.a.h.isBlank()) {
                $$0.a(fen.this.o, this.a.h, $$12, $$2 + $$5 - ((fen)fen.this).o.b / 2 - 5, 0x4C4C4C, false);
            }
        }

        @Override
        public wz a() {
            wz $$0 = wy.b(wz.b(this.a.b), wz.a("mco.template.select.narrate.authors", new Object[]{this.a.d}), wz.b(this.a.h), wz.a("mco.template.select.narrate.version", new Object[]{this.a.c}));
            return wz.a("narrator.select", $$0);
        }
    }
}

