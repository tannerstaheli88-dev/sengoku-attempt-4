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
import java.util.Optional;

public class eh
extends dv<a> {
    @Override
    public Codec<a> a() {
        return a.a;
    }

    public void a(aqv $$0, jd $$12) {
        double $$2 = $$0.dt() - (double)$$12.u();
        double $$3 = $$0.dz() - (double)$$12.w();
        double $$4 = $$2 * $$2 + $$3 * $$3;
        this.a($$0, (T $$1) -> $$1.a($$4));
    }

    public static final class a
    extends Record
    implements dv.a {
        private final Optional<bg> b;
        private final dh.c c;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bv.b.optionalFieldOf("player").forGetter(a::a), (App)dh.c.d.optionalFieldOf("distance", (Object)dh.c.c).forGetter(a::b)).apply((Applicative)$$0, a::new));

        public a(Optional<bg> $$0, dh.c $$1) {
            this.b = $$0;
            this.c = $$1;
        }

        public boolean a(double $$0) {
            return this.c.e($$0);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "player;distance", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "player;distance", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "player;distance", "b", "c"}, this, $$0);
        }

        @Override
        public Optional<bg> a() {
            return this.b;
        }

        public dh.c b() {
            return this.c;
        }
    }
}

