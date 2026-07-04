/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  io.netty.buffer.ByteBuf
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

public final class jl
extends Record {
    private final akq<dcw> d;
    private final jd e;
    public static final MapCodec<jl> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)dcw.g.fieldOf("dimension").forGetter(jl::a), (App)jd.a.fieldOf("pos").forGetter(jl::b)).apply((Applicative)$$0, jl::a));
    public static final Codec<jl> b = a.codec();
    public static final yx<ByteBuf, jl> c = yx.a(akq.b(lu.ba), jl::a, jd.b, jl::b, jl::a);

    public jl(akq<dcw> $$0, jd $$1) {
        this.d = $$0;
        this.e = $$1;
    }

    public static jl a(akq<dcw> $$0, jd $$1) {
        return new jl($$0, $$1);
    }

    @Override
    public String toString() {
        return String.valueOf(this.d) + " " + String.valueOf(this.e);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{jl.class, "dimension;pos", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{jl.class, "dimension;pos", "d", "e"}, this, $$0);
    }

    public akq<dcw> a() {
        return this.d;
    }

    public jd b() {
        return this.e;
    }
}

