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

public class cm
extends dv<a> {
    @Override
    public Codec<a> a() {
        return a.a;
    }

    public void a(aqv $$0, cuq $$1, int $$22) {
        this.a($$0, (T $$2) -> $$2.a($$1, $$22));
    }

    public static final class a
    extends Record
    implements dv.a {
        private final Optional<bg> b;
        private final Optional<cs> c;
        private final dh.d d;
        private final dh.d e;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bv.b.optionalFieldOf("player").forGetter(a::a), (App)cs.a.optionalFieldOf("item").forGetter(a::b), (App)dh.d.d.optionalFieldOf("durability", (Object)dh.d.c).forGetter(a::c), (App)dh.d.d.optionalFieldOf("delta", (Object)dh.d.c).forGetter(a::d)).apply((Applicative)$$0, a::new));

        public a(Optional<bg> $$0, Optional<cs> $$1, dh.d $$2, dh.d $$3) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
            this.e = $$3;
        }

        public static ao<a> a(Optional<cs> $$0, dh.d $$1) {
            return cm$a.a(Optional.empty(), $$0, $$1);
        }

        public static ao<a> a(Optional<bg> $$0, Optional<cs> $$1, dh.d $$2) {
            return an.u.a(new a($$0, $$1, $$2, dh.d.c));
        }

        public boolean a(cuq $$0, int $$1) {
            if (this.c.isPresent() && !this.c.get().a($$0)) {
                return false;
            }
            if (!this.d.d($$0.o() - $$1)) {
                return false;
            }
            return this.e.d($$0.n() - $$1);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "player;item;durability;delta", "b", "c", "d", "e"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "player;item;durability;delta", "b", "c", "d", "e"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "player;item;durability;delta", "b", "c", "d", "e"}, this, $$0);
        }

        @Override
        public Optional<bg> a() {
            return this.b;
        }

        public Optional<cs> b() {
            return this.c;
        }

        public dh.d c() {
            return this.d;
        }

        public dh.d d() {
            return this.e;
        }
    }
}

