/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import javax.annotation.Nullable;

public final class bv
extends Record {
    private final Optional<by> c;
    private final Optional<bm> d;
    private final Optional<dj> e;
    private final b f;
    private final Optional<di> g;
    private final Optional<dk> h;
    private final Optional<bt> i;
    private final Optional<bs> j;
    private final Optional<bw> k;
    private final Optional<Integer> l;
    private final Optional<bv> m;
    private final Optional<bv> n;
    private final Optional<bv> o;
    private final Optional<String> p;
    private final Optional<dz> q;
    public static final Codec<bv> a = Codec.recursive((String)"EntityPredicate", $$0 -> RecordCodecBuilder.create($$1 -> $$1.group((App)by.a.optionalFieldOf("type").forGetter(bv::a), (App)bm.a.optionalFieldOf("distance").forGetter(bv::b), (App)dj.a.optionalFieldOf("movement").forGetter(bv::c), (App)bv$b.a.forGetter(bv::d), (App)di.a.optionalFieldOf("effects").forGetter(bv::e), (App)dk.a.optionalFieldOf("nbt").forGetter(bv::f), (App)bt.a.optionalFieldOf("flags").forGetter(bv::g), (App)bs.a.optionalFieldOf("equipment").forGetter(bv::h), (App)bw.a.optionalFieldOf("type_specific").forGetter(bv::i), (App)axw.l.optionalFieldOf("periodic_tick").forGetter(bv::j), (App)$$0.optionalFieldOf("vehicle").forGetter(bv::k), (App)$$0.optionalFieldOf("passenger").forGetter(bv::l), (App)$$0.optionalFieldOf("targeted_entity").forGetter(bv::m), (App)Codec.STRING.optionalFieldOf("team").forGetter(bv::n), (App)dz.a.optionalFieldOf("slots").forGetter(bv::o)).apply((Applicative)$$1, bv::new)));
    public static final Codec<bg> b = Codec.withAlternative(bg.a, a, bv::a);

    public bv(Optional<by> $$0, Optional<bm> $$1, Optional<dj> $$2, b $$3, Optional<di> $$4, Optional<dk> $$5, Optional<bt> $$6, Optional<bs> $$7, Optional<bw> $$8, Optional<Integer> $$9, Optional<bv> $$10, Optional<bv> $$11, Optional<bv> $$12, Optional<String> $$13, Optional<dz> $$14) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
        this.f = $$3;
        this.g = $$4;
        this.h = $$5;
        this.i = $$6;
        this.j = $$7;
        this.k = $$8;
        this.l = $$9;
        this.m = $$10;
        this.n = $$11;
        this.o = $$12;
        this.p = $$13;
        this.q = $$14;
    }

    public static bg a(a $$0) {
        return bv.a($$0.b());
    }

    public static Optional<bg> a(Optional<bv> $$0) {
        return $$0.map(bv::a);
    }

    public static List<bg> a(a ... $$0) {
        return Stream.of($$0).map(bv::a).toList();
    }

    public static bg a(bv $$0) {
        evc $$1 = evf.a(err.b.a, $$0).build();
        return new bg(List.of($$1));
    }

    public boolean a(aqv $$0, @Nullable bsr $$1) {
        return this.a($$0.A(), $$0.dm(), $$1);
    }

    public boolean a(aqu $$0, @Nullable exc $$1, @Nullable bsr $$22) {
        eyb $$7;
        if ($$22 == null) {
            return false;
        }
        if (this.c.isPresent() && !this.c.get().b($$22.am())) {
            return false;
        }
        if ($$1 == null ? this.d.isPresent() : this.d.isPresent() && !this.d.get().a($$1.c, $$1.d, $$1.e, $$22.dt(), $$22.dv(), $$22.dz())) {
            return false;
        }
        if (this.e.isPresent()) {
            exc $$3 = $$22.ag();
            exc $$4 = $$3.a(20.0);
            if (!this.e.get().a($$4.c, $$4.d, $$4.e, $$22.ac)) {
                return false;
            }
        }
        if (this.f.b.isPresent() && !this.f.b.get().a($$0, $$22.dt(), $$22.dv(), $$22.dz())) {
            return false;
        }
        if (this.f.c.isPresent()) {
            exc $$5 = exc.b($$22.aM());
            if (!this.f.c.get().a($$0, $$5.a(), $$5.b(), $$5.c())) {
                return false;
            }
        }
        if (this.f.d.isPresent()) {
            exc $$6 = exc.b($$22.aL());
            if (!this.f.d.get().a($$0, $$6.a(), $$6.b(), $$6.c())) {
                return false;
            }
        }
        if (this.g.isPresent() && !this.g.get().a($$22)) {
            return false;
        }
        if (this.i.isPresent() && !this.i.get().a($$22)) {
            return false;
        }
        if (this.j.isPresent() && !this.j.get().a($$22)) {
            return false;
        }
        if (this.k.isPresent() && !this.k.get().a($$22, $$0, $$1)) {
            return false;
        }
        if (this.m.isPresent() && !this.m.get().a($$0, $$1, $$22.dc())) {
            return false;
        }
        if (this.n.isPresent() && $$22.cS().stream().noneMatch($$2 -> this.n.get().a($$0, $$1, (bsr)$$2))) {
            return false;
        }
        if (this.o.isPresent() && !this.o.get().a($$0, $$1, $$22 instanceof btp ? ((btp)$$22).p() : null)) {
            return false;
        }
        if (this.l.isPresent() && $$22.ai % this.l.get() != 0) {
            return false;
        }
        if (this.p.isPresent() && (($$7 = $$22.ck()) == null || !this.p.get().equals(((eyi)$$7).b()))) {
            return false;
        }
        if (this.q.isPresent() && !this.q.get().a($$22)) {
            return false;
        }
        return !this.h.isPresent() || this.h.get().a($$22);
    }

    public static err b(aqv $$0, bsr $$1) {
        eru $$2 = new eru.a($$0.A()).a(eun.a, $$1).a(eun.f, $$0.dm()).a(eum.n);
        return new err.a($$2).a(Optional.empty());
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{bv.class, "entityType;distanceToPlayer;movement;location;effects;nbt;flags;equipment;subPredicate;periodicTick;vehicle;passenger;targetedEntity;team;slots", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{bv.class, "entityType;distanceToPlayer;movement;location;effects;nbt;flags;equipment;subPredicate;periodicTick;vehicle;passenger;targetedEntity;team;slots", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{bv.class, "entityType;distanceToPlayer;movement;location;effects;nbt;flags;equipment;subPredicate;periodicTick;vehicle;passenger;targetedEntity;team;slots", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q"}, this, $$0);
    }

    public Optional<by> a() {
        return this.c;
    }

    public Optional<bm> b() {
        return this.d;
    }

    public Optional<dj> c() {
        return this.e;
    }

    public b d() {
        return this.f;
    }

    public Optional<di> e() {
        return this.g;
    }

    public Optional<dk> f() {
        return this.h;
    }

    public Optional<bt> g() {
        return this.i;
    }

    public Optional<bs> h() {
        return this.j;
    }

    public Optional<bw> i() {
        return this.k;
    }

    public Optional<Integer> j() {
        return this.l;
    }

    public Optional<bv> k() {
        return this.m;
    }

    public Optional<bv> l() {
        return this.n;
    }

    public Optional<bv> m() {
        return this.o;
    }

    public Optional<String> n() {
        return this.p;
    }

    public Optional<dz> o() {
        return this.q;
    }

    public static final class b
    extends Record {
        final Optional<df> b;
        final Optional<df> c;
        final Optional<df> d;
        public static final MapCodec<b> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)df.a.optionalFieldOf("location").forGetter(b::a), (App)df.a.optionalFieldOf("stepping_on").forGetter(b::b), (App)df.a.optionalFieldOf("movement_affected_by").forGetter(b::c)).apply((Applicative)$$0, b::new));

        public b(Optional<df> $$0, Optional<df> $$1, Optional<df> $$2) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "located;steppingOn;affectsMovement", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "located;steppingOn;affectsMovement", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "located;steppingOn;affectsMovement", "b", "c", "d"}, this, $$0);
        }

        public Optional<df> a() {
            return this.b;
        }

        public Optional<df> b() {
            return this.c;
        }

        public Optional<df> c() {
            return this.d;
        }
    }

    public static class a {
        private Optional<by> a = Optional.empty();
        private Optional<bm> b = Optional.empty();
        private Optional<bm> c = Optional.empty();
        private Optional<dj> d = Optional.empty();
        private Optional<b> e = Optional.empty();
        private Optional<df> f = Optional.empty();
        private Optional<df> g = Optional.empty();
        private Optional<df> h = Optional.empty();
        private Optional<di> i = Optional.empty();
        private Optional<dk> j = Optional.empty();
        private Optional<bt> k = Optional.empty();
        private Optional<bs> l = Optional.empty();
        private Optional<bw> m = Optional.empty();
        private Optional<Integer> n = Optional.empty();
        private Optional<bv> o = Optional.empty();
        private Optional<bv> p = Optional.empty();
        private Optional<bv> q = Optional.empty();
        private Optional<String> r = Optional.empty();
        private Optional<dz> s = Optional.empty();

        public static a a() {
            return new a();
        }

        public a a(bsx<?> $$0) {
            this.a = Optional.of(by.a($$0));
            return this;
        }

        public a a(awu<bsx<?>> $$0) {
            this.a = Optional.of(by.a($$0));
            return this;
        }

        public a a(by $$0) {
            this.a = Optional.of($$0);
            return this;
        }

        public a a(bm $$0) {
            this.b = Optional.of($$0);
            return this;
        }

        public a a(dj $$0) {
            this.d = Optional.of($$0);
            return this;
        }

        public a a(df.a $$0) {
            this.f = Optional.of($$0.b());
            return this;
        }

        public a b(df.a $$0) {
            this.g = Optional.of($$0.b());
            return this;
        }

        public a c(df.a $$0) {
            this.h = Optional.of($$0.b());
            return this;
        }

        public a a(di.a $$0) {
            this.i = $$0.b();
            return this;
        }

        public a a(dk $$0) {
            this.j = Optional.of($$0);
            return this;
        }

        public a a(bt.a $$0) {
            this.k = Optional.of($$0.b());
            return this;
        }

        public a a(bs.a $$0) {
            this.l = Optional.of($$0.b());
            return this;
        }

        public a a(bs $$0) {
            this.l = Optional.of($$0);
            return this;
        }

        public a a(bw $$0) {
            this.m = Optional.of($$0);
            return this;
        }

        public a a(int $$0) {
            this.n = Optional.of($$0);
            return this;
        }

        public a a(a $$0) {
            this.o = Optional.of($$0.b());
            return this;
        }

        public a b(a $$0) {
            this.p = Optional.of($$0.b());
            return this;
        }

        public a c(a $$0) {
            this.q = Optional.of($$0.b());
            return this;
        }

        public a a(String $$0) {
            this.r = Optional.of($$0);
            return this;
        }

        public a a(dz $$0) {
            this.s = Optional.of($$0);
            return this;
        }

        public bv b() {
            return new bv(this.a, this.b, this.d, new b(this.f, this.g, this.h), this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s);
        }
    }
}

