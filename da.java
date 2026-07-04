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

public class da
extends dv<a> {
    @Override
    public Codec<a> a() {
        return a.a;
    }

    public void a(aqv $$0, bsr $$1, brk $$2) {
        err $$32 = bv.b($$0, $$1);
        this.a($$0, (T $$3) -> $$3.a($$0, $$32, $$2));
    }

    public static final class a
    extends Record
    implements dv.a {
        private final Optional<bg> b;
        private final Optional<bg> c;
        private final Optional<bk> d;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bv.b.optionalFieldOf("player").forGetter(a::a), (App)bv.b.optionalFieldOf("entity").forGetter(a::e), (App)bk.a.optionalFieldOf("killing_blow").forGetter(a::f)).apply((Applicative)$$0, a::new));

        public a(Optional<bg> $$0, Optional<bg> $$1, Optional<bk> $$2) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
        }

        public static ao<a> a(Optional<bv> $$0) {
            return an.c.a(new a(Optional.empty(), bv.a($$0), Optional.empty()));
        }

        public static ao<a> a(bv.a $$0) {
            return an.c.a(new a(Optional.empty(), Optional.of(bv.a($$0)), Optional.empty()));
        }

        public static ao<a> b() {
            return an.c.a(new a(Optional.empty(), Optional.empty(), Optional.empty()));
        }

        public static ao<a> a(Optional<bv> $$0, Optional<bk> $$1) {
            return an.c.a(new a(Optional.empty(), bv.a($$0), $$1));
        }

        public static ao<a> a(bv.a $$0, Optional<bk> $$1) {
            return an.c.a(new a(Optional.empty(), Optional.of(bv.a($$0)), $$1));
        }

        public static ao<a> a(Optional<bv> $$0, bk.a $$1) {
            return an.c.a(new a(Optional.empty(), bv.a($$0), Optional.of($$1.b())));
        }

        public static ao<a> a(bv.a $$0, bk.a $$1) {
            return an.c.a(new a(Optional.empty(), Optional.of(bv.a($$0)), Optional.of($$1.b())));
        }

        public static ao<a> c() {
            return an.Z.a(new a(Optional.empty(), Optional.empty(), Optional.empty()));
        }

        public static ao<a> b(Optional<bv> $$0) {
            return an.d.a(new a(Optional.empty(), bv.a($$0), Optional.empty()));
        }

        public static ao<a> b(bv.a $$0) {
            return an.d.a(new a(Optional.empty(), Optional.of(bv.a($$0)), Optional.empty()));
        }

        public static ao<a> d() {
            return an.d.a(new a(Optional.empty(), Optional.empty(), Optional.empty()));
        }

        public static ao<a> b(Optional<bv> $$0, Optional<bk> $$1) {
            return an.d.a(new a(Optional.empty(), bv.a($$0), $$1));
        }

        public static ao<a> b(bv.a $$0, Optional<bk> $$1) {
            return an.d.a(new a(Optional.empty(), Optional.of(bv.a($$0)), $$1));
        }

        public static ao<a> b(Optional<bv> $$0, bk.a $$1) {
            return an.d.a(new a(Optional.empty(), bv.a($$0), Optional.of($$1.b())));
        }

        public static ao<a> b(bv.a $$0, bk.a $$1) {
            return an.d.a(new a(Optional.empty(), Optional.of(bv.a($$0)), Optional.of($$1.b())));
        }

        public boolean a(aqv $$0, err $$1, brk $$2) {
            if (this.d.isPresent() && !this.d.get().a($$0, $$2)) {
                return false;
            }
            return this.c.isEmpty() || this.c.get().a($$1);
        }

        @Override
        public void a(bh $$0) {
            dv.a.super.a($$0);
            $$0.a(this.c, ".entity");
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "player;entityPredicate;killingBlow", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "player;entityPredicate;killingBlow", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "player;entityPredicate;killingBlow", "b", "c", "d"}, this, $$0);
        }

        @Override
        public Optional<bg> a() {
            return this.b;
        }

        public Optional<bg> e() {
            return this.c;
        }

        public Optional<bk> f() {
            return this.d;
        }
    }
}

