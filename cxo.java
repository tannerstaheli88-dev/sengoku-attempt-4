/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterables
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.Iterables;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.OptionalInt;
import java.util.stream.Stream;

public final class cxo {
    private static final int d = -1;
    private static final int e = 256;
    public static final cxo a = new cxo(jv.a());
    public static final Codec<cxo> b = cxo$a.a.sizeLimitedListOf(256).xmap(cxo::b, cxo::f);
    public static final yx<wk, cxo> c = cuq.h.a(yv.c(256)).a(cxo::new, $$0 -> $$0.f);
    private final jv<cuq> f;
    private final int g;

    private cxo(jv<cuq> $$0) {
        if ($$0.size() > 256) {
            throw new IllegalArgumentException("Got " + $$0.size() + " items, but maximum is 256");
        }
        this.f = $$0;
        this.g = cuq.a($$0);
    }

    private cxo(int $$0) {
        this(jv.a($$0, cuq.l));
    }

    private cxo(List<cuq> $$0) {
        this($$0.size());
        for (int $$1 = 0; $$1 < $$0.size(); ++$$1) {
            this.f.set($$1, $$0.get($$1));
        }
    }

    private static cxo b(List<a> $$0) {
        OptionalInt $$1 = $$0.stream().mapToInt(a::a).max();
        if ($$1.isEmpty()) {
            return a;
        }
        cxo $$2 = new cxo($$1.getAsInt() + 1);
        for (a $$3 : $$0) {
            $$2.f.set($$3.a(), $$3.b());
        }
        return $$2;
    }

    public static cxo a(List<cuq> $$0) {
        int $$1 = cxo.c($$0);
        if ($$1 == -1) {
            return a;
        }
        cxo $$2 = new cxo($$1 + 1);
        for (int $$3 = 0; $$3 <= $$1; ++$$3) {
            $$2.f.set($$3, $$0.get($$3).s());
        }
        return $$2;
    }

    private static int c(List<cuq> $$0) {
        for (int $$1 = $$0.size() - 1; $$1 >= 0; --$$1) {
            if ($$0.get($$1).e()) continue;
            return $$1;
        }
        return -1;
    }

    private List<a> f() {
        ArrayList<a> $$0 = new ArrayList<a>();
        for (int $$1 = 0; $$1 < this.f.size(); ++$$1) {
            cuq $$2 = this.f.get($$1);
            if ($$2.e()) continue;
            $$0.add(new a($$1, $$2));
        }
        return $$0;
    }

    public void a(jv<cuq> $$0) {
        for (int $$1 = 0; $$1 < $$0.size(); ++$$1) {
            cuq $$2 = $$1 < this.f.size() ? this.f.get($$1) : cuq.l;
            $$0.set($$1, $$2.s());
        }
    }

    public cuq a() {
        return this.f.isEmpty() ? cuq.l : this.f.get(0).s();
    }

    public Stream<cuq> b() {
        return this.f.stream().map(cuq::s);
    }

    public Stream<cuq> c() {
        return this.f.stream().filter($$0 -> !$$0.e()).map(cuq::s);
    }

    public Iterable<cuq> d() {
        return Iterables.filter(this.f, $$0 -> !$$0.e());
    }

    public Iterable<cuq> e() {
        return Iterables.transform(this.d(), cuq::s);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean equals(Object $$0) {
        if (this == $$0) {
            return true;
        }
        if (!($$0 instanceof cxo)) return false;
        cxo $$1 = (cxo)$$0;
        if (!cuq.a(this.f, $$1.f)) return false;
        return true;
    }

    public int hashCode() {
        return this.g;
    }

    static final class a
    extends Record {
        private final int b;
        private final cuq c;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)Codec.intRange((int)0, (int)255).fieldOf("slot").forGetter(a::a), (App)cuq.b.fieldOf("item").forGetter(a::b)).apply((Applicative)$$0, a::new));

        a(int $$0, cuq $$1) {
            this.b = $$0;
            this.c = $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "index;item", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "index;item", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "index;item", "b", "c"}, this, $$0);
        }

        public int a() {
            return this.b;
        }

        public cuq b() {
            return this.c;
        }
    }
}

