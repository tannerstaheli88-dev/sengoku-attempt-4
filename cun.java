/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;
import java.util.function.IntFunction;

public final class cun
extends Enum<cun>
implements azk {
    public static final /* enum */ cun a = new cun(0, "none");
    public static final /* enum */ cun b = new cun(1, "thirdperson_lefthand");
    public static final /* enum */ cun c = new cun(2, "thirdperson_righthand");
    public static final /* enum */ cun d = new cun(3, "firstperson_lefthand");
    public static final /* enum */ cun e = new cun(4, "firstperson_righthand");
    public static final /* enum */ cun f = new cun(5, "head");
    public static final /* enum */ cun g = new cun(6, "gui");
    public static final /* enum */ cun h = new cun(7, "ground");
    public static final /* enum */ cun i = new cun(8, "fixed");
    public static final Codec<cun> j;
    public static final IntFunction<cun> k;
    private final byte l;
    private final String m;
    private static final /* synthetic */ cun[] n;

    public static cun[] values() {
        return (cun[])n.clone();
    }

    public static cun valueOf(String $$0) {
        return Enum.valueOf(cun.class, $$0);
    }

    private cun(int $$0, String $$1) {
        this.m = $$1;
        this.l = (byte)$$0;
    }

    @Override
    public String c() {
        return this.m;
    }

    public byte a() {
        return this.l;
    }

    public boolean b() {
        return this == d || this == e;
    }

    private static /* synthetic */ cun[] d() {
        return new cun[]{a, b, c, d, e, f, g, h, i};
    }

    static {
        n = cun.d();
        j = azk.a(cun::values);
        k = axe.a(cun::a, cun.values(), axe.a.a);
    }
}

