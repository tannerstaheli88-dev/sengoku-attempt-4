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
import java.util.function.Predicate;

public final class cy
extends Record
implements dw<cyb> {
    private final Optional<bd<arl<wz>, a>> c;
    private final Optional<String> d;
    private final Optional<String> e;
    private final dh.d f;
    private final Optional<Boolean> g;
    public static final Codec<cy> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bd.a(cy$a.a).optionalFieldOf("pages").forGetter(cy::b), (App)Codec.STRING.optionalFieldOf("author").forGetter(cy::c), (App)Codec.STRING.optionalFieldOf("title").forGetter(cy::d), (App)dh.d.d.optionalFieldOf("generation", (Object)dh.d.c).forGetter(cy::e), (App)Codec.BOOL.optionalFieldOf("resolved").forGetter(cy::f)).apply((Applicative)$$0, cy::new));

    public cy(Optional<bd<arl<wz>, a>> $$0, Optional<String> $$1, Optional<String> $$2, dh.d $$3, Optional<Boolean> $$4) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
        this.f = $$3;
        this.g = $$4;
    }

    @Override
    public kp<cyb> a() {
        return kq.J;
    }

    @Override
    public boolean a(cuq $$0, cyb $$1) {
        if (this.d.isPresent() && !this.d.get().equals($$1.e())) {
            return false;
        }
        if (this.e.isPresent() && !this.e.get().equals($$1.d().a())) {
            return false;
        }
        if (!this.f.d($$1.f())) {
            return false;
        }
        if (this.g.isPresent() && this.g.get().booleanValue() != $$1.g()) {
            return false;
        }
        return !this.c.isPresent() || this.c.get().a($$1.a());
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cy.class, "pages;author;title;generation;resolved", "c", "d", "e", "f", "g"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cy.class, "pages;author;title;generation;resolved", "c", "d", "e", "f", "g"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cy.class, "pages;author;title;generation;resolved", "c", "d", "e", "f", "g"}, this, $$0);
    }

    public Optional<bd<arl<wz>, a>> b() {
        return this.c;
    }

    public Optional<String> c() {
        return this.d;
    }

    public Optional<String> d() {
        return this.e;
    }

    public dh.d e() {
        return this.f;
    }

    public Optional<Boolean> f() {
        return this.g;
    }

    public static final class a
    extends Record
    implements Predicate<arl<wz>> {
        private final wz b;
        public static final Codec<a> a = xb.a.xmap(a::new, a::a);

        public a(wz $$0) {
            this.b = $$0;
        }

        public boolean a(arl<wz> $$0) {
            return $$0.a().equals(this.b);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "contents", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "contents", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "contents", "b"}, this, $$0);
        }

        public wz a() {
            return this.b;
        }

        @Override
        public /* synthetic */ boolean test(Object object) {
            return this.a((arl)object);
        }
    }
}

