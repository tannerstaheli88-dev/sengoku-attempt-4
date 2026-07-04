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
import java.util.Collection;
import java.util.Optional;
import javax.annotation.Nullable;

public final class aw
extends Record {
    private final Optional<jq<dfy>> c;
    private final Optional<eb> d;
    private final Optional<dk> e;
    public static final Codec<aw> a = RecordCodecBuilder.create($$0 -> $$0.group((App)kb.a(lu.f).optionalFieldOf("blocks").forGetter(aw::b), (App)eb.a.optionalFieldOf("state").forGetter(aw::c), (App)dk.a.optionalFieldOf("nbt").forGetter(aw::d)).apply((Applicative)$$0, aw::new));
    public static final yx<wk, aw> b = yx.a(yv.a(yv.c(lu.f)), aw::b, yv.a(eb.b), aw::c, yv.a(dk.b), aw::d, aw::new);

    public aw(Optional<jq<dfy>> $$0, Optional<eb> $$1, Optional<dk> $$2) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
    }

    public boolean a(aqu $$0, jd $$1) {
        if (!$$0.p($$1)) {
            return false;
        }
        if (!this.a($$0.a_($$1))) {
            return false;
        }
        return !this.e.isPresent() || aw.a($$0, $$0.c_($$1), this.e.get());
    }

    public boolean a(dtg $$0) {
        if (!this.a($$0.a())) {
            return false;
        }
        return !this.e.isPresent() || aw.a($$0.c(), $$0.b(), this.e.get());
    }

    private boolean a(dtc $$0) {
        if (this.c.isPresent() && !$$0.a(this.c.get())) {
            return false;
        }
        return !this.d.isPresent() || this.d.get().a($$0);
    }

    private static boolean a(dcz $$0, @Nullable dqh $$1, dk $$2) {
        return $$1 != null && $$2.a($$1.b($$0.H_()));
    }

    public boolean a() {
        return this.e.isPresent();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{aw.class, "blocks;properties;nbt", "c", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{aw.class, "blocks;properties;nbt", "c", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{aw.class, "blocks;properties;nbt", "c", "d", "e"}, this, $$0);
    }

    public Optional<jq<dfy>> b() {
        return this.c;
    }

    public Optional<eb> c() {
        return this.d;
    }

    public Optional<dk> d() {
        return this.e;
    }

    public static class a {
        private Optional<jq<dfy>> a = Optional.empty();
        private Optional<eb> b = Optional.empty();
        private Optional<dk> c = Optional.empty();

        private a() {
        }

        public static a a() {
            return new a();
        }

        public a a(dfy ... $$0) {
            this.a = Optional.of(jq.a(dfy::s, $$0));
            return this;
        }

        public a a(Collection<dfy> $$0) {
            this.a = Optional.of(jq.a(dfy::s, $$0));
            return this;
        }

        public a a(awu<dfy> $$0) {
            this.a = Optional.of(lt.e.a($$0));
            return this;
        }

        public a a(ub $$0) {
            this.c = Optional.of(new dk($$0));
            return this;
        }

        public a a(eb.a $$0) {
            this.b = $$0.b();
            return this;
        }

        public aw b() {
            return new aw(this.a, this.b, this.c);
        }
    }
}

