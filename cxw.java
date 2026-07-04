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

public final class cxw
extends Record {
    private final List<a> d;
    public static final cxw a = new cxw(List.of());
    public static final Codec<cxw> b = cxw$a.a.listOf().xmap(cxw::new, cxw::a);
    public static final yx<wk, cxw> c = cxw$a.b.a(yv.a()).a(cxw::new, cxw::a);

    public cxw(List<a> $$0) {
        this.d = $$0;
    }

    public cxw a(a $$0) {
        return new cxw(ad.a(this.d, $$0));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cxw.class, "effects", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cxw.class, "effects", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cxw.class, "effects", "d"}, this, $$0);
    }

    public List<a> a() {
        return this.d;
    }

    public static final class a
    extends Record {
        private final jm<brx> c;
        private final int d;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)brx.a.fieldOf("id").forGetter(a::b), (App)Codec.INT.lenientOptionalFieldOf("duration", (Object)160).forGetter(a::c)).apply((Applicative)$$0, a::new));
        public static final yx<wk, a> b = yx.a(brx.b, a::b, yv.g, a::c, a::new);

        public a(jm<brx> $$0, int $$1) {
            this.c = $$0;
            this.d = $$1;
        }

        public brz a() {
            return new brz(this.c, this.d);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "effect;duration", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "effect;duration", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "effect;duration", "c", "d"}, this, $$0);
        }

        public jm<brx> b() {
            return this.c;
        }

        public int c() {
            return this.d;
        }
    }
}

