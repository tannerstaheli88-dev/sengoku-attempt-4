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
import java.util.function.Consumer;

public final class cxz
extends Record
implements cxy {
    private final boolean c;
    public static final Codec<cxz> a = RecordCodecBuilder.create($$0 -> $$0.group((App)Codec.BOOL.optionalFieldOf("show_in_tooltip", (Object)true).forGetter(cxz::a)).apply((Applicative)$$0, cxz::new));
    public static final yx<ByteBuf, cxz> b = yv.b.a(cxz::new, cxz::a);
    private static final wz d = wz.c("item.unbreakable").a(n.j);

    public cxz(boolean $$0) {
        this.c = $$0;
    }

    @Override
    public void a(cul.b $$0, Consumer<wz> $$1, cwm $$2) {
        if (this.c) {
            $$1.accept(d);
        }
    }

    public cxz a(boolean $$0) {
        return new cxz($$0);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cxz.class, "showInTooltip", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cxz.class, "showInTooltip", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cxz.class, "showInTooltip", "c"}, this, $$0);
    }

    public boolean a() {
        return this.c;
    }
}

