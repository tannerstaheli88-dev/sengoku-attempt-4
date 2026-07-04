/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Stream;
import javax.annotation.Nullable;

public final class dsi
extends Enum<dsi>
implements azk {
    public static final /* enum */ dsi a = new dsi("inactive", 0, dsi$b.a, -1.0, false);
    public static final /* enum */ dsi b = new dsi("waiting_for_players", 4, dsi$b.b, 200.0, true);
    public static final /* enum */ dsi c = new dsi("active", 8, dsi$b.c, 1000.0, true);
    public static final /* enum */ dsi d = new dsi("waiting_for_reward_ejection", 8, dsi$b.b, -1.0, false);
    public static final /* enum */ dsi e = new dsi("ejecting_reward", 8, dsi$b.b, -1.0, false);
    public static final /* enum */ dsi f = new dsi("cooldown", 0, dsi$b.d, -1.0, false);
    private static final float g = 40.0f;
    private static final int h;
    private final String i;
    private final int j;
    private final double k;
    private final b l;
    private final boolean m;
    private static final /* synthetic */ dsi[] n;

    public static dsi[] values() {
        return (dsi[])n.clone();
    }

    public static dsi valueOf(String $$0) {
        return Enum.valueOf(dsi.class, $$0);
    }

    private dsi(String $$0, int $$1, b $$2, double $$3, boolean $$4) {
        this.i = $$0;
        this.j = $$1;
        this.l = $$2;
        this.k = $$3;
        this.m = $$4;
    }

    dsi a(jd $$0, dsf $$1, aqu $$2) {
        dsh $$32 = $$1.f();
        dsg $$42 = $$1.b();
        return switch (this.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> {
                if ($$32.a($$1, $$2, b) == null) {
                    yield this;
                }
                yield b;
            }
            case 1 -> {
                if (!$$1.a($$2)) {
                    $$32.a();
                    yield this;
                }
                if (!$$32.a($$1, $$2.z)) {
                    yield a;
                }
                $$32.a($$2, $$0, $$1);
                if ($$32.c.isEmpty()) {
                    yield this;
                }
                yield c;
            }
            case 2 -> {
                if (!$$1.a($$2)) {
                    $$32.a();
                    yield b;
                }
                if (!$$32.a($$1, $$2.z)) {
                    yield a;
                }
                int $$5 = $$32.a($$0);
                $$32.a($$2, $$0, $$1);
                if ($$1.e()) {
                    this.a($$2, $$0, $$1);
                }
                if ($$32.a($$42, $$5)) {
                    if ($$32.b()) {
                        $$32.e = $$2.Z() + (long)$$1.g();
                        $$32.g = 0;
                        $$32.f = 0L;
                        yield d;
                    }
                } else if ($$32.a($$2, $$42, $$5)) {
                    $$1.c($$2, $$0).ifPresent($$4 -> {
                        $$0.d.add((UUID)$$4);
                        ++$$0.g;
                        $$0.f = $$2.Z() + (long)$$42.g();
                        $$42.h().b($$2.E_()).ifPresent($$2 -> {
                            $$0.h = Optional.of((ddo)$$2.b());
                            $$1.j();
                        });
                    });
                }
                yield this;
            }
            case 3 -> {
                if ($$32.a($$2, 40.0f, $$1.g())) {
                    $$2.a(null, $$0, avp.mk, avq.e);
                    yield e;
                }
                yield this;
            }
            case 4 -> {
                if (!$$32.b($$2, h, $$1.g())) {
                    yield this;
                }
                if ($$32.c.isEmpty()) {
                    $$2.a(null, $$0, avp.ml, avq.e);
                    $$32.i = Optional.empty();
                    yield f;
                }
                if ($$32.i.isEmpty()) {
                    $$32.i = $$42.i().a($$2.E_());
                }
                $$32.i.ifPresent($$3 -> $$1.a($$2, $$0, (akq<erw>)$$3));
                $$32.c.remove($$32.c.iterator().next());
                yield this;
            }
            case 5 -> {
                $$32.a($$2, $$0, $$1);
                if (!$$32.c.isEmpty()) {
                    $$32.g = 0;
                    $$32.f = 0L;
                    yield c;
                }
                if ($$32.a($$2)) {
                    $$1.b($$2, $$0);
                    $$32.a();
                    yield b;
                }
                yield this;
            }
        };
    }

    private void a(aqu $$0, jd $$1, dsf $$2) {
        dsg $$42;
        dsh $$3 = $$2.f();
        cuq $$5 = $$3.a($$0, $$42 = $$2.b(), $$1).a($$0.z).orElse(cuq.l);
        if ($$5.e()) {
            return;
        }
        if (this.a($$0, $$3)) {
            dsi.a($$0, $$1, $$2, $$3).ifPresent($$4 -> {
                btu $$5 = btu.a($$0, $$5);
                $$5.f((exc)$$4);
                $$0.b($$5);
                float $$6 = ($$0.E_().i() - $$0.E_().i()) * 0.2f + 1.0f;
                $$0.a(null, jd.a($$4), avp.mf, avq.e, 1.0f, $$6);
                $$2.e = $$0.Z() + $$2.d().a();
            });
        }
    }

    private static Optional<exc> a(aqu $$0, jd $$1, dsf $$22, dsh $$3) {
        List<cmx> $$4 = $$3.c.stream().map($$0::b).filter(Objects::nonNull).filter($$2 -> !$$2.f() && !$$2.R_() && $$2.bE() && $$2.g($$1.b()) <= (double)ayo.h($$22.h())).toList();
        if ($$4.isEmpty()) {
            return Optional.empty();
        }
        bsr $$5 = dsi.a($$4, $$3.d, $$22, $$1, $$0);
        if ($$5 == null) {
            return Optional.empty();
        }
        return dsi.a($$5, $$0);
    }

    private static Optional<exc> a(bsr $$0, aqu $$1) {
        exc $$3;
        exc $$2 = $$0.dm();
        ewy $$4 = $$1.a(new dcf($$2, $$3 = $$2.a(ji.b, (double)($$0.dk() + 2.0f + (float)$$1.z.a(4))), dcf.a.c, dcf.b.a, exh.a()));
        exc $$5 = $$4.a().b().a(ji.a, 1.0);
        jd $$6 = jd.a($$5);
        if (!$$1.a_($$6).k($$1, $$6).c()) {
            return Optional.empty();
        }
        return Optional.of($$5);
    }

    @Nullable
    private static bsr a(List<cmx> $$0, Set<UUID> $$1, dsf $$22, jd $$3, aqu $$4) {
        List<bsr> $$6;
        Stream<bsr> $$5 = $$1.stream().map($$4::a).filter(Objects::nonNull).filter($$2 -> $$2.bE() && $$2.g($$3.b()) <= (double)ayo.h($$22.h()));
        List<bsr> list = $$6 = $$4.z.h() ? $$5.toList() : $$0;
        if ($$6.isEmpty()) {
            return null;
        }
        if ($$6.size() == 1) {
            return $$6.getFirst();
        }
        return ad.a($$6, $$4.z);
    }

    private boolean a(aqu $$0, dsh $$1) {
        return $$0.Z() >= $$1.e;
    }

    public int a() {
        return this.j;
    }

    public double b() {
        return this.k;
    }

    public boolean d() {
        return this.k >= 0.0;
    }

    public boolean e() {
        return this.m;
    }

    public void a(dcw $$0, jd $$1, boolean $$2) {
        this.l.emit($$0, $$0.E_(), $$1, $$2);
    }

    @Override
    public String c() {
        return this.i;
    }

    private static /* synthetic */ dsi[] f() {
        return new dsi[]{a, b, c, d, e, f};
    }

    static {
        n = dsi.f();
        h = ayo.d(30.0f);
    }

    static interface b {
        public static final b a = ($$0, $$1, $$2, $$3) -> {};
        public static final b b = ($$0, $$1, $$2, $$3) -> {
            if ($$1.a(2) == 0) {
                exc $$4 = $$2.b().a($$1, 0.9f);
                dsi$b.a($$3 ? lm.L : lm.aJ, $$4, $$0);
            }
        };
        public static final b c = ($$0, $$1, $$2, $$3) -> {
            exc $$4 = $$2.b().a($$1, 1.0f);
            dsi$b.a(lm.ae, $$4, $$0);
            dsi$b.a($$3 ? lm.L : lm.F, $$4, $$0);
        };
        public static final b d = ($$0, $$1, $$2, $$3) -> {
            exc $$4 = $$2.b().a($$1, 0.9f);
            if ($$1.a(3) == 0) {
                dsi$b.a(lm.ae, $$4, $$0);
            }
            if ($$0.Z() % 20L == 0L) {
                exc $$5 = $$2.b().b(0.0, 0.5, 0.0);
                int $$6 = $$0.E_().a(4) + 20;
                for (int $$7 = 0; $$7 < $$6; ++$$7) {
                    dsi$b.a(lm.ae, $$5, $$0);
                }
            }
        };

        private static void a(lq $$0, exc $$1, dcw $$2) {
            $$2.a($$0, $$1.a(), $$1.b(), $$1.c(), 0.0, 0.0, 0.0);
        }

        public void emit(dcw var1, ayw var2, jd var3, boolean var4);
    }

    static class a {
        private static final int a = 0;
        private static final int b = 4;
        private static final int c = 8;

        private a() {
        }
    }

    static class c {
        private static final double a = -1.0;
        private static final double b = 200.0;
        private static final double c = 1000.0;

        private c() {
        }
    }
}

