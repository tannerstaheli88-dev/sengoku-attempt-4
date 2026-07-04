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

public final class cv
extends Record
implements dw<cwx> {
    private final Optional<jq<cwy>> c;
    private final Optional<jq<cxa>> d;
    public static final Codec<cv> a = RecordCodecBuilder.create($$0 -> $$0.group((App)kb.a(lu.aW).optionalFieldOf("material").forGetter(cv::b), (App)kb.a(lu.aX).optionalFieldOf("pattern").forGetter(cv::c)).apply((Applicative)$$0, cv::new));

    public cv(Optional<jq<cwy>> $$0, Optional<jq<cxa>> $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    @Override
    public kp<cwx> a() {
        return kq.K;
    }

    @Override
    public boolean a(cuq $$0, cwx $$1) {
        if (this.c.isPresent() && !this.c.get().a($$1.b())) {
            return false;
        }
        return !this.d.isPresent() || this.d.get().a($$1.a());
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cv.class, "material;pattern", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cv.class, "material;pattern", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cv.class, "material;pattern", "c", "d"}, this, $$0);
    }

    public Optional<jq<cwy>> b() {
        return this.c;
    }

    public Optional<jq<cxa>> c() {
        return this.d;
    }
}

