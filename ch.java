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

public final class ch
extends Record
implements dw<cxn> {
    private final Optional<bd<cxn.b, a>> c;
    public static final Codec<ch> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bd.a(ch$a.a).optionalFieldOf("modifiers").forGetter(ch::b)).apply((Applicative)$$0, ch::new));

    public ch(Optional<bd<cxn.b, a>> $$0) {
        this.c = $$0;
    }

    @Override
    public kp<cxn> a() {
        return kq.n;
    }

    @Override
    public boolean a(cuq $$0, cxn $$1) {
        return !this.c.isPresent() || this.c.get().a($$1.b());
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ch.class, "modifiers", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ch.class, "modifiers", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ch.class, "modifiers", "c"}, this, $$0);
    }

    public Optional<bd<cxn.b, a>> b() {
        return this.c;
    }

    public static final class a
    extends Record
    implements Predicate<cxn.b> {
        private final Optional<jq<bur>> b;
        private final Optional<akr> c;
        private final dh.c d;
        private final Optional<buu.a> e;
        private final Optional<bsz> f;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)kb.a(lu.c).optionalFieldOf("attribute").forGetter(a::a), (App)akr.a.optionalFieldOf("id").forGetter(a::b), (App)dh.c.d.optionalFieldOf("amount", (Object)dh.c.c).forGetter(a::c), (App)buu.a.f.optionalFieldOf("operation").forGetter(a::d), (App)bsz.l.optionalFieldOf("slot").forGetter(a::e)).apply((Applicative)$$0, a::new));

        public a(Optional<jq<bur>> $$0, Optional<akr> $$1, dh.c $$2, Optional<buu.a> $$3, Optional<bsz> $$4) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
            this.e = $$3;
            this.f = $$4;
        }

        public boolean a(cxn.b $$0) {
            if (this.b.isPresent() && !this.b.get().a($$0.a())) {
                return false;
            }
            if (this.c.isPresent() && !this.c.get().equals($$0.b().b())) {
                return false;
            }
            if (!this.d.d($$0.b().c())) {
                return false;
            }
            if (this.e.isPresent() && this.e.get() != $$0.b().d()) {
                return false;
            }
            return !this.f.isPresent() || this.f.get() == $$0.c();
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "attribute;id;amount;operation;slot", "b", "c", "d", "e", "f"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "attribute;id;amount;operation;slot", "b", "c", "d", "e", "f"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "attribute;id;amount;operation;slot", "b", "c", "d", "e", "f"}, this, $$0);
        }

        public Optional<jq<bur>> a() {
            return this.b;
        }

        public Optional<akr> b() {
            return this.c;
        }

        public dh.c c() {
            return this.d;
        }

        public Optional<buu.a> d() {
            return this.e;
        }

        public Optional<bsz> e() {
            return this.f;
        }

        @Override
        public /* synthetic */ boolean test(Object object) {
            return this.a((cxn.b)object);
        }
    }
}

