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

public final class cd
extends Record {
    private final Optional<jq<epd>> b;
    private final Optional<eb> c;
    public static final Codec<cd> a = RecordCodecBuilder.create($$0 -> $$0.group((App)kb.a(lu.D).optionalFieldOf("fluids").forGetter(cd::a), (App)eb.a.optionalFieldOf("state").forGetter(cd::b)).apply((Applicative)$$0, cd::new));

    public cd(Optional<jq<epd>> $$0, Optional<eb> $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    public boolean a(aqu $$0, jd $$1) {
        if (!$$0.p($$1)) {
            return false;
        }
        epe $$2 = $$0.b_($$1);
        if (this.b.isPresent() && !$$2.a(this.b.get())) {
            return false;
        }
        return !this.c.isPresent() || this.c.get().a($$2);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cd.class, "fluids;properties", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cd.class, "fluids;properties", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cd.class, "fluids;properties", "b", "c"}, this, $$0);
    }

    public Optional<jq<epd>> a() {
        return this.b;
    }

    public Optional<eb> b() {
        return this.c;
    }

    public static class a {
        private Optional<jq<epd>> a = Optional.empty();
        private Optional<eb> b = Optional.empty();

        private a() {
        }

        public static a a() {
            return new a();
        }

        public a a(epd $$0) {
            this.a = Optional.of(jq.a($$0.k()));
            return this;
        }

        public a a(jq<epd> $$0) {
            this.a = Optional.of($$0);
            return this;
        }

        public a a(eb $$0) {
            this.b = Optional.of($$0);
            return this;
        }

        public cd b() {
            return new cd(this.a, this.b);
        }
    }
}

