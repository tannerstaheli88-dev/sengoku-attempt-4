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

public class az
extends dv<a> {
    @Override
    public Codec<a> a() {
        return a.a;
    }

    public void a(aqv $$0, akq<dcw> $$1, akq<dcw> $$22) {
        this.a($$0, (T $$2) -> $$2.b($$1, $$22));
    }

    public static final class a
    extends Record
    implements dv.a {
        private final Optional<bg> b;
        private final Optional<akq<dcw>> c;
        private final Optional<akq<dcw>> d;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bv.b.optionalFieldOf("player").forGetter(a::a), (App)akq.a(lu.ba).optionalFieldOf("from").forGetter(a::c), (App)akq.a(lu.ba).optionalFieldOf("to").forGetter(a::d)).apply((Applicative)$$0, a::new));

        public a(Optional<bg> $$0, Optional<akq<dcw>> $$1, Optional<akq<dcw>> $$2) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
        }

        public static ao<a> b() {
            return an.w.a(new a(Optional.empty(), Optional.empty(), Optional.empty()));
        }

        public static ao<a> a(akq<dcw> $$0, akq<dcw> $$1) {
            return an.w.a(new a(Optional.empty(), Optional.of($$0), Optional.of($$1)));
        }

        public static ao<a> a(akq<dcw> $$0) {
            return an.w.a(new a(Optional.empty(), Optional.empty(), Optional.of($$0)));
        }

        public static ao<a> b(akq<dcw> $$0) {
            return an.w.a(new a(Optional.empty(), Optional.of($$0), Optional.empty()));
        }

        public boolean b(akq<dcw> $$0, akq<dcw> $$1) {
            if (this.c.isPresent() && this.c.get() != $$0) {
                return false;
            }
            return !this.d.isPresent() || this.d.get() == $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "player;from;to", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "player;from;to", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "player;from;to", "b", "c", "d"}, this, $$0);
        }

        @Override
        public Optional<bg> a() {
            return this.b;
        }

        public Optional<akq<dcw>> c() {
            return this.c;
        }

        public Optional<akq<dcw>> d() {
            return this.d;
        }
    }
}

