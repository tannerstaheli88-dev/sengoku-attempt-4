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

public class eg
extends dv<a> {
    @Override
    public Codec<a> a() {
        return a.a;
    }

    public void a(aqv $$0, cmf $$1, cuq $$22) {
        err $$3 = bv.b($$0, $$1);
        this.a($$0, (T $$2) -> $$2.a($$3, $$22));
    }

    public static final class a
    extends Record
    implements dv.a {
        private final Optional<bg> b;
        private final Optional<bg> c;
        private final Optional<cs> d;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bv.b.optionalFieldOf("player").forGetter(a::a), (App)bv.b.optionalFieldOf("villager").forGetter(a::c), (App)cs.a.optionalFieldOf("item").forGetter(a::d)).apply((Applicative)$$0, a::new));

        public a(Optional<bg> $$0, Optional<bg> $$1, Optional<cs> $$2) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
        }

        public static ao<a> b() {
            return an.t.a(new a(Optional.empty(), Optional.empty(), Optional.empty()));
        }

        public static ao<a> a(bv.a $$0) {
            return an.t.a(new a(Optional.of(bv.a($$0)), Optional.empty(), Optional.empty()));
        }

        public boolean a(err $$0, cuq $$1) {
            if (this.c.isPresent() && !this.c.get().a($$0)) {
                return false;
            }
            return !this.d.isPresent() || this.d.get().a($$1);
        }

        @Override
        public void a(bh $$0) {
            dv.a.super.a($$0);
            $$0.a(this.c, ".villager");
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "player;villager;item", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "player;villager;item", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "player;villager;item", "b", "c", "d"}, this, $$0);
        }

        @Override
        public Optional<bg> a() {
            return this.b;
        }

        public Optional<bg> c() {
            return this.c;
        }

        public Optional<cs> d() {
            return this.d;
        }
    }
}

