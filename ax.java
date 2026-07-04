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

public class ax
extends dv<a> {
    @Override
    public Codec<a> a() {
        return a.a;
    }

    public void a(aqv $$0, cfe $$1, cfe $$2, @Nullable bsl $$32) {
        err $$4 = bv.b($$0, $$1);
        err $$5 = bv.b($$0, $$2);
        err $$6 = $$32 != null ? bv.b($$0, $$32) : null;
        this.a($$0, (T $$3) -> $$3.a($$4, $$5, $$6));
    }

    public static final class a
    extends Record
    implements dv.a {
        private final Optional<bg> b;
        private final Optional<bg> c;
        private final Optional<bg> d;
        private final Optional<bg> e;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bv.b.optionalFieldOf("player").forGetter(a::a), (App)bv.b.optionalFieldOf("parent").forGetter(a::c), (App)bv.b.optionalFieldOf("partner").forGetter(a::d), (App)bv.b.optionalFieldOf("child").forGetter(a::e)).apply((Applicative)$$0, a::new));

        public a(Optional<bg> $$0, Optional<bg> $$1, Optional<bg> $$2, Optional<bg> $$3) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
            this.e = $$3;
        }

        public static ao<a> b() {
            return an.p.a(new a(Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty()));
        }

        public static ao<a> a(bv.a $$0) {
            return an.p.a(new a(Optional.empty(), Optional.empty(), Optional.empty(), Optional.of(bv.a($$0))));
        }

        public static ao<a> a(Optional<bv> $$0, Optional<bv> $$1, Optional<bv> $$2) {
            return an.p.a(new a(Optional.empty(), bv.a($$0), bv.a($$1), bv.a($$2)));
        }

        public boolean a(err $$0, err $$1, @Nullable err $$2) {
            if (this.e.isPresent() && ($$2 == null || !this.e.get().a($$2))) {
                return false;
            }
            return ax$a.a(this.c, $$0) && ax$a.a(this.d, $$1) || ax$a.a(this.c, $$1) && ax$a.a(this.d, $$0);
        }

        private static boolean a(Optional<bg> $$0, err $$1) {
            return $$0.isEmpty() || $$0.get().a($$1);
        }

        @Override
        public void a(bh $$0) {
            dv.a.super.a($$0);
            $$0.a(this.c, ".parent");
            $$0.a(this.d, ".partner");
            $$0.a(this.e, ".child");
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "player;parent;partner;child", "b", "c", "d", "e"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "player;parent;partner;child", "b", "c", "d", "e"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "player;parent;partner;child", "b", "c", "d", "e"}, this, $$0);
        }

        @Override
        public Optional<bg> a() {
            return this.b;
        }

        public Optional<bg> c() {
            return this.c;
        }

        public Optional<bg> d() {
            return this.d;
        }

        public Optional<bg> e() {
            return this.e;
        }
    }
}

