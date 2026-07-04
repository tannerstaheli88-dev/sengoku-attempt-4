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

public final class ci
extends Record
implements dw<cxf> {
    private final Optional<bd<cuq, cs>> c;
    public static final Codec<ci> a = RecordCodecBuilder.create($$0 -> $$0.group((App)bd.a(cs.a).optionalFieldOf("items").forGetter(ci::b)).apply((Applicative)$$0, ci::new));

    public ci(Optional<bd<cuq, cs>> $$0) {
        this.c = $$0;
    }

    @Override
    public kp<cxf> a() {
        return kq.F;
    }

    @Override
    public boolean a(cuq $$0, cxf $$1) {
        return !this.c.isPresent() || this.c.get().a($$1.b());
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ci.class, "items", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ci.class, "items", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ci.class, "items", "c"}, this, $$0);
    }

    public Optional<bd<cuq, cs>> b() {
        return this.c;
    }
}

