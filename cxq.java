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
import java.util.Optional;

public final class cxq
extends Record {
    private final Optional<jl> c;
    private final boolean d;
    public static final Codec<cxq> a = RecordCodecBuilder.create($$0 -> $$0.group((App)jl.b.optionalFieldOf("target").forGetter(cxq::a), (App)Codec.BOOL.optionalFieldOf("tracked", (Object)true).forGetter(cxq::b)).apply((Applicative)$$0, cxq::new));
    public static final yx<ByteBuf, cxq> b = yx.a(jl.c.a(yv::a), cxq::a, yv.b, cxq::b, cxq::new);

    public cxq(Optional<jl> $$0, boolean $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    public cxq a(aqu $$0) {
        if (!this.d || this.c.isEmpty()) {
            return this;
        }
        if (this.c.get().a() != $$0.af()) {
            return this;
        }
        jd $$1 = this.c.get().b();
        if (!$$0.k($$1) || !$$0.y().a(cew.s, $$1)) {
            return new cxq(Optional.empty(), true);
        }
        return this;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cxq.class, "target;tracked", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cxq.class, "target;tracked", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cxq.class, "target;tracked", "c", "d"}, this, $$0);
    }

    public Optional<jl> a() {
        return this.c;
    }

    public boolean b() {
        return this.d;
    }
}

