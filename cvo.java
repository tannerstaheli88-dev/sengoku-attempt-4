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

public final class cvo
extends Enum<cvo>
implements azk {
    public static final /* enum */ cvo a = new cvo(0, "common", n.p);
    public static final /* enum */ cvo b = new cvo(1, "uncommon", n.o);
    public static final /* enum */ cvo c = new cvo(2, "rare", n.l);
    public static final /* enum */ cvo d = new cvo(3, "epic", n.n);
    public static final Codec<cvo> e;
    public static final IntFunction<cvo> f;
    public static final yx<ByteBuf, cvo> g;
    private final int h;
    private final String i;
    private final n j;
    private static final /* synthetic */ cvo[] k;

    public static cvo[] values() {
        return (cvo[])k.clone();
    }

    public static cvo valueOf(String $$0) {
        return Enum.valueOf(cvo.class, $$0);
    }

    private cvo(int $$0, String $$1, n $$2) {
        this.h = $$0;
        this.i = $$1;
        this.j = $$2;
    }

    public n a() {
        return this.j;
    }

    @Override
    public String c() {
        return this.i;
    }

    private static /* synthetic */ cvo[] b() {
        return new cvo[]{a, b, c, d};
    }

    static {
        k = cvo.b();
        e = azk.b(cvo::values);
        f = axe.a($$0 -> $$0.h, cvo.values(), axe.a.a);
        g = yv.a(f, (T $$0) -> $$0.h);
    }
}

