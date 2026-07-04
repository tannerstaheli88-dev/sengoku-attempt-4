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

public class dt
extends dv<a> {
    @Override
    public Codec<a> a() {
        return a.a;
    }

    @Override
    public void a(aqv $$0, czb<?> $$12) {
        ((dv)this).a($$0, (T $$1) -> $$1.a($$12));
    }

    public static ao<a> a(akr $$0) {
        return an.g.a(new a(Optional.empty(), $$0));
    }

    public static final class a
    extends Record
    implements dv.a {
        private final Optional<bg> b;
        private final akr c;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bv.b.optionalFieldOf("player").forGetter(a::a), (App)akr.a.fieldOf("recipe").forGetter(a::b)).apply((Applicative)$$0, a::new));

        public a(Optional<bg> $$0, akr $$1) {
            this.b = $$0;
            this.c = $$1;
        }

        public boolean a(czb<?> $$0) {
            return this.c.equals($$0.a());
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "player;recipe", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "player;recipe", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "player;recipe", "b", "c"}, this, $$0);
        }

        @Override
        public Optional<bg> a() {
            return this.b;
        }

        public akr b() {
            return this.c;
        }
    }
}

