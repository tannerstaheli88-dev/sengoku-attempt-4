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
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class de
extends dv<a> {
    @Override
    public Codec<a> a() {
        return a.a;
    }

    public void a(aqv $$0, btm $$12, List<bsr> $$22) {
        List $$3 = $$22.stream().map($$1 -> bv.b($$0, $$1)).collect(Collectors.toList());
        err $$4 = bv.b($$0, $$12);
        this.a($$0, (T $$2) -> $$2.a($$4, $$3));
    }

    public static final class a
    extends Record
    implements dv.a {
        private final Optional<bg> b;
        private final Optional<bg> c;
        private final Optional<bg> d;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bv.b.optionalFieldOf("player").forGetter(a::a), (App)bv.b.optionalFieldOf("lightning").forGetter(a::b), (App)bv.b.optionalFieldOf("bystander").forGetter(a::c)).apply((Applicative)$$0, a::new));

        public a(Optional<bg> $$0, Optional<bg> $$1, Optional<bg> $$2) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
        }

        public static ao<a> a(Optional<bv> $$0, Optional<bv> $$1) {
            return an.V.a(new a(Optional.empty(), bv.a($$0), bv.a($$1)));
        }

        public boolean a(err $$0, List<err> $$1) {
            if (this.c.isPresent() && !this.c.get().a($$0)) {
                return false;
            }
            if (this.d.isPresent()) {
                if ($$1.stream().noneMatch(this.d.get()::a)) {
                    return false;
                }
            }
            return true;
        }

        @Override
        public void a(bh $$0) {
            dv.a.super.a($$0);
            $$0.a(this.c, ".lightning");
            $$0.a(this.d, ".bystander");
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "player;lightning;bystander", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "player;lightning;bystander", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "player;lightning;bystander", "b", "c", "d"}, this, $$0);
        }

        @Override
        public Optional<bg> a() {
            return this.b;
        }

        public Optional<bg> b() {
            return this.c;
        }

        public Optional<bg> c() {
            return this.d;
        }
    }
}

