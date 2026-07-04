/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.Dynamic
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  it.unimi.dsi.fastutil.objects.Object2IntMap$Entry
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 *  it.unimi.dsi.fastutil.objects.ObjectArrayList
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.annotations.VisibleForTesting;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class dmu {
    public static final int a = 24;
    public static final int b = 1000;
    public static final float c = 0.5f;
    private static final int e = 32;
    public static final int d = 11;
    final boolean f;
    private final awu<dfy> g;
    private final int h;
    private final int i;
    private final int j;
    private final int k;
    private List<a> l = new ArrayList<a>();
    private static final Logger m = LogUtils.getLogger();

    public dmu(boolean $$0, awu<dfy> $$1, int $$2, int $$3, int $$4, int $$5) {
        this.f = $$0;
        this.g = $$1;
        this.h = $$2;
        this.i = $$3;
        this.j = $$4;
        this.k = $$5;
    }

    public static dmu a() {
        return new dmu(false, awe.bT, 10, 4, 10, 5);
    }

    public static dmu b() {
        return new dmu(true, awe.bU, 50, 1, 5, 10);
    }

    public awu<dfy> c() {
        return this.g;
    }

    public int d() {
        return this.h;
    }

    public int e() {
        return this.i;
    }

    public int f() {
        return this.j;
    }

    public int g() {
        return this.k;
    }

    public boolean h() {
        return this.f;
    }

    @VisibleForTesting
    public List<a> i() {
        return this.l;
    }

    public void j() {
        this.l.clear();
    }

    public void a(ub $$0) {
        if ($$0.b("cursors", 9)) {
            this.l.clear();
            List $$1 = dmu$a.b.listOf().parse(new Dynamic((DynamicOps)up.a, (Object)$$0.c("cursors", 10))).resultOrPartial(arg_0 -> ((Logger)m).error(arg_0)).orElseGet(ArrayList::new);
            int $$2 = Math.min($$1.size(), 32);
            for (int $$3 = 0; $$3 < $$2; ++$$3) {
                this.a((a)$$1.get($$3));
            }
        }
    }

    public void b(ub $$0) {
        dmu$a.b.listOf().encodeStart((DynamicOps)up.a, this.l).resultOrPartial(arg_0 -> ((Logger)m).error(arg_0)).ifPresent($$1 -> $$0.a("cursors", (uy)$$1));
    }

    public void a(jd $$0, int $$1) {
        while ($$1 > 0) {
            int $$2 = Math.min($$1, 1000);
            this.a(new a($$0, $$2));
            $$1 -= $$2;
        }
    }

    private void a(a $$0) {
        if (this.l.size() >= 32) {
            return;
        }
        this.l.add($$0);
    }

    public void a(dcx $$0, jd $$12, ayw $$22, boolean $$3) {
        if (this.l.isEmpty()) {
            return;
        }
        ArrayList<a> $$4 = new ArrayList<a>();
        HashMap<jd, a> $$5 = new HashMap<jd, a>();
        Object2IntOpenHashMap $$6 = new Object2IntOpenHashMap();
        for (a $$7 : this.l) {
            $$7.a($$0, $$12, $$22, this, $$3);
            if ($$7.e <= 0) {
                $$0.c(3006, $$7.a(), 0);
                continue;
            }
            jd $$8 = $$7.a();
            $$6.computeInt((Object)$$8, ($$1, $$2) -> ($$2 == null ? 0 : $$2) + $$0.e);
            a $$9 = (a)$$5.get($$8);
            if ($$9 == null) {
                $$5.put($$8, $$7);
                $$4.add($$7);
                continue;
            }
            if (!this.h() && $$7.e + $$9.e <= 1000) {
                $$9.a($$7);
                continue;
            }
            $$4.add($$7);
            if ($$7.e >= $$9.e) continue;
            $$5.put($$8, $$7);
        }
        for (Object2IntMap.Entry $$10 : $$6.object2IntEntrySet()) {
            Set<ji> $$14;
            jd $$11 = (jd)$$10.getKey();
            int $$122 = $$10.getIntValue();
            a $$13 = (a)$$5.get($$11);
            Set<ji> set = $$14 = $$13 == null ? null : $$13.d();
            if ($$122 <= 0 || $$14 == null) continue;
            int $$15 = (int)(Math.log1p($$122) / (double)2.3f) + 1;
            int $$16 = ($$15 << 6) + dky.a($$14);
            $$0.c(3006, $$11, $$16);
        }
        this.l = $$4;
    }

    private static /* synthetic */ Integer b(a $$0) {
        return 1;
    }

    public static class a {
        private static final ObjectArrayList<kh> c = ad.a(new ObjectArrayList(18), $$02 -> jd.d(new jd(-1, -1, -1), new jd(1, 1, 1)).filter($$0 -> ($$0.u() == 0 || $$0.v() == 0 || $$0.w() == 0) && !$$0.equals(jd.c)).map(jd::j).forEach(arg_0 -> ((ObjectArrayList)$$02).add(arg_0)));
        public static final int a = 1;
        private jd d;
        int e;
        private int f;
        private int g;
        @Nullable
        private Set<ji> h;
        private static final Codec<Set<ji>> i = ji.g.listOf().xmap($$0 -> Sets.newEnumSet((Iterable)$$0, ji.class), Lists::newArrayList);
        public static final Codec<a> b = RecordCodecBuilder.create($$02 -> $$02.group((App)jd.a.fieldOf("pos").forGetter(a::a), (App)Codec.intRange((int)0, (int)1000).fieldOf("charge").orElse((Object)0).forGetter(a::b), (App)Codec.intRange((int)0, (int)1).fieldOf("decay_delay").orElse((Object)1).forGetter(a::c), (App)Codec.intRange((int)0, (int)Integer.MAX_VALUE).fieldOf("update_delay").orElse((Object)0).forGetter($$0 -> $$0.f), (App)i.lenientOptionalFieldOf("facings").forGetter($$0 -> Optional.ofNullable($$0.d()))).apply((Applicative)$$02, a::new));

        private a(jd $$0, int $$1, int $$2, int $$3, Optional<Set<ji>> $$4) {
            this.d = $$0;
            this.e = $$1;
            this.g = $$2;
            this.f = $$3;
            this.h = $$4.orElse(null);
        }

        public a(jd $$0, int $$1) {
            this($$0, $$1, 1, 0, Optional.empty());
        }

        public jd a() {
            return this.d;
        }

        public int b() {
            return this.e;
        }

        public int c() {
            return this.g;
        }

        @Nullable
        public Set<ji> d() {
            return this.h;
        }

        private boolean a(dcx $$0, jd $$1, boolean $$2) {
            if (this.e <= 0) {
                return false;
            }
            if ($$2) {
                return true;
            }
            if ($$0 instanceof aqu) {
                aqu $$3 = (aqu)$$0;
                return $$3.n($$1);
            }
            return false;
        }

        public void a(dcx $$0, jd $$1, ayw $$2, dmu $$3, boolean $$4) {
            if (!this.a($$0, $$1, $$3.f)) {
                return;
            }
            if (this.f > 0) {
                --this.f;
                return;
            }
            dtc $$5 = $$0.a_(this.d);
            dmp $$6 = dmu$a.a($$5);
            if ($$4 && $$6.a($$0, this.d, $$5, this.h, $$3.h())) {
                if ($$6.d()) {
                    $$5 = $$0.a_(this.d);
                    $$6 = dmu$a.a($$5);
                }
                $$0.a(null, this.d, avp.vT, avq.e, 1.0f, 1.0f);
            }
            this.e = $$6.a(this, $$0, $$1, $$2, $$3, $$4);
            if (this.e <= 0) {
                $$6.a($$0, $$5, this.d, $$2);
                return;
            }
            jd $$7 = dmu$a.a($$0, this.d, $$2);
            if ($$7 != null) {
                $$6.a($$0, $$5, this.d, $$2);
                this.d = $$7.j();
                if ($$3.h() && !this.d.a(new kh($$1.u(), this.d.v(), $$1.w()), 15.0)) {
                    this.e = 0;
                    return;
                }
                $$5 = $$0.a_($$7);
            }
            if ($$5.b() instanceof dmp) {
                this.h = dky.m($$5);
            }
            this.g = $$6.j_(this.g);
            this.f = $$6.b();
        }

        void a(a $$0) {
            this.e += $$0.e;
            $$0.e = 0;
            this.f = Math.min(this.f, $$0.f);
        }

        private static dmp a(dtc $$0) {
            dmp $$1;
            dfy dfy2 = $$0.b();
            return dfy2 instanceof dmp ? ($$1 = (dmp)((Object)dfy2)) : dmp.v_;
        }

        private static List<kh> a(ayw $$0) {
            return ad.a(c, $$0);
        }

        @Nullable
        private static jd a(dcx $$0, jd $$1, ayw $$2) {
            jd.a $$3 = $$1.k();
            jd.a $$4 = $$1.k();
            for (kh $$5 : dmu$a.a($$2)) {
                $$4.a((kh)$$1, $$5);
                dtc $$6 = $$0.a_($$4);
                if (!($$6.b() instanceof dmp) || !dmu$a.a($$0, $$1, $$4)) continue;
                $$3.g($$4);
                if (!dmv.a($$0, $$6, $$4)) continue;
                break;
            }
            return $$3.equals($$1) ? null : $$3;
        }

        private static boolean a(dcx $$0, jd $$1, jd $$2) {
            if ($$1.k($$2) == 1) {
                return true;
            }
            jd $$3 = $$2.b($$1);
            ji $$4 = ji.a(ji.a.a, $$3.u() < 0 ? ji.b.b : ji.b.a);
            ji $$5 = ji.a(ji.a.b, $$3.v() < 0 ? ji.b.b : ji.b.a);
            ji $$6 = ji.a(ji.a.c, $$3.w() < 0 ? ji.b.b : ji.b.a);
            if ($$3.u() == 0) {
                return dmu$a.a($$0, $$1, $$5) || dmu$a.a($$0, $$1, $$6);
            }
            if ($$3.v() == 0) {
                return dmu$a.a($$0, $$1, $$4) || dmu$a.a($$0, $$1, $$6);
            }
            return dmu$a.a($$0, $$1, $$4) || dmu$a.a($$0, $$1, $$5);
        }

        private static boolean a(dcx $$0, jd $$1, ji $$2) {
            jd $$3 = $$1.a($$2);
            return !$$0.a_($$3).d($$0, $$3, $$2.g());
        }
    }
}

