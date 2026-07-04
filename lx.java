/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Optional;
import javax.annotation.Nullable;

public class lx {
    private final dfy a;
    final Map<b, dfy> b = Maps.newHashMap();
    boolean c = true;
    boolean d = true;
    @Nullable
    String e;
    @Nullable
    String f;

    lx(dfy $$0) {
        this.a = $$0;
    }

    public dfy a() {
        return this.a;
    }

    public Map<b, dfy> b() {
        return this.b;
    }

    public dfy a(b $$0) {
        return this.b.get((Object)$$0);
    }

    public boolean c() {
        return this.c;
    }

    public boolean d() {
        return this.d;
    }

    public Optional<String> e() {
        if (azl.h(this.e)) {
            return Optional.empty();
        }
        return Optional.of(this.e);
    }

    public Optional<String> f() {
        if (azl.h(this.f)) {
            return Optional.empty();
        }
        return Optional.of(this.f);
    }

    public static class a {
        private final lx a;

        public a(dfy $$0) {
            this.a = new lx($$0);
        }

        public lx a() {
            return this.a;
        }

        public a a(dfy $$0) {
            this.a.b.put(lx$b.a, $$0);
            return this;
        }

        public a b(dfy $$0) {
            this.a.b.put(lx$b.b, $$0);
            return this;
        }

        public a c(dfy $$0) {
            this.a.b.put(lx$b.j, $$0);
            return this;
        }

        public a d(dfy $$0) {
            this.a.b.put(lx$b.c, $$0);
            return this;
        }

        public a e(dfy $$0) {
            this.a.b.put(lx$b.d, $$0);
            return this;
        }

        public a f(dfy $$0) {
            this.a.b.put(lx$b.e, $$0);
            return this;
        }

        public a g(dfy $$0) {
            this.a.b.put(lx$b.f, $$0);
            return this;
        }

        public a h(dfy $$0) {
            this.a.b.put(lx$b.g, $$0);
            return this;
        }

        public a i(dfy $$0) {
            this.a.b.put(lx$b.h, $$0);
            return this;
        }

        public a j(dfy $$0) {
            this.a.b.put(lx$b.i, $$0);
            return this;
        }

        public a a(dfy $$0, dfy $$1) {
            this.a.b.put(lx$b.k, $$0);
            this.a.b.put(lx$b.r, $$1);
            return this;
        }

        public a k(dfy $$0) {
            this.a.b.put(lx$b.l, $$0);
            return this;
        }

        public a l(dfy $$0) {
            this.a.b.put(lx$b.m, $$0);
            return this;
        }

        public a m(dfy $$0) {
            this.a.b.put(lx$b.n, $$0);
            return this;
        }

        public a n(dfy $$0) {
            this.a.b.put(lx$b.o, $$0);
            return this;
        }

        public a o(dfy $$0) {
            this.a.b.put(lx$b.p, $$0);
            return this;
        }

        public a p(dfy $$0) {
            this.a.b.put(lx$b.q, $$0);
            return this;
        }

        public a b() {
            this.a.c = false;
            return this;
        }

        public a c() {
            this.a.d = false;
            return this;
        }

        public a a(String $$0) {
            this.a.e = $$0;
            return this;
        }

        public a b(String $$0) {
            this.a.f = $$0;
            return this;
        }
    }

    public static final class b
    extends Enum<b> {
        public static final /* enum */ b a = new b("button");
        public static final /* enum */ b b = new b("chiseled");
        public static final /* enum */ b c = new b("cracked");
        public static final /* enum */ b d = new b("cut");
        public static final /* enum */ b e = new b("door");
        public static final /* enum */ b f = new b("fence");
        public static final /* enum */ b g = new b("fence");
        public static final /* enum */ b h = new b("fence_gate");
        public static final /* enum */ b i = new b("fence_gate");
        public static final /* enum */ b j = new b("mosaic");
        public static final /* enum */ b k = new b("sign");
        public static final /* enum */ b l = new b("slab");
        public static final /* enum */ b m = new b("stairs");
        public static final /* enum */ b n = new b("pressure_plate");
        public static final /* enum */ b o = new b("polished");
        public static final /* enum */ b p = new b("trapdoor");
        public static final /* enum */ b q = new b("wall");
        public static final /* enum */ b r = new b("wall_sign");
        private final String s;
        private static final /* synthetic */ b[] t;

        public static b[] values() {
            return (b[])t.clone();
        }

        public static b valueOf(String $$0) {
            return Enum.valueOf(b.class, $$0);
        }

        private b(String $$0) {
            this.s = $$0;
        }

        public String a() {
            return this.s;
        }

        private static /* synthetic */ b[] b() {
            return new b[]{a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r};
        }

        static {
            t = lx$b.b();
        }
    }
}

