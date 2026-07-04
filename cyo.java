/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  io.netty.buffer.ByteBuf
 */
import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import java.util.function.IntFunction;

public final class cyo
extends Enum<cyo>
implements azk {
    public static final /* enum */ cyo a = new cyo("building", 0);
    public static final /* enum */ cyo b = new cyo("redstone", 1);
    public static final /* enum */ cyo c = new cyo("equipment", 2);
    public static final /* enum */ cyo d = new cyo("misc", 3);
    public static final Codec<cyo> e;
    public static final IntFunction<cyo> f;
    public static final yx<ByteBuf, cyo> g;
    private final String h;
    private final int i;
    private static final /* synthetic */ cyo[] j;

    public static cyo[] values() {
        return (cyo[])j.clone();
    }

    public static cyo valueOf(String $$0) {
        return Enum.valueOf(cyo.class, $$0);
    }

    private cyo(String $$0, int $$1) {
        this.h = $$0;
        this.i = $$1;
    }

    @Override
    public String c() {
        return this.h;
    }

    private int a() {
        return this.i;
    }

    private static /* synthetic */ cyo[] b() {
        return new cyo[]{a, b, c, d};
    }

    static {
        j = cyo.b();
        e = azk.a(cyo::values);
        f = axe.a(cyo::a, cyo.values(), axe.a.a);
        g = yv.a(f, cyo::a);
    }
}

