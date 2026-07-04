/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;
import javax.annotation.Nullable;
import net.minecraft.server.MinecraftServer;

public class ftd
extends fod {
    private static final wz a = wz.c("editGamerule.title");
    private static final int b = 8;
    final flz c = new flz(this);
    private final Consumer<Optional<dcs>> r;
    private final Set<f> s = Sets.newHashSet();
    private final dcs u;
    @Nullable
    private g v;
    @Nullable
    private fim w;

    public ftd(dcs $$0, Consumer<Optional<dcs>> $$1) {
        super(a);
        this.u = $$0;
        this.r = $$1;
    }

    @Override
    protected void aT_() {
        this.c.a(a, this.o);
        this.v = this.c.c(new g(this.u));
        fmd $$02 = this.c.b(fmd.e().a(8));
        this.w = $$02.a(fim.a(wy.d, (fim $$0) -> this.r.accept(Optional.of(this.u))).a());
        $$02.a(fim.a(wy.e, (fim $$0) -> this.d()).a());
        this.c.a($$1 -> {
            fik cfr_ignored_0 = (fik)this.c($$1);
        });
        this.c();
    }

    @Override
    protected void c() {
        this.c.a();
        if (this.v != null) {
            this.v.a(this.m, this.c);
        }
    }

    @Override
    public void d() {
        this.r.accept(Optional.empty());
    }

    private void m() {
        if (this.w != null) {
            this.w.j = this.s.isEmpty();
        }
    }

    void a(f $$0) {
        this.s.add($$0);
        this.m();
    }

    void b(f $$0) {
        this.s.remove($$0);
        this.m();
    }

    public class g
    extends fis<f> {
        private static final int m = 24;

        public g(final dcs $$1) {
            super(fgo.Q(), ftd.this.m, ftd.this.c.d(), ftd.this.c.c(), 24);
            final HashMap $$2 = Maps.newHashMap();
            dcs.a(new dcs.c(){

                @Override
                public void b(dcs.e<dcs.a> $$02, dcs.f<dcs.a> $$12) {
                    this.a($$02, (wz $$0, List<aya> $$1, String $$2, T $$3) -> new a(ftd.this, $$0, $$1, $$2, (dcs.a)$$3));
                }

                @Override
                public void c(dcs.e<dcs.d> $$02, dcs.f<dcs.d> $$12) {
                    this.a($$02, (wz $$0, List<aya> $$1, String $$2, T $$3) -> new e($$0, $$1, $$2, (dcs.d)$$3));
                }

                private <T extends dcs.g<T>> void a(dcs.e<T> $$02, c<T> $$14) {
                    String $$13;
                    ImmutableList $$12;
                    xn $$22 = wz.c($$02.b());
                    xn $$3 = wz.b($$02.a()).a(n.o);
                    T $$4 = $$1.a($$02);
                    String $$5 = ((dcs.g)$$4).b();
                    xn $$6 = wz.a("editGamerule.default", wz.b($$5)).a(n.h);
                    String $$7 = $$02.b() + ".description";
                    if (grr.a($$7)) {
                        ImmutableList.Builder $$8 = ImmutableList.builder().add((Object)$$3.g());
                        xn $$9 = wz.c($$7);
                        ftd.this.o.c($$9, 150).forEach(arg_0 -> ((ImmutableList.Builder)$$8).add(arg_0));
                        ImmutableList $$10 = $$8.add((Object)$$6.g()).build();
                        String $$11 = $$9.getString() + "\n" + $$6.getString();
                    } else {
                        $$12 = ImmutableList.of((Object)$$3.g(), (Object)$$6.g());
                        $$13 = $$6.getString();
                    }
                    $$2.computeIfAbsent($$02.c(), $$0 -> Maps.newHashMap()).put($$02, $$14.create($$22, (List<aya>)$$12, $$13, $$4));
                }
            });
            $$2.entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach($$02 -> {
                this.b(new b(wz.c(((dcs.b)((Object)((Object)$$02.getKey()))).a()).a(n.r, n.o)));
                ((Map)$$02.getValue()).entrySet().stream().sorted(Map.Entry.comparingByKey(Comparator.comparing(dcs.e::a))).forEach($$0 -> this.b((f)$$0.getValue()));
            });
        }

        @Override
        public void b(fhz $$0, int $$1, int $$2, float $$3) {
            super.b($$0, $$1, $$2, $$3);
            f $$4 = (f)this.v();
            if ($$4 != null && $$4.a != null) {
                ftd.this.b($$4.a);
            }
        }
    }

    public class e
    extends d {
        private final fiv d;

        public e(wz $$12, List<aya> $$2, String $$3, dcs.d $$4) {
            super($$2, $$12);
            this.d = new fiv(((ftd)ftd.this).l.h, 10, 5, 44, 20, $$12.f().f("\n").f($$3).f("\n"));
            this.d.a(Integer.toString($$4.a()));
            this.d.b($$1 -> {
                if ($$4.b((String)$$1)) {
                    this.d.g(0xE0E0E0);
                    ftd.this.b(this);
                } else {
                    this.d.g(-65536);
                    ftd.this.a(this);
                }
            });
            this.a.add(this.d);
        }

        @Override
        public void a(fhz $$0, int $$1, int $$2, int $$3, int $$4, int $$5, int $$6, int $$7, boolean $$8, float $$9) {
            this.a($$0, $$2, $$3);
            this.d.m($$3 + $$4 - 45);
            this.d.n($$2);
            this.d.a($$0, $$6, $$7, $$9);
        }
    }

    public class a
    extends d {
        private final fit<Boolean> c;

        public a(ftd $$0, wz $$12, List<aya> $$22, String $$3, dcs.a $$4) {
            super($$22, $$12);
            this.c = fit.b($$4.a()).a().a((fit<T> $$1) -> $$1.c().f("\n").f($$3)).a(10, 5, 44, 20, $$12, ($$1, $$2) -> $$4.a((boolean)$$2, (MinecraftServer)null));
            this.a.add(this.c);
        }

        @Override
        public void a(fhz $$0, int $$1, int $$2, int $$3, int $$4, int $$5, int $$6, int $$7, boolean $$8, float $$9) {
            this.a($$0, $$2, $$3);
            this.c.m($$3 + $$4 - 45);
            this.c.n($$2);
            this.c.a($$0, $$6, $$7, $$9);
        }
    }

    public abstract class d
    extends f {
        private final List<aya> c;
        protected final List<fik> a;

        public d(List<aya> $$1, wz $$2) {
            super($$1);
            this.a = Lists.newArrayList();
            this.c = ((ftd)ftd.this).l.h.c($$2, 175);
        }

        @Override
        public List<? extends fki> aK_() {
            return this.a;
        }

        @Override
        public List<? extends fmg> b() {
            return this.a;
        }

        protected void a(fhz $$0, int $$1, int $$2) {
            if (this.c.size() == 1) {
                $$0.a(((ftd)ftd.this).l.h, this.c.get(0), $$2, $$1 + 5, -1, false);
            } else if (this.c.size() >= 2) {
                $$0.a(((ftd)ftd.this).l.h, this.c.get(0), $$2, $$1, -1, false);
                $$0.a(((ftd)ftd.this).l.h, this.c.get(1), $$2, $$1 + 10, -1, false);
            }
        }
    }

    @FunctionalInterface
    static interface c<T extends dcs.g<T>> {
        public f create(wz var1, List<aya> var2, String var3, T var4);
    }

    public class b
    extends f {
        final wz b;

        public b(wz $$1) {
            super(null);
            this.b = $$1;
        }

        @Override
        public void a(fhz $$0, int $$1, int $$2, int $$3, int $$4, int $$5, int $$6, int $$7, boolean $$8, float $$9) {
            $$0.a(((ftd)ftd.this).l.h, this.b, $$3 + $$4 / 2, $$2 + 5, -1);
        }

        @Override
        public List<? extends fki> aK_() {
            return ImmutableList.of();
        }

        @Override
        public List<? extends fmg> b() {
            return ImmutableList.of((Object)new fmg(){

                @Override
                public fmg.a u() {
                    return fmg.a.b;
                }

                @Override
                public void b(fmi $$0) {
                    $$0.a(fmh.a, b.this.b);
                }
            });
        }
    }

    public static abstract class f
    extends fis.a<f> {
        @Nullable
        final List<aya> a;

        public f(@Nullable List<aya> $$0) {
            this.a = $$0;
        }
    }
}

