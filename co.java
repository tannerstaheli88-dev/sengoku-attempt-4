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

public final class co
extends Record
implements dw<cxl> {
    private final a c;
    public static final Codec<co> a = co$a.a.xmap(co::new, co::b);

    public co(a $$0) {
        this.c = $$0;
    }

    @Override
    public kp<cxl> a() {
        return kq.U;
    }

    @Override
    public boolean a(cuq $$0, cxl $$1) {
        return this.c.a($$1);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{co.class, "predicate", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{co.class, "predicate", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{co.class, "predicate", "c"}, this, $$0);
    }

    public a b() {
        return this.c;
    }

    public static final class a
    extends Record
    implements Predicate<cxl> {
        private final Optional<cxl.a> b;
        private final Optional<Boolean> c;
        private final Optional<Boolean> d;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)cxl.a.g.optionalFieldOf("shape").forGetter(a::a), (App)Codec.BOOL.optionalFieldOf("has_twinkle").forGetter(a::b), (App)Codec.BOOL.optionalFieldOf("has_trail").forGetter(a::c)).apply((Applicative)$$0, a::new));

        public a(Optional<cxl.a> $$0, Optional<Boolean> $$1, Optional<Boolean> $$2) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
        }

        public boolean a(cxl $$0) {
            if (this.b.isPresent() && this.b.get() != $$0.a()) {
                return false;
            }
            if (this.c.isPresent() && this.c.get().booleanValue() != $$0.e()) {
                return false;
            }
            return !this.d.isPresent() || this.d.get().booleanValue() == $$0.d();
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "shape;twinkle;trail", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "shape;twinkle;trail", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "shape;twinkle;trail", "b", "c", "d"}, this, $$0);
        }

        public Optional<cxl.a> a() {
            return this.b;
        }

        public Optional<Boolean> b() {
            return this.c;
        }

        public Optional<Boolean> c() {
            return this.d;
        }

        @Override
        public /* synthetic */ boolean test(Object object) {
            return this.a((cxl)object);
        }
    }
}

