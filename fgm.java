/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 */
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;

public class fgm
implements Comparable<fgm> {
    private static final Map<String, fgm> h = Maps.newHashMap();
    private static final Map<fae.a, fgm> i = Maps.newHashMap();
    private static final Set<String> j = Sets.newHashSet();
    public static final String a = "key.categories.movement";
    public static final String b = "key.categories.misc";
    public static final String c = "key.categories.multiplayer";
    public static final String d = "key.categories.gameplay";
    public static final String e = "key.categories.inventory";
    public static final String f = "key.categories.ui";
    public static final String g = "key.categories.creative";
    private static final Map<String, Integer> k = ad.a(Maps.newHashMap(), $$0 -> {
        $$0.put(a, 1);
        $$0.put(d, 2);
        $$0.put(e, 3);
        $$0.put(g, 4);
        $$0.put(c, 5);
        $$0.put(f, 6);
        $$0.put(b, 7);
    });
    private final String l;
    private final fae.a m;
    private final String n;
    private fae.a o;
    private boolean p;
    private int q;

    public static void a(fae.a $$0) {
        fgm $$1 = i.get($$0);
        if ($$1 != null) {
            ++$$1.q;
        }
    }

    public static void a(fae.a $$0, boolean $$1) {
        fgm $$2 = i.get($$0);
        if ($$2 != null) {
            $$2.a($$1);
        }
    }

    public static void a() {
        for (fgm $$0 : h.values()) {
            if ($$0.o.a() != fae.b.a || $$0.o.b() == fae.bv.b()) continue;
            $$0.a(fae.a(fgo.Q().aM().j(), $$0.o.b()));
        }
    }

    public static void b() {
        for (fgm $$0 : h.values()) {
            $$0.n();
        }
    }

    public static void c() {
        for (fgm $$0 : h.values()) {
            if (!($$0 instanceof fha)) continue;
            fha $$1 = (fha)$$0;
            $$1.n();
        }
    }

    public static void d() {
        i.clear();
        for (fgm $$0 : h.values()) {
            i.put($$0.o, $$0);
        }
    }

    public fgm(String $$0, int $$1, String $$2) {
        this($$0, fae.b.a, $$1, $$2);
    }

    public fgm(String $$0, fae.b $$1, int $$2, String $$3) {
        this.l = $$0;
        this.m = this.o = $$1.a($$2);
        this.n = $$3;
        h.put($$0, this);
        i.put(this.o, this);
        j.add($$3);
    }

    public boolean e() {
        return this.p;
    }

    public String f() {
        return this.n;
    }

    public boolean g() {
        if (this.q == 0) {
            return false;
        }
        --this.q;
        return true;
    }

    private void n() {
        this.q = 0;
        this.a(false);
    }

    public String h() {
        return this.l;
    }

    public fae.a i() {
        return this.m;
    }

    public void b(fae.a $$0) {
        this.o = $$0;
    }

    public int a(fgm $$0) {
        if (this.n.equals($$0.n)) {
            return grr.a(this.l, new Object[0]).compareTo(grr.a($$0.l, new Object[0]));
        }
        return k.get(this.n).compareTo(k.get($$0.n));
    }

    public static Supplier<wz> a(String $$0) {
        fgm $$1 = h.get($$0);
        if ($$1 == null) {
            return () -> wz.c($$0);
        }
        return $$1::k;
    }

    public boolean b(fgm $$0) {
        return this.o.equals($$0.o);
    }

    public boolean j() {
        return this.o.equals(fae.bv);
    }

    public boolean a(int $$0, int $$1) {
        if ($$0 == fae.bv.b()) {
            return this.o.a() == fae.b.b && this.o.b() == $$1;
        }
        return this.o.a() == fae.b.a && this.o.b() == $$0;
    }

    public boolean a(int $$0) {
        return this.o.a() == fae.b.c && this.o.b() == $$0;
    }

    public wz k() {
        return this.o.d();
    }

    public boolean l() {
        return this.o.equals(this.m);
    }

    public String m() {
        return this.o.c();
    }

    public void a(boolean $$0) {
        this.p = $$0;
    }

    @Override
    public /* synthetic */ int compareTo(Object object) {
        return this.a((fgm)object);
    }
}

