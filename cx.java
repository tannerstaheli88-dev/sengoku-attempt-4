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

public final class cx
extends Record
implements dw<cya> {
    private final Optional<bd<arl<String>, a>> c;
    public static final Codec<cx> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bd.a(cx$a.a).optionalFieldOf("pages").forGetter(cx::b)).apply((Applicative)$$0, cx::new));

    public cx(Optional<bd<arl<String>, a>> $$0) {
        this.c = $$0;
    }

    @Override
    public kp<cya> a() {
        return kq.I;
    }

    @Override
    public boolean a(cuq $$0, cya $$1) {
        return !this.c.isPresent() || this.c.get().a($$1.a());
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cx.class, "pages", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cx.class, "pages", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cx.class, "pages", "c"}, this, $$0);
    }

    public Optional<bd<arl<String>, a>> b() {
        return this.c;
    }

    public static final class a
    extends Record
    implements Predicate<arl<String>> {
        private final String b;
        public static final Codec<a> a = Codec.STRING.xmap(a::new, a::a);

        public a(String $$0) {
            this.b = $$0;
        }

        public boolean a(arl<String> $$0) {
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

        public String a() {
            return this.b;
        }

        @Override
        public /* synthetic */ boolean test(Object object) {
            return this.a((arl)object);
        }
    }
}

