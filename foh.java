/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 *  it.unimi.dsi.fastutil.objects.ObjectArrayList
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;

public class foh
extends fod {
    private static final wz b = wz.c("gui.stats");
    static final akr c = akr.b("container/slot");
    static final akr r = akr.b("statistics/header");
    static final akr s = akr.b("statistics/sort_up");
    static final akr u = akr.b("statistics/sort_down");
    private static final wz v = wz.c("multiplayer.downloadingStats");
    static final wz w = wz.c("stats.none");
    private static final wz x = wz.c("stat.generalButton");
    private static final wz y = wz.c("stat.itemsButton");
    private static final wz z = wz.c("stat.mobsButton");
    protected final fod a;
    private static final int A = 280;
    private static final int B = 5;
    private static final int C = 58;
    private flz D = new flz(this, 33, 58);
    @Nullable
    private a E;
    @Nullable
    b F;
    @Nullable
    private c G;
    final awa H;
    @Nullable
    private fji<?> I;
    private boolean J = true;

    public foh(fod $$0, awa $$1) {
        super(b);
        this.a = $$0;
        this.H = $$1;
    }

    @Override
    protected void aT_() {
        this.D.c(new fjb(this.o, v));
        this.l.L().b(new agt(agt.a.b));
    }

    public void m() {
        this.E = new a(this.l);
        this.F = new b(this.l);
        this.G = new c(this.l);
    }

    public void C() {
        flz $$02 = new flz(this, 33, 58);
        $$02.a(b, this.o);
        fmd $$12 = $$02.b(fmd.d()).a(5);
        $$12.c().b();
        fmd $$2 = $$12.a(fmd.e()).a(5);
        $$2.a(fim.a(x, (fim $$0) -> this.a(this.E)).a(120).a());
        fim $$3 = $$2.a(fim.a(y, (fim $$0) -> this.a(this.F)).a(120).a());
        fim $$4 = $$2.a(fim.a(z, (fim $$0) -> this.a(this.G)).a(120).a());
        $$12.a(fim.a(wy.d, (fim $$0) -> this.d()).a(200).a());
        if (this.F != null && this.F.aK_().isEmpty()) {
            $$3.j = false;
        }
        if (this.G != null && this.G.aK_().isEmpty()) {
            $$4.j = false;
        }
        this.D = $$02;
        this.D.a($$1 -> {
            fik cfr_ignored_0 = (fik)this.c($$1);
        });
        this.c();
    }

    @Override
    protected void c() {
        this.D.a();
        if (this.I != null) {
            this.I.a(this.m, this.D);
        }
    }

    @Override
    public void d() {
        this.l.a(this.a);
    }

    public void D() {
        if (this.J) {
            this.m();
            this.a(this.E);
            this.C();
            this.aI_();
            this.J = false;
        }
    }

    @Override
    public boolean k() {
        return !this.J;
    }

    public void a(@Nullable fji<?> $$0) {
        if (this.I != null) {
            this.e(this.I);
        }
        if ($$0 != null) {
            this.c($$0);
            this.I = $$0;
            this.c();
        }
    }

    static String a(avw<akr> $$0) {
        return "stat." + $$0.b().toString().replace(':', '.');
    }

    class foh$a
    extends fji<a> {
        public foh$a(fgo $$02) {
            super($$02, foh.this.m, foh.this.n - 33 - 58, 33, 14);
            ObjectArrayList $$1 = new ObjectArrayList(avz.i.iterator());
            $$1.sort(Comparator.comparing($$0 -> grr.a(foh.a($$0), new Object[0])));
            for (avw $$2 : $$1) {
                this.b(new a($$2));
            }
        }

        @Override
        public int b() {
            return 280;
        }

        class a
        extends fji.a<a> {
            private final avw<akr> b;
            private final wz c;

            a(avw<akr> $$0) {
                this.b = $$0;
                this.c = wz.c(foh.a($$0));
            }

            private String b() {
                return this.b.a(foh.this.H.a(this.b));
            }

            @Override
            public void a(fhz $$0, int $$1, int $$2, int $$3, int $$4, int $$5, int $$6, int $$7, boolean $$8, float $$9) {
                int $$10 = $$2 + $$5 / 2 - ((foh)foh.this).o.b / 2;
                int $$11 = $$1 % 2 == 0 ? -1 : -4539718;
                $$0.b(foh.this.o, this.c, $$3 + 2, $$10, $$11);
                String $$12 = this.b();
                $$0.b(foh.this.o, $$12, $$3 + $$4 - foh.this.o.b($$12) - 4, $$10, $$11);
            }

            @Override
            public wz a() {
                return wz.a("narrator.select", wz.i().b(this.c).b(wy.v).f(this.b()));
            }
        }
    }

    class foh$b
    extends fji<a> {
        private static final int s = 18;
        private static final int u = 22;
        private static final int v = 1;
        private static final int w = 0;
        private static final int x = -1;
        private static final int y = 1;
        private final akr[] z;
        protected final List<avy<dfy>> a;
        protected final List<avy<cul>> m;
        protected final Comparator<a> n;
        @Nullable
        protected avy<?> o;
        protected int p;
        protected int q;

        public foh$b(fgo $$0) {
            super($$0, foh.this.m, foh.this.n - 33 - 58, 33, 22);
            this.z = new akr[]{akr.b("statistics/block_mined"), akr.b("statistics/item_broken"), akr.b("statistics/item_crafted"), akr.b("statistics/item_used"), akr.b("statistics/item_picked_up"), akr.b("statistics/item_dropped")};
            this.n = new b();
            this.p = -1;
            this.a = Lists.newArrayList();
            this.a.add(avz.a);
            this.m = Lists.newArrayList((Object[])new avy[]{avz.d, avz.b, avz.c, avz.e, avz.f});
            this.a(true, 22);
            Set $$1 = Sets.newIdentityHashSet();
            for (cul $$2 : lt.g) {
                boolean $$3 = false;
                for (avy<cul> avy2 : this.m) {
                    if (!avy2.a($$2) || foh.this.H.a(avy2.b($$2)) <= 0) continue;
                    $$3 = true;
                }
                if (!$$3) continue;
                $$1.add($$2);
            }
            for (dfy $$5 : lt.e) {
                boolean $$6 = false;
                for (avy<cpi> avy3 : this.a) {
                    if (!avy3.a($$5) || foh.this.H.a(avy3.b($$5)) <= 0) continue;
                    $$6 = true;
                }
                if (!$$6) continue;
                $$1.add($$5.r());
            }
            $$1.remove(cut.a);
            for (cul $$8 : $$1) {
                this.b(new a($$8));
            }
        }

        int a(int $$0) {
            return 75 + 40 * $$0;
        }

        @Override
        protected void a(fhz $$0, int $$1, int $$2) {
            if (!this.c.n.b()) {
                this.p = -1;
            }
            for (int $$3 = 0; $$3 < this.z.length; ++$$3) {
                akr $$4 = this.p == $$3 ? c : r;
                $$0.a($$4, $$1 + this.a($$3) - 18, $$2 + 1, 0, 18, 18);
            }
            if (this.o != null) {
                int $$5 = this.a(this.b(this.o)) - 36;
                akr $$6 = this.q == 1 ? s : u;
                $$0.a($$6, $$1 + $$5, $$2 + 1, 0, 18, 18);
            }
            for (int $$7 = 0; $$7 < this.z.length; ++$$7) {
                int $$8 = this.p == $$7 ? 1 : 0;
                $$0.a(this.z[$$7], $$1 + this.a($$7) - 18 + $$8, $$2 + 1 + $$8, 0, 18, 18);
            }
        }

        @Override
        public int b() {
            return 280;
        }

        @Override
        protected boolean a(int $$0, int $$1) {
            this.p = -1;
            for (int $$2 = 0; $$2 < this.z.length; ++$$2) {
                int $$3 = $$0 - this.a($$2);
                if ($$3 < -36 || $$3 > 0) continue;
                this.p = $$2;
                break;
            }
            if (this.p >= 0) {
                this.a(this.b(this.p));
                this.c.aj().a(gtv.a(avp.Ar, 1.0f));
                return true;
            }
            return super.a($$0, $$1);
        }

        private avy<?> b(int $$0) {
            return $$0 < this.a.size() ? this.a.get($$0) : this.m.get($$0 - this.a.size());
        }

        @Override
        private int b(avy<?> $$0) {
            int $$1 = this.a.indexOf($$0);
            if ($$1 >= 0) {
                return $$1;
            }
            int $$2 = this.m.indexOf($$0);
            if ($$2 >= 0) {
                return $$2 + this.a.size();
            }
            return -1;
        }

        @Override
        protected void b(fhz $$0, int $$1, int $$2) {
            if ($$2 < this.E() || $$2 > this.G()) {
                return;
            }
            a $$3 = (a)this.v();
            int $$4 = this.s();
            if ($$3 != null) {
                if ($$1 < $$4 || $$1 > $$4 + 18) {
                    return;
                }
                cul $$5 = $$3.b();
                $$0.a(foh.this.o, $$5.s(), $$1, $$2);
            } else {
                wz $$6 = null;
                int $$7 = $$1 - $$4;
                for (int $$8 = 0; $$8 < this.z.length; ++$$8) {
                    int $$9 = this.a($$8);
                    if ($$7 < $$9 - 18 || $$7 > $$9) continue;
                    $$6 = this.b($$8).c();
                    break;
                }
                if ($$6 != null) {
                    $$0.a(foh.this.o, $$6, $$1, $$2);
                }
            }
        }

        @Override
        protected void a(avy<?> $$0) {
            if ($$0 != this.o) {
                this.o = $$0;
                this.q = -1;
            } else if (this.q == -1) {
                this.q = 1;
            } else {
                this.o = null;
                this.q = 0;
            }
            this.aK_().sort(this.n);
        }

        class b
        implements Comparator<a> {
            b() {
            }

            public int a(a $$0, a $$1) {
                int $$11;
                int $$10;
                cul $$2 = $$0.b();
                cul $$3 = $$1.b();
                if (b.this.o == null) {
                    boolean $$4 = false;
                    boolean $$5 = false;
                } else if (b.this.a.contains(b.this.o)) {
                    avy<?> $$6 = b.this.o;
                    int $$7 = $$2 instanceof cso ? foh.this.H.a($$6, ((cso)$$2).d()) : -1;
                    int $$8 = $$3 instanceof cso ? foh.this.H.a($$6, ((cso)$$3).d()) : -1;
                } else {
                    avy<?> $$9 = b.this.o;
                    $$10 = foh.this.H.a($$9, $$2);
                    $$11 = foh.this.H.a($$9, $$3);
                }
                if ($$10 == $$11) {
                    return b.this.q * Integer.compare(cul.a($$2), cul.a($$3));
                }
                return b.this.q * Integer.compare($$10, $$11);
            }

            @Override
            public /* synthetic */ int compare(Object object, Object object2) {
                return this.a((a)object, (a)object2);
            }
        }

        class a
        extends fji.a<a> {
            private final cul b;

            a(cul $$0) {
                this.b = $$0;
            }

            public cul b() {
                return this.b;
            }

            @Override
            public void a(fhz $$0, int $$1, int $$2, int $$3, int $$4, int $$5, int $$6, int $$7, boolean $$8, float $$9) {
                $$0.a(c, $$3, $$2, 0, 18, 18);
                $$0.b(this.b.w(), $$3 + 1, $$2 + 1);
                if (foh.this.F != null) {
                    for (int $$10 = 0; $$10 < foh.this.F.a.size(); ++$$10) {
                        avw<?> $$13;
                        cul cul2 = this.b;
                        if (cul2 instanceof cso) {
                            cso $$11 = (cso)cul2;
                            avw<dfy> $$12 = foh.this.F.a.get($$10).b($$11.d());
                        } else {
                            $$13 = null;
                        }
                        this.a($$0, $$13, $$3 + b.this.a($$10), $$2 + $$5 / 2 - ((foh)foh.this).o.b / 2, $$1 % 2 == 0);
                    }
                    for (int $$14 = 0; $$14 < foh.this.F.m.size(); ++$$14) {
                        this.a($$0, foh.this.F.m.get($$14).b(this.b), $$3 + b.this.a($$14 + foh.this.F.a.size()), $$2 + $$5 / 2 - ((foh)foh.this).o.b / 2, $$1 % 2 == 0);
                    }
                }
            }

            protected void a(fhz $$0, @Nullable avw<?> $$1, int $$2, int $$3, boolean $$4) {
                wz $$5 = $$1 == null ? foh.w : wz.b($$1.a(foh.this.H.a($$1)));
                $$0.b(foh.this.o, $$5, $$2 - foh.this.o.a($$5), $$3, $$4 ? -1 : -4539718);
            }

            @Override
            public wz a() {
                return wz.a("narrator.select", this.b.s());
            }
        }
    }

    class c
    extends fji<a> {
        public c(fgo $$0) {
            super($$0, foh.this.m, foh.this.n - 33 - 58, 33, ((foh)foh.this).o.b * 4);
            for (bsx bsx2 : lt.f) {
                if (foh.this.H.a(avz.g.b(bsx2)) <= 0 && foh.this.H.a(avz.h.b(bsx2)) <= 0) continue;
                this.b(new a(bsx2));
            }
        }

        @Override
        public int b() {
            return 280;
        }

        class a
        extends fji.a<a> {
            private final wz b;
            private final wz c;
            private final wz d;
            private final boolean e;
            private final boolean f;

            public a(bsx<?> $$0) {
                this.b = $$0.h();
                int $$1 = foh.this.H.a(avz.g.b($$0));
                if ($$1 == 0) {
                    this.c = wz.a("stat_type.minecraft.killed.none", this.b);
                    this.e = false;
                } else {
                    this.c = wz.a("stat_type.minecraft.killed", $$1, this.b);
                    this.e = true;
                }
                int $$2 = foh.this.H.a(avz.h.b($$0));
                if ($$2 == 0) {
                    this.d = wz.a("stat_type.minecraft.killed_by.none", this.b);
                    this.f = false;
                } else {
                    this.d = wz.a("stat_type.minecraft.killed_by", this.b, $$2);
                    this.f = true;
                }
            }

            @Override
            public void a(fhz $$0, int $$1, int $$2, int $$3, int $$4, int $$5, int $$6, int $$7, boolean $$8, float $$9) {
                $$0.b(foh.this.o, this.b, $$3 + 2, $$2 + 1, -1);
                $$0.b(foh.this.o, this.c, $$3 + 2 + 10, $$2 + 1 + ((foh)foh.this).o.b, this.e ? -4539718 : -8355712);
                $$0.b(foh.this.o, this.d, $$3 + 2 + 10, $$2 + 1 + ((foh)foh.this).o.b * 2, this.f ? -4539718 : -8355712);
            }

            @Override
            public wz a() {
                return wz.a("narrator.select", wy.a(new wz[]{this.c, this.d}));
            }
        }
    }
}

