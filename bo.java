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

public class bo
extends dv<a> {
    @Override
    public Codec<a> a() {
        return a.a;
    }

    public void a(aqv $$0, @Nullable bsr $$1) {
        err $$22 = $$1 != null ? bv.b($$0, $$1) : null;
        this.a($$0, (T $$2) -> $$2.a($$0, $$22));
    }

    public static final class a
    extends Record
    implements dv.a {
        private final Optional<bg> b;
        private final Optional<di> c;
        private final Optional<bg> d;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bv.b.optionalFieldOf("player").forGetter(a::a), (App)di.a.optionalFieldOf("effects").forGetter(a::b), (App)bv.b.optionalFieldOf("source").forGetter(a::c)).apply((Applicative)$$0, a::new));

        public a(Optional<bg> $$0, Optional<di> $$1, Optional<bg> $$2) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
        }

        public static ao<a> a(di.a $$0) {
            return an.B.a(new a(Optional.empty(), $$0.b(), Optional.empty()));
        }

        public static ao<a> a(bv.a $$0) {
            return an.B.a(new a(Optional.empty(), Optional.empty(), Optional.of(bv.a($$0.b()))));
        }

        public boolean a(aqv $$0, @Nullable err $$1) {
            if (this.c.isPresent() && !this.c.get().a($$0)) {
                return false;
            }
            return !this.d.isPresent() || $$1 != null && this.d.get().a($$1);
        }

        @Override
        public void a(bh $$0) {
            dv.a.super.a($$0);
            $$0.a(this.d, ".source");
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "player;effects;source", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "player;effects;source", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "player;effects;source", "b", "c", "d"}, this, $$0);
        }

        @Override
        public Optional<bg> a() {
            return this.b;
        }

        public Optional<di> b() {
            return this.c;
        }

        public Optional<bg> c() {
            return this.d;
        }
    }
}

