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

public class bn
extends dv<a> {
    @Override
    public Codec<a> a() {
        return a.a;
    }

    public void a(aqv $$0, exc $$1) {
        exc $$2 = $$0.dm();
        this.a($$0, (T $$3) -> $$3.a($$0.A(), $$1, $$2));
    }

    public static final class a
    extends Record
    implements dv.a {
        private final Optional<bg> b;
        private final Optional<df> c;
        private final Optional<bm> d;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bv.b.optionalFieldOf("player").forGetter(a::a), (App)df.a.optionalFieldOf("start_position").forGetter(a::b), (App)bm.a.optionalFieldOf("distance").forGetter(a::c)).apply((Applicative)$$0, a::new));

        public a(Optional<bg> $$0, Optional<df> $$1, Optional<bm> $$2) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
        }

        public static ao<a> a(bv.a $$0, bm $$1, df.a $$2) {
            return an.X.a(new a(Optional.of(bv.a($$0)), Optional.of($$2.b()), Optional.of($$1)));
        }

        public static ao<a> a(bv.a $$0, bm $$1) {
            return an.Y.a(new a(Optional.of(bv.a($$0)), Optional.empty(), Optional.of($$1)));
        }

        public static ao<a> a(bm $$0) {
            return an.D.a(new a(Optional.empty(), Optional.empty(), Optional.of($$0)));
        }

        public boolean a(aqu $$0, exc $$1, exc $$2) {
            if (this.c.isPresent() && !this.c.get().a($$0, $$1.c, $$1.d, $$1.e)) {
                return false;
            }
            return !this.d.isPresent() || this.d.get().a($$1.c, $$1.d, $$1.e, $$2.c, $$2.d, $$2.e);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "player;startPosition;distance", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "player;startPosition;distance", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "player;startPosition;distance", "b", "c", "d"}, this, $$0);
        }

        @Override
        public Optional<bg> a() {
            return this.b;
        }

        public Optional<df> b() {
            return this.c;
        }

        public Optional<bm> c() {
            return this.d;
        }
    }
}

