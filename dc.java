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

public final class dc
extends Record {
    private final dh.d b;
    public static final Codec<dc> a = RecordCodecBuilder.create($$0 -> $$0.group((App)dh.d.d.optionalFieldOf("light", (Object)dh.d.c).forGetter(dc::a)).apply((Applicative)$$0, dc::new));

    public dc(dh.d $$0) {
        this.b = $$0;
    }

    public boolean a(aqu $$0, jd $$1) {
        if (!$$0.p($$1)) {
            return false;
        }
        return this.b.d($$0.A($$1));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dc.class, "composite", "b"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dc.class, "composite", "b"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dc.class, "composite", "b"}, this, $$0);
    }

    public dh.d a() {
        return this.b;
    }

    public static class a {
        private dh.d a = dh.d.c;

        public static a a() {
            return new a();
        }

        public a a(dh.d $$0) {
            this.a = $$0;
            return this;
        }

        public dc b() {
            return new dc(this.a);
        }
    }
}

