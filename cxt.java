/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 */
import io.netty.buffer.ByteBuf;
import java.util.function.IntFunction;

public final class cxt
extends Enum<cxt> {
    public static final /* enum */ cxt a = new cxt(0);
    public static final /* enum */ cxt b = new cxt(1);
    public static final IntFunction<cxt> c;
    public static final yx<ByteBuf, cxt> d;
    private final int e;
    private static final /* synthetic */ cxt[] f;

    public static cxt[] values() {
        return (cxt[])f.clone();
    }

    public static cxt valueOf(String $$0) {
        return Enum.valueOf(cxt.class, $$0);
    }

    private cxt(int $$0) {
        this.e = $$0;
    }

    public int a() {
        return this.e;
    }

    private static /* synthetic */ cxt[] b() {
        return new cxt[]{a, b};
    }

    static {
        f = cxt.b();
        c = axe.a(cxt::a, cxt.values(), axe.a.a);
        d = yv.a(c, cxt::a);
    }
}

