/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Function;
import javax.annotation.Nullable;

public class brx
implements cpi {
    public static final Codec<jm<brx>> a = lt.d.s();
    public static final yx<wk, jm<brx>> b = yv.b(lu.W);
    private static final int c = ayo.d(38.25f);
    private final Map<jm<bur>, a> d = new Object2ObjectOpenHashMap();
    private final bry e;
    private final int f;
    private final Function<brz, lk> g;
    @Nullable
    private String h;
    private int i;
    private Optional<avo> j = Optional.empty();
    private cpl k = cpn.f;

    protected brx(bry $$0, int $$12) {
        this.e = $$0;
        this.f = $$12;
        this.g = $$1 -> {
            int $$2 = $$1.f() ? c : 255;
            return lf.a(lm.u, axy.b.b($$2, $$12));
        };
    }

    protected brx(bry $$0, int $$12, lk $$2) {
        this.e = $$0;
        this.f = $$12;
        this.g = $$1 -> $$2;
    }

    public int b() {
        return this.i;
    }

    public boolean a(btn $$0, int $$1) {
        return true;
    }

    public void a(@Nullable bsr $$0, @Nullable bsr $$1, btn $$2, int $$3, double $$4) {
        this.a($$2, $$3);
    }

    public boolean a(int $$0, int $$1) {
        return false;
    }

    public void b(btn $$0, int $$1) {
    }

    public void c(btn $$0, int $$12) {
        this.j.ifPresent($$1 -> $$0.dO().a(null, $$0.dt(), $$0.dv(), $$0.dz(), (avo)$$1, $$0.de(), 1.0f, 1.0f));
    }

    public void a(btn $$0, int $$1, bsr.c $$2) {
    }

    public void a(btn $$0, int $$1, brk $$2, float $$3) {
    }

    public boolean a() {
        return false;
    }

    protected String c() {
        if (this.h == null) {
            this.h = ad.a("effect", lt.d.b(this));
        }
        return this.h;
    }

    public String d() {
        return this.c();
    }

    public wz e() {
        return wz.c(this.d());
    }

    public bry f() {
        return this.e;
    }

    public int g() {
        return this.f;
    }

    public brx a(jm<bur> $$0, akr $$1, double $$2, buu.a $$3) {
        this.d.put($$0, new a($$1, $$2, $$3));
        return this;
    }

    public brx a(int $$0) {
        this.i = $$0;
        return this;
    }

    public void a(int $$0, BiConsumer<jm<bur>, buu> $$1) {
        this.d.forEach(($$2, $$3) -> $$1.accept((jm<bur>)$$2, $$3.a($$0)));
    }

    public void a(but $$0) {
        for (Map.Entry<jm<bur>, a> $$1 : this.d.entrySet()) {
            bus $$2 = $$0.a($$1.getKey());
            if ($$2 == null) continue;
            $$2.c($$1.getValue().a());
        }
    }

    public void a(but $$0, int $$1) {
        for (Map.Entry<jm<bur>, a> $$2 : this.d.entrySet()) {
            bus $$3 = $$0.a($$2.getKey());
            if ($$3 == null) continue;
            $$3.c($$2.getValue().a());
            $$3.d($$2.getValue().a($$1));
        }
    }

    public boolean h() {
        return this.e == bry.a;
    }

    public lk a(brz $$0) {
        return this.g.apply($$0);
    }

    public brx a(avo $$0) {
        this.j = Optional.of($$0);
        return this;
    }

    public brx a(cpj ... $$0) {
        this.k = cpn.d.a($$0);
        return this;
    }

    @Override
    public cpl i() {
        return this.k;
    }

    record a(akr a, double b, buu.a c) {
        public buu a(int $$0) {
            return new buu(this.a, this.b * (double)($$0 + 1), this.c);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "id;amount;operation", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "id;amount;operation", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "id;amount;operation", "a", "b", "c"}, this, $$0);
        }
    }
}

