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
import java.security.PrivateKey;
import java.time.Instant;

public record cmz(PrivateKey b, cna c, Instant d) {
    public static final Codec<cmz> a = RecordCodecBuilder.create($$0 -> $$0.group((App)axl.g.fieldOf("private_key").forGetter(cmz::b), (App)cna.c.fieldOf("public_key").forGetter(cmz::c), (App)axw.o.fieldOf("refreshed_after").forGetter(cmz::d)).apply((Applicative)$$0, cmz::new));

    public boolean a() {
        return this.d.isBefore(Instant.now());
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cmz.class, "privateKey;publicKey;refreshedAfter", "b", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cmz.class, "privateKey;publicKey;refreshedAfter", "b", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cmz.class, "privateKey;publicKey;refreshedAfter", "b", "c", "d"}, this, $$0);
    }
}

