/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;

public final class ejx
extends Record {
    private final List<a> c;
    private final eko d;
    public static final Codec<ejx> a = RecordCodecBuilder.create($$0 -> $$0.group((App)ejx$a.a.listOf().fieldOf("structures").forGetter(ejx::a), (App)eko.b.fieldOf("placement").forGetter(ejx::b)).apply((Applicative)$$0, ejx::new));
    public static final Codec<jm<ejx>> b = akn.a(lu.aT, a);

    public ejx(jm<ejr> $$0, eko $$1) {
        this(List.of(new a($$0, 1)), $$1);
    }

    public ejx(List<a> $$0, eko $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    public static a a(jm<ejr> $$0, int $$1) {
        return new a($$0, $$1);
    }

    public static a a(jm<ejr> $$0) {
        return new a($$0, 1);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ejx.class, "structures;placement", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ejx.class, "structures;placement", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ejx.class, "structures;placement", "c", "d"}, this, $$0);
    }

    public List<a> a() {
        return this.c;
    }

    public eko b() {
        return this.d;
    }

    public static final class a
    extends Record {
        private final jm<ejr> b;
        private final int c;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)ejr.b.fieldOf("structure").forGetter(a::a), (App)axw.l.fieldOf("weight").forGetter(a::b)).apply((Applicative)$$0, a::new));

        public a(jm<ejr> $$0, int $$1) {
            this.b = $$0;
            this.c = $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "structure;weight", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "structure;weight", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "structure;weight", "b", "c"}, this, $$0);
        }

        public jm<ejr> a() {
            return this.b;
        }

        public int b() {
            return this.c;
        }
    }
}

