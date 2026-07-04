/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Optional;

public final class bk
extends Record {
    private final List<ed<brm>> b;
    private final Optional<bv> c;
    private final Optional<bv> d;
    private final Optional<Boolean> e;
    public static final Codec<bk> a = RecordCodecBuilder.create($$0 -> $$0.group((App)ed.a(lu.s).listOf().optionalFieldOf("tags", List.of()).forGetter(bk::a), (App)bv.a.optionalFieldOf("direct_entity").forGetter(bk::b), (App)bv.a.optionalFieldOf("source_entity").forGetter(bk::c), (App)Codec.BOOL.optionalFieldOf("is_direct").forGetter(bk::d)).apply((Applicative)$$0, bk::new));

    public bk(List<ed<brm>> $$0, Optional<bv> $$1, Optional<bv> $$2, Optional<Boolean> $$3) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
    }

    public boolean a(aqv $$0, brk $$1) {
        return this.a($$0.A(), $$0.dm(), $$1);
    }

    public boolean a(aqu $$0, exc $$1, brk $$2) {
        for (ed<brm> $$3 : this.b) {
            if ($$3.a($$2.l())) continue;
            return false;
        }
        if (this.c.isPresent() && !this.c.get().a($$0, $$1, $$2.c())) {
            return false;
        }
        if (this.d.isPresent() && !this.d.get().a($$0, $$1, $$2.d())) {
            return false;
        }
        return !this.e.isPresent() || this.e.get().booleanValue() == $$2.b();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{bk.class, "tags;directEntity;sourceEntity;isDirect", "b", "c", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{bk.class, "tags;directEntity;sourceEntity;isDirect", "b", "c", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{bk.class, "tags;directEntity;sourceEntity;isDirect", "b", "c", "d", "e"}, this, $$0);
    }

    public List<ed<brm>> a() {
        return this.b;
    }

    public Optional<bv> b() {
        return this.c;
    }

    public Optional<bv> c() {
        return this.d;
    }

    public Optional<Boolean> d() {
        return this.e;
    }

    public static class a {
        private final ImmutableList.Builder<ed<brm>> a = ImmutableList.builder();
        private Optional<bv> b = Optional.empty();
        private Optional<bv> c = Optional.empty();
        private Optional<Boolean> d = Optional.empty();

        public static a a() {
            return new a();
        }

        public a a(ed<brm> $$0) {
            this.a.add($$0);
            return this;
        }

        public a a(bv.a $$0) {
            this.b = Optional.of($$0.b());
            return this;
        }

        public a b(bv.a $$0) {
            this.c = Optional.of($$0.b());
            return this;
        }

        public a a(boolean $$0) {
            this.d = Optional.of($$0);
            return this;
        }

        public bk b() {
            return new bk((List<ed<brm>>)this.a.build(), this.b, this.c, this.d);
        }
    }
}

