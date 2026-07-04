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
import java.util.List;
import java.util.function.Consumer;

public final class cxm
extends Record
implements cxy {
    private final int d;
    private final List<cxl> e;
    public static final int a = 256;
    public static final Codec<cxm> b = RecordCodecBuilder.create($$0 -> $$0.group((App)axw.j.optionalFieldOf("flight_duration", (Object)0).forGetter(cxm::a), (App)cxl.c.sizeLimitedListOf(256).optionalFieldOf("explosions", List.of()).forGetter(cxm::b)).apply((Applicative)$$0, cxm::new));
    public static final yx<ByteBuf, cxm> c = yx.a(yv.g, cxm::a, cxl.d.a(yv.c(256)), cxm::b, cxm::new);

    public cxm(int $$0, List<cxl> $$1) {
        if ($$1.size() > 256) {
            throw new IllegalArgumentException("Got " + $$1.size() + " explosions, but maximum is 256");
        }
        this.d = $$0;
        this.e = $$1;
    }

    @Override
    public void a(cul.b $$0, Consumer<wz> $$12, cwm $$2) {
        if (this.d > 0) {
            $$12.accept(wz.c("item.minecraft.firework_rocket.flight").b(wy.v).f(String.valueOf(this.d)).a(n.h));
        }
        for (cxl $$3 : this.e) {
            $$3.a($$12);
            $$3.b($$1 -> $$12.accept(wz.b("  ").b((wz)$$1)));
        }
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cxm.class, "flightDuration;explosions", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cxm.class, "flightDuration;explosions", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cxm.class, "flightDuration;explosions", "d", "e"}, this, $$0);
    }

    public int a() {
        return this.d;
    }

    public List<cxl> b() {
        return this.e;
    }
}

