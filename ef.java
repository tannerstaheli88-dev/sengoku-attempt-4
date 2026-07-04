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

public class ef
extends dv<a> {
    @Override
    public Codec<a> a() {
        return a.a;
    }

    public void a(aqv $$0, bsr $$1, exc $$2, int $$32) {
        err $$4 = bv.b($$0, $$1);
        this.a($$0, (T $$3) -> $$3.a($$4, $$2, $$32));
    }

    public static final class a
    extends Record
    implements dv.a {
        private final Optional<bg> b;
        private final dh.d c;
        private final Optional<bg> d;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bv.b.optionalFieldOf("player").forGetter(a::a), (App)dh.d.d.optionalFieldOf("signal_strength", (Object)dh.d.c).forGetter(a::b), (App)bv.b.optionalFieldOf("projectile").forGetter(a::c)).apply((Applicative)$$0, a::new));

        public a(Optional<bg> $$0, dh.d $$1, Optional<bg> $$2) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
        }

        public static ao<a> a(dh.d $$0, Optional<bg> $$1) {
            return an.M.a(new a(Optional.empty(), $$0, $$1));
        }

        public boolean a(err $$0, exc $$1, int $$2) {
            if (!this.c.d($$2)) {
                return false;
            }
            return !this.d.isPresent() || this.d.get().a($$0);
        }

        @Override
        public void a(bh $$0) {
            dv.a.super.a($$0);
            $$0.a(this.d, ".projectile");
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "player;signalStrength;projectile", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "player;signalStrength;projectile", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "player;signalStrength;projectile", "b", "c", "d"}, this, $$0);
        }

        @Override
        public Optional<bg> a() {
            return this.b;
        }

        public dh.d b() {
            return this.c;
        }

        public Optional<bg> c() {
            return this.d;
        }
    }
}

