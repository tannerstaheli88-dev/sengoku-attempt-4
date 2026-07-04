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

public final class dpx
extends Record {
    private final akr e;
    private final String f;
    public static final Codec<dpx> a = RecordCodecBuilder.create($$0 -> $$0.group((App)akr.a.fieldOf("asset_id").forGetter(dpx::a), (App)Codec.STRING.fieldOf("translation_key").forGetter(dpx::b)).apply((Applicative)$$0, dpx::new));
    public static final yx<wk, dpx> b = yx.a(akr.b, dpx::a, yv.l, dpx::b, dpx::new);
    public static final Codec<jm<dpx>> c = akn.a(lu.d, a);
    public static final yx<wk, jm<dpx>> d = yv.a(lu.d, b);

    public dpx(akr $$0, String $$1) {
        this.e = $$0;
        this.f = $$1;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dpx.class, "assetId;translationKey", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dpx.class, "assetId;translationKey", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dpx.class, "assetId;translationKey", "e", "f"}, this, $$0);
    }

    public akr a() {
        return this.e;
    }

    public String b() {
        return this.f;
    }
}

