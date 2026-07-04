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

public final class df
extends Record {
    private final Optional<b> b;
    private final Optional<jq<ddw>> c;
    private final Optional<jq<ejr>> d;
    private final Optional<akq<dcw>> e;
    private final Optional<Boolean> f;
    private final Optional<dc> g;
    private final Optional<aw> h;
    private final Optional<cd> i;
    private final Optional<Boolean> j;
    public static final Codec<df> a = RecordCodecBuilder.create($$0 -> $$0.group((App)df$b.a.optionalFieldOf("position").forGetter(df::a), (App)kb.a(lu.aF).optionalFieldOf("biomes").forGetter(df::b), (App)kb.a(lu.aR).optionalFieldOf("structures").forGetter(df::c), (App)akq.a(lu.ba).optionalFieldOf("dimension").forGetter(df::d), (App)Codec.BOOL.optionalFieldOf("smokey").forGetter(df::e), (App)dc.a.optionalFieldOf("light").forGetter(df::f), (App)aw.a.optionalFieldOf("block").forGetter(df::g), (App)cd.a.optionalFieldOf("fluid").forGetter(df::h), (App)Codec.BOOL.optionalFieldOf("can_see_sky").forGetter(df::i)).apply((Applicative)$$0, df::new));

    public df(Optional<b> $$0, Optional<jq<ddw>> $$1, Optional<jq<ejr>> $$2, Optional<akq<dcw>> $$3, Optional<Boolean> $$4, Optional<dc> $$5, Optional<aw> $$6, Optional<cd> $$7, Optional<Boolean> $$8) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
        this.f = $$4;
        this.g = $$5;
        this.h = $$6;
        this.i = $$7;
        this.j = $$8;
    }

    public boolean a(aqu $$0, double $$1, double $$2, double $$3) {
        if (this.b.isPresent() && !this.b.get().a($$1, $$2, $$3)) {
            return false;
        }
        if (this.e.isPresent() && this.e.get() != $$0.af()) {
            return false;
        }
        jd $$4 = jd.a($$1, $$2, $$3);
        boolean $$5 = $$0.p($$4);
        if (!(!this.c.isPresent() || $$5 && this.c.get().a($$0.t($$4)))) {
            return false;
        }
        if (!(!this.d.isPresent() || $$5 && $$0.a().a($$4, this.d.get()).b())) {
            return false;
        }
        if (this.f.isPresent() && (!$$5 || this.f.get() != dgm.a($$0, $$4))) {
            return false;
        }
        if (this.g.isPresent() && !this.g.get().a($$0, $$4)) {
            return false;
        }
        if (this.h.isPresent() && !this.h.get().a($$0, $$4)) {
            return false;
        }
        if (this.i.isPresent() && !this.i.get().a($$0, $$4)) {
            return false;
        }
        return !this.j.isPresent() || this.j.get().booleanValue() == $$0.h($$4);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{df.class, "position;biomes;structures;dimension;smokey;light;block;fluid;canSeeSky", "b", "c", "d", "e", "f", "g", "h", "i", "j"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{df.class, "position;biomes;structures;dimension;smokey;light;block;fluid;canSeeSky", "b", "c", "d", "e", "f", "g", "h", "i", "j"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{df.class, "position;biomes;structures;dimension;smokey;light;block;fluid;canSeeSky", "b", "c", "d", "e", "f", "g", "h", "i", "j"}, this, $$0);
    }

    public Optional<b> a() {
        return this.b;
    }

    public Optional<jq<ddw>> b() {
        return this.c;
    }

    public Optional<jq<ejr>> c() {
        return this.d;
    }

    public Optional<akq<dcw>> d() {
        return this.e;
    }

    public Optional<Boolean> e() {
        return this.f;
    }

    public Optional<dc> f() {
        return this.g;
    }

    public Optional<aw> g() {
        return this.h;
    }

    public Optional<cd> h() {
        return this.i;
    }

    public Optional<Boolean> i() {
        return this.j;
    }

    static final class b
    extends Record {
        private final dh.c b;
        private final dh.c c;
        private final dh.c d;
        public static final Codec<b> a = RecordCodecBuilder.create($$0 -> $$0.group((App)dh.c.d.optionalFieldOf("x", (Object)dh.c.c).forGetter(b::a), (App)dh.c.d.optionalFieldOf("y", (Object)dh.c.c).forGetter(b::b), (App)dh.c.d.optionalFieldOf("z", (Object)dh.c.c).forGetter(b::c)).apply((Applicative)$$0, b::new));

        private b(dh.c $$0, dh.c $$1, dh.c $$2) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
        }

        static Optional<b> a(dh.c $$0, dh.c $$1, dh.c $$2) {
            if ($$0.c() && $$1.c() && $$2.c()) {
                return Optional.empty();
            }
            return Optional.of(new b($$0, $$1, $$2));
        }

        public boolean a(double $$0, double $$1, double $$2) {
            return this.b.d($$0) && this.c.d($$1) && this.d.d($$2);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "x;y;z", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "x;y;z", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "x;y;z", "b", "c", "d"}, this, $$0);
        }

        public dh.c a() {
            return this.b;
        }

        public dh.c b() {
            return this.c;
        }

        public dh.c c() {
            return this.d;
        }
    }

    public static class a {
        private dh.c a = dh.c.c;
        private dh.c b = dh.c.c;
        private dh.c c = dh.c.c;
        private Optional<jq<ddw>> d = Optional.empty();
        private Optional<jq<ejr>> e = Optional.empty();
        private Optional<akq<dcw>> f = Optional.empty();
        private Optional<Boolean> g = Optional.empty();
        private Optional<dc> h = Optional.empty();
        private Optional<aw> i = Optional.empty();
        private Optional<cd> j = Optional.empty();
        private Optional<Boolean> k = Optional.empty();

        public static a a() {
            return new a();
        }

        public static a a(jm<ddw> $$0) {
            return df$a.a().a(jq.a($$0));
        }

        public static a a(akq<dcw> $$0) {
            return df$a.a().b($$0);
        }

        public static a b(jm<ejr> $$0) {
            return df$a.a().b(jq.a($$0));
        }

        public static a a(dh.c $$0) {
            return df$a.a().c($$0);
        }

        public a b(dh.c $$0) {
            this.a = $$0;
            return this;
        }

        public a c(dh.c $$0) {
            this.b = $$0;
            return this;
        }

        public a d(dh.c $$0) {
            this.c = $$0;
            return this;
        }

        public a a(jq<ddw> $$0) {
            this.d = Optional.of($$0);
            return this;
        }

        public a b(jq<ejr> $$0) {
            this.e = Optional.of($$0);
            return this;
        }

        public a b(akq<dcw> $$0) {
            this.f = Optional.of($$0);
            return this;
        }

        public a a(dc.a $$0) {
            this.h = Optional.of($$0.b());
            return this;
        }

        public a a(aw.a $$0) {
            this.i = Optional.of($$0.b());
            return this;
        }

        public a a(cd.a $$0) {
            this.j = Optional.of($$0.b());
            return this;
        }

        public a a(boolean $$0) {
            this.g = Optional.of($$0);
            return this;
        }

        public a b(boolean $$0) {
            this.k = Optional.of($$0);
            return this;
        }

        public df b() {
            Optional<b> $$0 = df$b.a(this.a, this.b, this.c);
            return new df($$0, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k);
        }
    }
}

