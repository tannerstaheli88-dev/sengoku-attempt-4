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

public class bf
extends dv<a> {
    @Override
    public Codec<a> a() {
        return a.a;
    }

    public void a(aqv $$0, cuq $$12) {
        this.a($$0, (T $$1) -> $$1.a($$12));
    }

    public static final class a
    extends Record
    implements dv.a {
        private final Optional<bg> b;
        private final Optional<cs> c;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bv.b.optionalFieldOf("player").forGetter(a::a), (App)cs.a.optionalFieldOf("item").forGetter(a::c)).apply((Applicative)$$0, a::new));

        public a(Optional<bg> $$0, Optional<cs> $$1) {
            this.b = $$0;
            this.c = $$1;
        }

        public static ao<a> b() {
            return an.A.a(new a(Optional.empty(), Optional.empty()));
        }

        public static ao<a> a(dcv $$0) {
            return bf$a.a(cs.a.a().a($$0.r()));
        }

        public static ao<a> a(cs.a $$0) {
            return an.A.a(new a(Optional.empty(), Optional.of($$0.b())));
        }

        public boolean a(cuq $$0) {
            return this.c.isEmpty() || this.c.get().a($$0);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "player;item", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "player;item", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "player;item", "b", "c"}, this, $$0);
        }

        @Override
        public Optional<bg> a() {
            return this.b;
        }

        public Optional<cs> c() {
            return this.c;
        }
    }
}

