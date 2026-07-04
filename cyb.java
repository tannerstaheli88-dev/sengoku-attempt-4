/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  com.google.common.collect.Lists
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Optional;
import javax.annotation.Nullable;

public final class cyb
extends Record
implements cxe<wz, cyb> {
    private final arl<String> k;
    private final String l;
    private final int m;
    private final List<arl<wz>> n;
    private final boolean o;
    public static final cyb a = new cyb(arl.a(""), "", 0, List.of(), true);
    public static final int b = Short.MAX_VALUE;
    public static final int c = 16;
    public static final int d = 32;
    public static final int e = 3;
    public static final int f = 2;
    public static final Codec<wz> g = xb.a(Short.MAX_VALUE);
    public static final Codec<List<arl<wz>>> h = cyb.a(g);
    public static final Codec<cyb> i = RecordCodecBuilder.create($$0 -> $$0.group((App)arl.a(Codec.string((int)0, (int)32)).fieldOf("title").forGetter(cyb::d), (App)Codec.STRING.fieldOf("author").forGetter(cyb::e), (App)axw.a(0, 3).optionalFieldOf("generation", (Object)0).forGetter(cyb::f), (App)h.optionalFieldOf("pages", List.of()).forGetter(cyb::a), (App)Codec.BOOL.optionalFieldOf("resolved", (Object)false).forGetter(cyb::g)).apply((Applicative)$$0, cyb::new));
    public static final yx<wk, cyb> j = yx.a(arl.a(yv.b(32)), cyb::d, yv.l, cyb::e, yv.g, cyb::f, arl.a(xb.b).a(yv.a()), cyb::a, yv.b, cyb::g, cyb::new);

    public cyb(arl<String> $$0, String $$1, int $$2, List<arl<wz>> $$3, boolean $$4) {
        if ($$2 < 0 || $$2 > 3) {
            throw new IllegalArgumentException("Generation was " + $$2 + ", but must be between 0 and 3");
        }
        this.k = $$0;
        this.l = $$1;
        this.m = $$2;
        this.n = $$3;
        this.o = $$4;
    }

    private static Codec<arl<wz>> b(Codec<wz> $$0) {
        return arl.a($$0);
    }

    public static Codec<List<arl<wz>>> a(Codec<wz> $$0) {
        return cyb.b($$0).listOf();
    }

    @Nullable
    public cyb b() {
        if (this.m >= 2) {
            return null;
        }
        return new cyb(this.k, this.l, this.m + 1, this.n, this.o);
    }

    @Nullable
    public cyb a(et $$0, @Nullable cmx $$1) {
        if (this.o) {
            return null;
        }
        ImmutableList.Builder $$2 = ImmutableList.builderWithExpectedSize((int)this.n.size());
        for (arl<wz> $$3 : this.n) {
            Optional<arl<wz>> $$4 = cyb.a($$0, $$1, $$3);
            if ($$4.isEmpty()) {
                return null;
            }
            $$2.add($$4.get());
        }
        return new cyb(this.k, this.l, this.m, (List<arl<wz>>)$$2.build(), true);
    }

    public cyb c() {
        return new cyb(this.k, this.l, this.m, this.n, true);
    }

    private static Optional<arl<wz>> a(et $$0, @Nullable cmx $$1, arl<wz> $$22) {
        return $$22.b((T $$2) -> {
            try {
                xn $$3 = xc.a($$0, $$2, (bsr)$$1, 0);
                if (cyb.a($$3, $$0.v())) {
                    return Optional.empty();
                }
                return Optional.of($$3);
            }
            catch (Exception $$4) {
                return Optional.of($$2);
            }
        });
    }

    private static boolean a(wz $$0, jo.a $$1) {
        return wz.a.a($$0, $$1).length() > Short.MAX_VALUE;
    }

    public List<wz> a(boolean $$0) {
        return Lists.transform(this.n, $$1 -> (wz)$$1.a($$0));
    }

    public cyb b(List<arl<wz>> $$0) {
        return new cyb(this.k, this.l, this.m, $$0, false);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cyb.class, "title;author;generation;pages;resolved", "k", "l", "m", "n", "o"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cyb.class, "title;author;generation;pages;resolved", "k", "l", "m", "n", "o"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cyb.class, "title;author;generation;pages;resolved", "k", "l", "m", "n", "o"}, this, $$0);
    }

    public arl<String> d() {
        return this.k;
    }

    public String e() {
        return this.l;
    }

    public int f() {
        return this.m;
    }

    @Override
    public List<arl<wz>> a() {
        return this.n;
    }

    public boolean g() {
        return this.o;
    }

    @Override
    public /* synthetic */ Object a(List list) {
        return this.b(list);
    }
}

