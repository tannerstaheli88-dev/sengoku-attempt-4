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

public class dn
extends dv<a> {
    @Override
    public Codec<a> a() {
        return a.a;
    }

    public void a(aqv $$0, cuq $$1, bsr $$22) {
        err $$3 = bv.b($$0, $$22);
        this.a($$0, (T $$2) -> $$2.a($$1, $$3));
    }

    public static final class a
    extends Record
    implements dv.a {
        private final Optional<bg> b;
        private final Optional<cs> c;
        private final Optional<bg> d;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bv.b.optionalFieldOf("player").forGetter(a::a), (App)cs.a.optionalFieldOf("item").forGetter(a::b), (App)bv.b.optionalFieldOf("entity").forGetter(a::c)).apply((Applicative)$$0, a::new));

        public a(Optional<bg> $$0, Optional<cs> $$1, Optional<bg> $$2) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
        }

        public static ao<a> a(Optional<bg> $$0, cs.a $$1, Optional<bg> $$2) {
            return an.T.a(new a($$0, Optional.of($$1.b()), $$2));
        }

        public static ao<a> a(cs.a $$0, Optional<bg> $$1) {
            return dn$a.a(Optional.empty(), $$0, $$1);
        }

        public boolean a(cuq $$0, err $$1) {
            if (this.c.isPresent() && !this.c.get().a($$0)) {
                return false;
            }
            return this.d.isEmpty() || this.d.get().a($$1);
        }

        @Override
        public void a(bh $$0) {
            dv.a.super.a($$0);
            $$0.a(this.d, ".entity");
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "player;item;entity", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "player;item;entity", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "player;item;entity", "b", "c", "d"}, this, $$0);
        }

        @Override
        public Optional<bg> a() {
            return this.b;
        }

        public Optional<cs> b() {
            return this.c;
        }

        public Optional<bg> c() {
            return this.d;
        }
    }
}

