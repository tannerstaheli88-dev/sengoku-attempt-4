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

public class ea
extends dv<a> {
    @Override
    public Codec<a> a() {
        return a.a;
    }

    public void a(aqv $$02) {
        this.a($$02, (T $$0) -> true);
    }

    public static final class a
    extends Record
    implements dv.a {
        private final Optional<bg> b;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bv.b.optionalFieldOf("player").forGetter(a::a)).apply((Applicative)$$0, a::new));

        public a(Optional<bg> $$0) {
            this.b = $$0;
        }

        public static ao<a> a(bv.a $$0) {
            return an.U.a(new a(Optional.of(bv.a($$0))));
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "player", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "player", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "player", "b"}, this, $$0);
        }

        @Override
        public Optional<bg> a() {
            return this.b;
        }
    }
}

