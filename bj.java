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

public final class bj
extends Record {
    private final dh.c b;
    private final dh.c c;
    private final Optional<bv> d;
    private final Optional<Boolean> e;
    private final Optional<bk> f;
    public static final Codec<bj> a = RecordCodecBuilder.create($$0 -> $$0.group((App)dh.c.d.optionalFieldOf("dealt", (Object)dh.c.c).forGetter(bj::a), (App)dh.c.d.optionalFieldOf("taken", (Object)dh.c.c).forGetter(bj::b), (App)bv.a.optionalFieldOf("source_entity").forGetter(bj::c), (App)Codec.BOOL.optionalFieldOf("blocked").forGetter(bj::d), (App)bk.a.optionalFieldOf("type").forGetter(bj::e)).apply((Applicative)$$0, bj::new));

    public bj(dh.c $$0, dh.c $$1, Optional<bv> $$2, Optional<Boolean> $$3, Optional<bk> $$4) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
        this.f = $$4;
    }

    public boolean a(aqv $$0, brk $$1, float $$2, float $$3, boolean $$4) {
        if (!this.b.d($$2)) {
            return false;
        }
        if (!this.c.d($$3)) {
            return false;
        }
        if (this.d.isPresent() && !this.d.get().a($$0, $$1.d())) {
            return false;
        }
        if (this.e.isPresent() && this.e.get() != $$4) {
            return false;
        }
        return !this.f.isPresent() || this.f.get().a($$0, $$1);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{bj.class, "dealtDamage;takenDamage;sourceEntity;blocked;type", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{bj.class, "dealtDamage;takenDamage;sourceEntity;blocked;type", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{bj.class, "dealtDamage;takenDamage;sourceEntity;blocked;type", "b", "c", "d", "e", "f"}, this, $$0);
    }

    public dh.c a() {
        return this.b;
    }

    public dh.c b() {
        return this.c;
    }

    public Optional<bv> c() {
        return this.d;
    }

    public Optional<Boolean> d() {
        return this.e;
    }

    public Optional<bk> e() {
        return this.f;
    }

    public static class a {
        private dh.c a = dh.c.c;
        private dh.c b = dh.c.c;
        private Optional<bv> c = Optional.empty();
        private Optional<Boolean> d = Optional.empty();
        private Optional<bk> e = Optional.empty();

        public static a a() {
            return new a();
        }

        public a a(dh.c $$0) {
            this.a = $$0;
            return this;
        }

        public a b(dh.c $$0) {
            this.b = $$0;
            return this;
        }

        public a a(bv $$0) {
            this.c = Optional.of($$0);
            return this;
        }

        public a a(Boolean $$0) {
            this.d = Optional.of($$0);
            return this;
        }

        public a a(bk $$0) {
            this.e = Optional.of($$0);
            return this;
        }

        public a a(bk.a $$0) {
            this.e = Optional.of($$0.b());
            return this;
        }

        public bj b() {
            return new bj(this.a, this.b, this.c, this.d, this.e);
        }
    }
}

