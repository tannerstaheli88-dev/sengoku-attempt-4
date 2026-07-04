/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  io.netty.buffer.ByteBuf
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class cjd
extends Record {
    private final int e;
    private final int f;
    private final akr g;
    public static final Codec<cjd> a = RecordCodecBuilder.create($$0 -> $$0.group((App)axw.a(1, 16).fieldOf("width").forGetter(cjd::b), (App)axw.a(1, 16).fieldOf("height").forGetter(cjd::c), (App)akr.a.fieldOf("asset_id").forGetter(cjd::d)).apply((Applicative)$$0, cjd::new));
    public static final yx<ByteBuf, cjd> b = yx.a(yv.g, cjd::b, yv.g, cjd::c, akr.b, cjd::d, cjd::new);
    public static final Codec<jm<cjd>> c = akn.a(lu.X, a);
    public static final yx<wk, jm<cjd>> d = yv.a(lu.X, b);

    public cjd(int $$0, int $$1, akr $$2) {
        this.e = $$0;
        this.f = $$1;
        this.g = $$2;
    }

    public int a() {
        return this.b() * this.c();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cjd.class, "width;height;assetId", "e", "f", "g"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cjd.class, "width;height;assetId", "e", "f", "g"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cjd.class, "width;height;assetId", "e", "f", "g"}, this, $$0);
    }

    public int b() {
        return this.e;
    }

    public int c() {
        return this.f;
    }

    public akr d() {
        return this.g;
    }
}

