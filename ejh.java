/*
 * Decompiled with CFR 0.152.
 */
import java.lang.runtime.SwitchBootstraps;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

public class ejh {
    public static final akq<ejg> a = ejh.a("normal");
    public static final akq<ejg> b = ejh.a("flat");
    public static final akq<ejg> c = ejh.a("large_biomes");
    public static final akq<ejg> d = ejh.a("amplified");
    public static final akq<ejg> e = ejh.a("single_biome_surface");
    public static final akq<ejg> f = ejh.a("debug_all_block_states");

    public static void a(qq<ejg> $$0) {
        new a($$0).a();
    }

    private static akq<ejg> a(String $$0) {
        return akq.a(lu.aY, akr.b($$0));
    }

    public static Optional<akq<ejg>> a(dzt $$02) {
        return $$02.a(dwz.b).flatMap($$0 -> {
            duz duz2 = $$0.b();
            Objects.requireNonNull(duz2);
            duz $$1 = duz2;
            int $$2 = 0;
            return switch (SwitchBootstraps.typeSwitch("typeSwitch", new Object[]{dyt.class, dyp.class, dzb.class}, (Object)$$1, $$2)) {
                case 0 -> {
                    dyt $$3 = (dyt)$$1;
                    yield Optional.of(b);
                }
                case 1 -> {
                    dyp $$4 = (dyp)$$1;
                    yield Optional.of(f);
                }
                case 2 -> {
                    dzb $$5 = (dzb)$$1;
                    yield Optional.of(a);
                }
                default -> Optional.empty();
            };
        });
    }

    public static dzt a(ka $$0) {
        return $$0.d(lu.aY).g(a).a().a();
    }

    public static dwz b(ka $$0) {
        return $$0.d(lu.aY).g(a).a().b().orElseThrow();
    }

    static class a {
        private final qq<ejg> a;
        private final jn<dzd> b;
        private final jn<ddw> c;
        private final jn<eiv> d;
        private final jn<ejx> e;
        private final jn<dek> f;
        private final jm<dwy> g;
        private final dwz h;
        private final dwz i;

        a(qq<ejg> $$0) {
            this.a = $$0;
            jn<dwy> $$1 = $$0.a(lu.aK);
            this.b = $$0.a(lu.aO);
            this.c = $$0.a(lu.aF);
            this.d = $$0.a(lu.aQ);
            this.e = $$0.a(lu.aT);
            this.f = $$0.a(lu.aZ);
            this.g = $$1.b(dww.a);
            jm.c<dwy> $$2 = $$1.b(dww.b);
            jm.c<dzd> $$3 = this.b.b(dzd.f);
            jm.c<dek> $$4 = this.f.b(del.a);
            this.h = new dwz($$2, new dzb((dea)dej.a($$4), $$3));
            jm.c<dwy> $$5 = $$1.b(dww.c);
            jm.c<dzd> $$6 = this.b.b(dzd.g);
            this.i = new dwz($$5, new dzb((dea)den.a(this.c), $$6));
        }

        private dwz a(duz $$0) {
            return new dwz(this.g, $$0);
        }

        private dwz a(dea $$0, jm<dzd> $$1) {
            return this.a(new dzb($$0, $$1));
        }

        private ejg a(dwz $$0) {
            return new ejg(Map.of(dwz.b, $$0, dwz.c, this.h, dwz.d, this.i));
        }

        private void a(akq<ejg> $$0, dwz $$1) {
            this.a.a($$0, this.a($$1));
        }

        private void a(dea $$0) {
            jm.c<dzd> $$1 = this.b.b(dzd.c);
            this.a(a, this.a($$0, $$1));
            jm.c<dzd> $$2 = this.b.b(dzd.d);
            this.a(c, this.a($$0, $$2));
            jm.c<dzd> $$3 = this.b.b(dzd.e);
            this.a(d, this.a($$0, $$3));
        }

        public void a() {
            jm.c<dek> $$0 = this.f.b(del.b);
            this.a(dej.a($$0));
            jm.c<dzd> $$1 = this.b.b(dzd.c);
            jm.c<ddw> $$2 = this.c.b(ded.b);
            this.a(e, this.a(new deh($$2), $$1));
            this.a(b, this.a(new dyt(eht.a(this.c, this.e, this.d))));
            this.a(f, this.a(new dyp($$2)));
        }
    }
}

