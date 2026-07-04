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

public class dm
extends dv<a> {
    @Override
    public Codec<a> a() {
        return a.a;
    }

    public void a(aqv $$0, bsr $$1, brk $$2, float $$3, float $$4, boolean $$5) {
        err $$62 = bv.b($$0, $$1);
        this.a($$0, (T $$6) -> $$6.a($$0, $$62, $$2, $$3, $$4, $$5));
    }

    public static final class a
    extends Record
    implements dv.a {
        private final Optional<bg> b;
        private final Optional<bj> c;
        private final Optional<bg> d;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bv.b.optionalFieldOf("player").forGetter(a::a), (App)bj.a.optionalFieldOf("damage").forGetter(a::c), (App)bv.b.optionalFieldOf("entity").forGetter(a::d)).apply((Applicative)$$0, a::new));

        public a(Optional<bg> $$0, Optional<bj> $$1, Optional<bg> $$2) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
        }

        public static ao<a> b() {
            return an.h.a(new a(Optional.empty(), Optional.empty(), Optional.empty()));
        }

        public static ao<a> a(Optional<bj> $$0) {
            return an.h.a(new a(Optional.empty(), $$0, Optional.empty()));
        }

        public static ao<a> a(bj.a $$0) {
            return an.h.a(new a(Optional.empty(), Optional.of($$0.b()), Optional.empty()));
        }

        public static ao<a> b(Optional<bv> $$0) {
            return an.h.a(new a(Optional.empty(), Optional.empty(), bv.a($$0)));
        }

        public static ao<a> a(Optional<bj> $$0, Optional<bv> $$1) {
            return an.h.a(new a(Optional.empty(), $$0, bv.a($$1)));
        }

        public static ao<a> a(bj.a $$0, Optional<bv> $$1) {
            return an.h.a(new a(Optional.empty(), Optional.of($$0.b()), bv.a($$1)));
        }

        public boolean a(aqv $$0, err $$1, brk $$2, float $$3, float $$4, boolean $$5) {
            if (this.c.isPresent() && !this.c.get().a($$0, $$2, $$3, $$4, $$5)) {
                return false;
            }
            return !this.d.isPresent() || this.d.get().a($$1);
        }

        @Override
        public void a(bh $$0) {
            dv.a.super.a($$0);
            $$0.a(this.d, ".entity");
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "player;damage;entity", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "player;damage;entity", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "player;damage;entity", "b", "c", "d"}, this, $$0);
        }

        @Override
        public Optional<bg> a() {
            return this.b;
        }

        public Optional<bj> c() {
            return this.c;
        }

        public Optional<bg> d() {
            return this.d;
        }
    }
}

