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

public class av
extends dv<a> {
    @Override
    public Codec<a> a() {
        return a.a;
    }

    public void a(aqv $$0, dtc $$1, cuq $$2, int $$32) {
        this.a($$0, (T $$3) -> $$3.a($$1, $$2, $$32));
    }

    public static final class a
    extends Record
    implements dv.a {
        private final Optional<bg> b;
        private final Optional<jm<dfy>> c;
        private final Optional<cs> d;
        private final dh.d e;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bv.b.optionalFieldOf("player").forGetter(a::a), (App)lt.e.s().optionalFieldOf("block").forGetter(a::b), (App)cs.a.optionalFieldOf("item").forGetter(a::c), (App)dh.d.d.optionalFieldOf("num_bees_inside", (Object)dh.d.c).forGetter(a::d)).apply((Applicative)$$0, a::new));

        public a(Optional<bg> $$0, Optional<jm<dfy>> $$1, Optional<cs> $$2, dh.d $$3) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
            this.e = $$3;
        }

        public static ao<a> a(dfy $$0, cs.a $$1, dh.d $$2) {
            return an.L.a(new a(Optional.empty(), Optional.of($$0.s()), Optional.of($$1.b()), $$2));
        }

        public boolean a(dtc $$0, cuq $$1, int $$2) {
            if (this.c.isPresent() && !$$0.a(this.c.get())) {
                return false;
            }
            if (this.d.isPresent() && !this.d.get().a($$1)) {
                return false;
            }
            return this.e.d($$2);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "player;block;item;beesInside", "b", "c", "d", "e"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "player;block;item;beesInside", "b", "c", "d", "e"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "player;block;item;beesInside", "b", "c", "d", "e"}, this, $$0);
        }

        @Override
        public Optional<bg> a() {
            return this.b;
        }

        public Optional<jm<dfy>> b() {
            return this.c;
        }

        public Optional<cs> c() {
            return this.d;
        }

        public dh.d d() {
            return this.e;
        }
    }
}

