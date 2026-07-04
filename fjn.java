/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap
 *  javax.annotation.Nullable
 */
import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;
import javax.annotation.Nullable;

public class fjn {
    private static final akr b = akr.b("icon/ping_unknown");
    private static final akr c = akr.b("icon/ping_1");
    private static final akr d = akr.b("icon/ping_2");
    private static final akr e = akr.b("icon/ping_3");
    private static final akr f = akr.b("icon/ping_4");
    private static final akr g = akr.b("icon/ping_5");
    private static final akr h = akr.b("hud/heart/container_blinking");
    private static final akr i = akr.b("hud/heart/container");
    private static final akr j = akr.b("hud/heart/full_blinking");
    private static final akr k = akr.b("hud/heart/half_blinking");
    private static final akr l = akr.b("hud/heart/absorbing_full_blinking");
    private static final akr m = akr.b("hud/heart/full");
    private static final akr n = akr.b("hud/heart/absorbing_half_blinking");
    private static final akr o = akr.b("hud/heart/half");
    private static final Comparator<fzq> p = Comparator.comparingInt($$0 -> $$0.e() == dct.d ? 1 : 0).thenComparing($$0 -> x.a($$0.h(), eyb::b, "")).thenComparing($$0 -> $$0.a().getName(), String::compareToIgnoreCase);
    public static final int a = 20;
    private final fgo q;
    private final fhy r;
    @Nullable
    private wz s;
    @Nullable
    private wz t;
    private boolean u;
    private final Map<UUID, a> v = new Object2ObjectOpenHashMap();

    public fjn(fgo $$0, fhy $$1) {
        this.q = $$0;
        this.r = $$1;
    }

    public wz a(fzq $$0) {
        if ($$0.i() != null) {
            return this.a($$0, $$0.i().f());
        }
        return this.a($$0, eyb.a($$0.h(), wz.b($$0.a().getName())));
    }

    private wz a(fzq $$0, xn $$1) {
        return $$0.e() == dct.d ? $$1.a(n.u) : $$1;
    }

    public void a(boolean $$0) {
        if (this.u != $$0) {
            this.v.clear();
            this.u = $$0;
            if ($$0) {
                xn $$1 = xc.a(this.b(), wz.b(", "), this::a);
                this.q.aV().c(wz.a("multiplayer.player.list.narration", $$1));
            }
        }
    }

    private List<fzq> b() {
        return this.q.s.h.l().stream().sorted(p).limit(80L).toList();
    }

    public void a(fhz $$02, int $$12, eyg $$2, @Nullable exy $$3) {
        int $$24;
        boolean $$21;
        int $$18;
        List<fzq> $$4 = this.b();
        ArrayList<b> $$5 = new ArrayList<b>($$4.size());
        int $$6 = this.q.h.b(" ");
        int $$7 = 0;
        int $$8 = 0;
        for (fzq $$9 : $$4) {
            wz $$10 = this.a($$9);
            $$7 = Math.max($$7, this.q.h.a($$10));
            int $$11 = 0;
            xn $$122 = null;
            int $$13 = 0;
            if ($$3 != null) {
                eyf $$14 = eyf.a($$9.a());
                eyc $$15 = $$2.d($$14, $$3);
                if ($$15 != null) {
                    $$11 = $$15.a();
                }
                if ($$3.h() != eyj.a.b) {
                    yp $$16 = $$3.a(ys.d);
                    $$122 = eyc.a($$15, $$16);
                    $$13 = this.q.h.a($$122);
                    $$8 = Math.max($$8, $$13 > 0 ? $$6 + $$13 : 0);
                }
            }
            $$5.add(new b($$10, $$11, $$122, $$13));
        }
        if (!this.v.isEmpty()) {
            Set $$17 = $$4.stream().map($$0 -> $$0.a().getId()).collect(Collectors.toSet());
            this.v.keySet().removeIf($$1 -> !$$17.contains($$1));
        }
        int $$19 = $$18 = $$4.size();
        int $$20 = 1;
        while ($$19 > 20) {
            $$19 = ($$18 + ++$$20 - 1) / $$20;
        }
        boolean bl2 = $$21 = this.q.T() || this.q.L().k().h();
        if ($$3 != null) {
            if ($$3.h() == eyj.a.b) {
                int $$22 = 90;
            } else {
                int $$23 = $$8;
            }
        } else {
            $$24 = 0;
        }
        int $$25 = Math.min($$20 * (($$21 ? 9 : 0) + $$7 + $$24 + 13), $$12 - 50) / $$20;
        int $$26 = $$12 / 2 - ($$25 * $$20 + ($$20 - 1) * 5) / 2;
        int $$27 = 10;
        int $$28 = $$25 * $$20 + ($$20 - 1) * 5;
        List<aya> $$29 = null;
        if (this.t != null) {
            $$29 = this.q.h.c(this.t, $$12 - 50);
            for (aya aya2 : $$29) {
                $$28 = Math.max($$28, this.q.h.a(aya2));
            }
        }
        List<aya> $$31 = null;
        if (this.s != null) {
            $$31 = this.q.h.c(this.s, $$12 - 50);
            for (aya $$32 : $$31) {
                $$28 = Math.max($$28, this.q.h.a($$32));
            }
        }
        if ($$29 != null) {
            $$02.a($$12 / 2 - $$28 / 2 - 1, $$27 - 1, $$12 / 2 + $$28 / 2 + 1, $$27 + $$29.size() * this.q.h.b, Integer.MIN_VALUE);
            for (aya $$33 : $$29) {
                int $$34 = this.q.h.a($$33);
                $$02.b(this.q.h, $$33, $$12 / 2 - $$34 / 2, $$27, -1);
                $$27 += this.q.h.b;
            }
            ++$$27;
        }
        $$02.a($$12 / 2 - $$28 / 2 - 1, $$27 - 1, $$12 / 2 + $$28 / 2 + 1, $$27 + $$19 * 9, Integer.MIN_VALUE);
        int n2 = this.q.m.a(0x20FFFFFF);
        for (int $$36 = 0; $$36 < $$18; ++$$36) {
            int $$47;
            int $$48;
            int $$37 = $$36 / $$19;
            int $$38 = $$36 % $$19;
            int $$39 = $$26 + $$37 * $$25 + $$37 * 5;
            int $$40 = $$27 + $$38 * 9;
            $$02.a($$39, $$40, $$39 + $$25, $$40 + 8, n2);
            RenderSystem.enableBlend();
            if ($$36 >= $$4.size()) continue;
            fzq $$41 = $$4.get($$36);
            b $$42 = (b)$$5.get($$36);
            GameProfile $$43 = $$41.a();
            if ($$21) {
                cmx $$44 = this.q.r.b($$43.getId());
                boolean $$45 = $$44 != null && glk.e($$44);
                boolean $$46 = $$44 != null && $$44.a(cmy.g);
                fjl.a($$02, $$41.g().a(), $$39, $$40, 8, $$46, $$45);
                $$39 += 9;
            }
            $$02.b(this.q.h, $$42.a, $$39, $$40, $$41.e() == dct.d ? -1862270977 : -1);
            if ($$3 != null && $$41.e() != dct.d && ($$48 = ($$47 = $$39 + $$7 + 1) + $$24) - $$47 > 5) {
                this.a($$3, $$40, $$42, $$47, $$48, $$43.getId(), $$02);
            }
            this.a($$02, $$25, $$39 - ($$21 ? 9 : 0), $$40, $$41);
        }
        if ($$31 != null) {
            $$02.a($$12 / 2 - $$28 / 2 - 1, ($$27 += $$19 * 9 + 1) - 1, $$12 / 2 + $$28 / 2 + 1, $$27 + $$31.size() * this.q.h.b, Integer.MIN_VALUE);
            for (aya $$49 : $$31) {
                int $$50 = this.q.h.a($$49);
                $$02.b(this.q.h, $$49, $$12 / 2 - $$50 / 2, $$27, -1);
                $$27 += this.q.h.b;
            }
        }
    }

    protected void a(fhz $$0, int $$1, int $$2, int $$3, fzq $$4) {
        akr $$10;
        if ($$4.f() < 0) {
            akr $$5 = b;
        } else if ($$4.f() < 150) {
            akr $$6 = g;
        } else if ($$4.f() < 300) {
            akr $$7 = f;
        } else if ($$4.f() < 600) {
            akr $$8 = e;
        } else if ($$4.f() < 1000) {
            akr $$9 = d;
        } else {
            $$10 = c;
        }
        $$0.c().a();
        $$0.c().a(0.0f, 0.0f, 100.0f);
        $$0.a($$10, $$2 + $$1 - 11, $$3, 10, 8);
        $$0.c().b();
    }

    private void a(exy $$0, int $$1, b $$2, int $$3, int $$4, UUID $$5, fhz $$6) {
        if ($$0.h() == eyj.a.b) {
            this.a($$1, $$3, $$4, $$5, $$6, $$2.b);
        } else if ($$2.c != null) {
            $$6.b(this.q.h, $$2.c, $$4 - $$2.d, $$1, 0xFFFFFF);
        }
    }

    private void a(int $$0, int $$12, int $$2, UUID $$3, fhz $$4, int $$5) {
        a $$6 = this.v.computeIfAbsent($$3, $$1 -> new a($$5));
        $$6.a($$5, this.r.e());
        int $$7 = ayo.e(Math.max($$5, $$6.a()), 2);
        int $$8 = Math.max($$5, Math.max($$6.a(), 20)) / 2;
        boolean $$9 = $$6.a(this.r.e());
        if ($$7 <= 0) {
            return;
        }
        int $$10 = ayo.d(Math.min((float)($$2 - $$12 - 4) / (float)$$8, 9.0f));
        if ($$10 <= 3) {
            xn $$16;
            float $$11 = ayo.a((float)$$5 / 20.0f, 0.0f, 1.0f);
            int $$122 = (int)((1.0f - $$11) * 255.0f) << 16 | (int)($$11 * 255.0f) << 8;
            float $$13 = (float)$$5 / 2.0f;
            xn $$14 = wz.a("multiplayer.player.list.hp", Float.valueOf($$13));
            if ($$2 - this.q.h.a($$14) >= $$12) {
                xn $$15 = $$14;
            } else {
                $$16 = wz.b(Float.toString($$13));
            }
            $$4.b(this.q.h, $$16, ($$2 + $$12 - this.q.h.a($$16)) / 2, $$0, $$122);
            return;
        }
        akr $$17 = $$9 ? h : i;
        for (int $$18 = $$7; $$18 < $$8; ++$$18) {
            $$4.a($$17, $$12 + $$18 * $$10, $$0, 9, 9);
        }
        for (int $$19 = 0; $$19 < $$7; ++$$19) {
            $$4.a($$17, $$12 + $$19 * $$10, $$0, 9, 9);
            if ($$9) {
                if ($$19 * 2 + 1 < $$6.a()) {
                    $$4.a(j, $$12 + $$19 * $$10, $$0, 9, 9);
                }
                if ($$19 * 2 + 1 == $$6.a()) {
                    $$4.a(k, $$12 + $$19 * $$10, $$0, 9, 9);
                }
            }
            if ($$19 * 2 + 1 < $$5) {
                $$4.a($$19 >= 10 ? l : m, $$12 + $$19 * $$10, $$0, 9, 9);
            }
            if ($$19 * 2 + 1 != $$5) continue;
            $$4.a($$19 >= 10 ? n : o, $$12 + $$19 * $$10, $$0, 9, 9);
        }
    }

    public void a(@Nullable wz $$0) {
        this.s = $$0;
    }

    public void b(@Nullable wz $$0) {
        this.t = $$0;
    }

    public void a() {
        this.t = null;
        this.s = null;
    }

    static final class b
    extends Record {
        final wz a;
        final int b;
        @Nullable
        final wz c;
        final int d;

        b(wz $$0, int $$1, @Nullable wz $$2, int $$3) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
            this.d = $$3;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "name;score;formattedScore;scoreWidth", "a", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "name;score;formattedScore;scoreWidth", "a", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "name;score;formattedScore;scoreWidth", "a", "b", "c", "d"}, this, $$0);
        }

        public wz a() {
            return this.a;
        }

        public int b() {
            return this.b;
        }

        @Nullable
        public wz c() {
            return this.c;
        }

        public int d() {
            return this.d;
        }
    }

    static class a {
        private static final long a = 20L;
        private static final long b = 20L;
        private static final long c = 10L;
        private int d;
        private int e;
        private long f;
        private long g;

        public a(int $$0) {
            this.e = $$0;
            this.d = $$0;
        }

        public void a(int $$0, long $$1) {
            if ($$0 != this.d) {
                long $$2 = $$0 < this.d ? 20L : 10L;
                this.g = $$1 + $$2;
                this.d = $$0;
                this.f = $$1;
            }
            if ($$1 - this.f > 20L) {
                this.e = $$0;
            }
        }

        public int a() {
            return this.e;
        }

        public boolean a(long $$0) {
            return this.g > $$0 && (this.g - $$0) % 6L >= 3L;
        }
    }
}

