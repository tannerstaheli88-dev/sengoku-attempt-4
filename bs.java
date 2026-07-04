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

public final class bs
extends Record {
    private final Optional<cs> b;
    private final Optional<cs> c;
    private final Optional<cs> d;
    private final Optional<cs> e;
    private final Optional<cs> f;
    private final Optional<cs> g;
    private final Optional<cs> h;
    public static final Codec<bs> a = RecordCodecBuilder.create($$0 -> $$0.group((App)cs.a.optionalFieldOf("head").forGetter(bs::a), (App)cs.a.optionalFieldOf("chest").forGetter(bs::b), (App)cs.a.optionalFieldOf("legs").forGetter(bs::c), (App)cs.a.optionalFieldOf("feet").forGetter(bs::d), (App)cs.a.optionalFieldOf("body").forGetter(bs::e), (App)cs.a.optionalFieldOf("mainhand").forGetter(bs::f), (App)cs.a.optionalFieldOf("offhand").forGetter(bs::g)).apply((Applicative)$$0, bs::new));

    public bs(Optional<cs> $$0, Optional<cs> $$1, Optional<cs> $$2, Optional<cs> $$3, Optional<cs> $$4, Optional<cs> $$5, Optional<cs> $$6) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
        this.f = $$4;
        this.g = $$5;
        this.h = $$6;
    }

    public static bs a(jn<dpx> $$0) {
        return bs$a.a().a(cs.a.a().a(cut.uP).a(ko.a(coi.a($$0).a()))).b();
    }

    /*
     * WARNING - void declaration
     */
    public boolean a(@Nullable bsr $$0) {
        void $$2;
        if (!($$0 instanceof btn)) {
            return false;
        }
        btn $$1 = (btn)$$0;
        if (this.b.isPresent() && !this.b.get().a($$2.a(bsy.f))) {
            return false;
        }
        if (this.c.isPresent() && !this.c.get().a($$2.a(bsy.e))) {
            return false;
        }
        if (this.d.isPresent() && !this.d.get().a($$2.a(bsy.d))) {
            return false;
        }
        if (this.e.isPresent() && !this.e.get().a($$2.a(bsy.c))) {
            return false;
        }
        if (this.f.isPresent() && !this.f.get().a($$2.a(bsy.g))) {
            return false;
        }
        if (this.g.isPresent() && !this.g.get().a($$2.a(bsy.a))) {
            return false;
        }
        return !this.h.isPresent() || this.h.get().a($$2.a(bsy.b));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{bs.class, "head;chest;legs;feet;body;mainhand;offhand", "b", "c", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{bs.class, "head;chest;legs;feet;body;mainhand;offhand", "b", "c", "d", "e", "f", "g", "h"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{bs.class, "head;chest;legs;feet;body;mainhand;offhand", "b", "c", "d", "e", "f", "g", "h"}, this, $$0);
    }

    public Optional<cs> a() {
        return this.b;
    }

    public Optional<cs> b() {
        return this.c;
    }

    public Optional<cs> c() {
        return this.d;
    }

    public Optional<cs> d() {
        return this.e;
    }

    public Optional<cs> e() {
        return this.f;
    }

    public Optional<cs> f() {
        return this.g;
    }

    public Optional<cs> g() {
        return this.h;
    }

    public static class a {
        private Optional<cs> a = Optional.empty();
        private Optional<cs> b = Optional.empty();
        private Optional<cs> c = Optional.empty();
        private Optional<cs> d = Optional.empty();
        private Optional<cs> e = Optional.empty();
        private Optional<cs> f = Optional.empty();
        private Optional<cs> g = Optional.empty();

        public static a a() {
            return new a();
        }

        public a a(cs.a $$0) {
            this.a = Optional.of($$0.b());
            return this;
        }

        public a b(cs.a $$0) {
            this.b = Optional.of($$0.b());
            return this;
        }

        public a c(cs.a $$0) {
            this.c = Optional.of($$0.b());
            return this;
        }

        public a d(cs.a $$0) {
            this.d = Optional.of($$0.b());
            return this;
        }

        public a e(cs.a $$0) {
            this.e = Optional.of($$0.b());
            return this;
        }

        public a f(cs.a $$0) {
            this.f = Optional.of($$0.b());
            return this;
        }

        public a g(cs.a $$0) {
            this.g = Optional.of($$0.b());
            return this;
        }

        public bs b() {
            return new bs(this.a, this.b, this.c, this.d, this.e, this.f, this.g);
        }
    }
}

