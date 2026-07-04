/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;

public final class flp
extends Enum<flp>
implements azk {
    public static final /* enum */ flp a = new flp("bitmap", flm.a.a);
    public static final /* enum */ flp b = new flp("ttf", flr.a);
    public static final /* enum */ flp c = new flp("space", ezo.a.a);
    public static final /* enum */ flp d = new flp("unihex", fls.b.a);
    public static final /* enum */ flp e = new flp("reference", flq.a);
    public static final Codec<flp> f;
    private final String g;
    private final MapCodec<? extends flo> h;
    private static final /* synthetic */ flp[] i;

    public static flp[] values() {
        return (flp[])i.clone();
    }

    public static flp valueOf(String $$0) {
        return Enum.valueOf(flp.class, $$0);
    }

    private flp(String $$0, MapCodec<? extends flo> $$1) {
        this.g = $$0;
        this.h = $$1;
    }

    @Override
    public String c() {
        return this.g;
    }

    public MapCodec<? extends flo> a() {
        return this.h;
    }

    private static /* synthetic */ flp[] b() {
        return new flp[]{a, b, c, d, e};
    }

    static {
        i = flp.b();
        f = azk.a(flp::values);
    }
}

