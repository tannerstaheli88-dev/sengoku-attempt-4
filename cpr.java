/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Optional;

public final class cpr
extends Record {
    private final int c;
    private final float d;
    private final boolean e;
    private final float f;
    private final Optional<cuq> g;
    private final List<b> h;
    private static final float i = 1.6f;
    public static final Codec<cpr> a = RecordCodecBuilder.create($$0 -> $$0.group((App)axw.k.fieldOf("nutrition").forGetter(cpr::b), (App)Codec.FLOAT.fieldOf("saturation").forGetter(cpr::c), (App)Codec.BOOL.optionalFieldOf("can_always_eat", (Object)false).forGetter(cpr::d), (App)axw.m.optionalFieldOf("eat_seconds", (Object)Float.valueOf(1.6f)).forGetter(cpr::e), (App)cuq.c.optionalFieldOf("using_converts_to").forGetter(cpr::f), (App)cpr$b.a.listOf().optionalFieldOf("effects", List.of()).forGetter(cpr::g)).apply((Applicative)$$0, cpr::new));
    public static final yx<wk, cpr> b = yx.a(yv.g, cpr::b, yv.i, cpr::c, yv.b, cpr::d, yv.i, cpr::e, cuq.i.a(yv::a), cpr::f, cpr$b.b.a(yv.a()), cpr::g, cpr::new);

    public cpr(int $$0, float $$1, boolean $$2, float $$3, Optional<cuq> $$4, List<b> $$5) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
        this.f = $$3;
        this.g = $$4;
        this.h = $$5;
    }

    public int a() {
        return (int)(this.f * 20.0f);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cpr.class, "nutrition;saturation;canAlwaysEat;eatSeconds;usingConvertsTo;effects", "c", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cpr.class, "nutrition;saturation;canAlwaysEat;eatSeconds;usingConvertsTo;effects", "c", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cpr.class, "nutrition;saturation;canAlwaysEat;eatSeconds;usingConvertsTo;effects", "c", "d", "e", "f", "g", "h"}, this, $$0);
    }

    public int b() {
        return this.c;
    }

    public float c() {
        return this.d;
    }

    public boolean d() {
        return this.e;
    }

    public float e() {
        return this.f;
    }

    public Optional<cuq> f() {
        return this.g;
    }

    public List<b> g() {
        return this.h;
    }

    public static final class b
    extends Record {
        private final brz c;
        private final float d;
        public static final Codec<b> a = RecordCodecBuilder.create($$0 -> $$0.group((App)brz.d.fieldOf("effect").forGetter(b::a), (App)Codec.floatRange((float)0.0f, (float)1.0f).optionalFieldOf("probability", (Object)Float.valueOf(1.0f)).forGetter(b::b)).apply((Applicative)$$0, b::new));
        public static final yx<wk, b> b = yx.a(brz.e, b::a, yv.i, b::b, b::new);

        public b(brz $$0, float $$1) {
            this.c = $$0;
            this.d = $$1;
        }

        public brz a() {
            return new brz(this.c);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "effect;probability", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "effect;probability", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "effect;probability", "c", "d"}, this, $$0);
        }

        public float b() {
            return this.d;
        }
    }

    public static class a {
        private int a;
        private float b;
        private boolean c;
        private float d = 1.6f;
        private Optional<cuq> e = Optional.empty();
        private final ImmutableList.Builder<b> f = ImmutableList.builder();

        public a a(int $$0) {
            this.a = $$0;
            return this;
        }

        public a a(float $$0) {
            this.b = $$0;
            return this;
        }

        public a a() {
            this.c = true;
            return this;
        }

        public a b() {
            this.d = 0.8f;
            return this;
        }

        public a a(brz $$0, float $$1) {
            this.f.add((Object)new b($$0, $$1));
            return this;
        }

        public a a(dcv $$0) {
            this.e = Optional.of(new cuq($$0));
            return this;
        }

        public cpr c() {
            float $$0 = cpp.a(this.a, this.b);
            return new cpr(this.a, $$0, this.c, this.d, this.e, (List<b>)this.f.build());
        }
    }
}

