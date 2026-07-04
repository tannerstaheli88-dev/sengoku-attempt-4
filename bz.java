/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;
import javax.annotation.Nullable;

public class bz
extends dv<a> {
    @Override
    public Codec<a> a() {
        return a.a;
    }

    public void a(aqv $$0, exc $$1, @Nullable bsr $$2) {
        exc $$3 = $$0.dm();
        err $$42 = $$2 != null ? bv.b($$0, $$2) : null;
        this.a($$0, (T $$4) -> $$4.a($$0.A(), $$1, $$3, $$42));
    }

    public static final class a
    extends Record
    implements dv.a {
        private final Optional<bg> b;
        private final Optional<df> c;
        private final Optional<bm> d;
        private final Optional<bg> e;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bv.b.optionalFieldOf("player").forGetter(a::a), (App)df.a.optionalFieldOf("start_position").forGetter(a::b), (App)bm.a.optionalFieldOf("distance").forGetter(a::c), (App)bv.b.optionalFieldOf("cause").forGetter(a::d)).apply((Applicative)$$0, a::new));

        public a(Optional<bg> $$0, Optional<df> $$1, Optional<bm> $$2, Optional<bg> $$3) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
            this.e = $$3;
        }

        public static ao<a> a(bm $$0, bv.a $$1) {
            return an.ae.a(new a(Optional.empty(), Optional.empty(), Optional.of($$0), Optional.of(bv.a($$1))));
        }

        @Override
        public void a(bh $$0) {
            dv.a.super.a($$0);
            $$0.a(this.d(), ".cause");
        }

        public boolean a(aqu $$0, exc $$1, exc $$2, @Nullable err $$3) {
            if (this.c.isPresent() && !this.c.get().a($$0, $$1.c, $$1.d, $$1.e)) {
                return false;
            }
            if (this.d.isPresent() && !this.d.get().a($$1.c, $$1.d, $$1.e, $$2.c, $$2.d, $$2.e)) {
                return false;
            }
            return !this.e.isPresent() || $$3 != null && this.e.get().a($$3);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "player;startPosition;distance;cause", "b", "c", "d", "e"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "player;startPosition;distance;cause", "b", "c", "d", "e"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "player;startPosition;distance;cause", "b", "c", "d", "e"}, this, $$0);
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

        public Optional<bg> d() {
            return this.e;
        }
    }
}

