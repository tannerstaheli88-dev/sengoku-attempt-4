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
import java.util.Collection;
import java.util.Optional;

public class cc
extends dv<a> {
    @Override
    public Codec<a> a() {
        return a.a;
    }

    public void a(aqv $$0, cuq $$1, cnl $$2, Collection<cuq> $$32) {
        err $$4 = bv.b($$0, $$2.v() != null ? $$2.v() : $$2);
        this.a($$0, (T $$3) -> $$3.a($$1, $$4, $$32));
    }

    public static final class a
    extends Record
    implements dv.a {
        private final Optional<bg> b;
        private final Optional<cs> c;
        private final Optional<bg> d;
        private final Optional<cs> e;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bv.b.optionalFieldOf("player").forGetter(a::a), (App)cs.a.optionalFieldOf("rod").forGetter(a::b), (App)bv.b.optionalFieldOf("entity").forGetter(a::c), (App)cs.a.optionalFieldOf("item").forGetter(a::d)).apply((Applicative)$$0, a::new));

        public a(Optional<bg> $$0, Optional<cs> $$1, Optional<bg> $$2, Optional<cs> $$3) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
            this.e = $$3;
        }

        public static ao<a> a(Optional<cs> $$0, Optional<bv> $$1, Optional<cs> $$2) {
            return an.E.a(new a(Optional.empty(), $$0, bv.a($$1), $$2));
        }

        public boolean a(cuq $$0, err $$1, Collection<cuq> $$2) {
            if (this.c.isPresent() && !this.c.get().a($$0)) {
                return false;
            }
            if (this.d.isPresent() && !this.d.get().a($$1)) {
                return false;
            }
            if (this.e.isPresent()) {
                boolean $$3 = false;
                bsr $$4 = $$1.c(eun.a);
                if ($$4 instanceof cjh) {
                    cjh $$5 = (cjh)$$4;
                    if (this.e.get().a($$5.p())) {
                        $$3 = true;
                    }
                }
                for (cuq $$6 : $$2) {
                    if (!this.e.get().a($$6)) continue;
                    $$3 = true;
                    break;
                }
                if (!$$3) {
                    return false;
                }
            }
            return true;
        }

        @Override
        public void a(bh $$0) {
            dv.a.super.a($$0);
            $$0.a(this.d, ".entity");
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "player;rod;entity;item", "b", "c", "d", "e"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "player;rod;entity;item", "b", "c", "d", "e"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "player;rod;entity;item", "b", "c", "d", "e"}, this, $$0);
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

        public Optional<cs> d() {
            return this.e;
        }
    }
}

