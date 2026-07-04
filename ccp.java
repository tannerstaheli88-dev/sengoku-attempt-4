/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 */
import com.mojang.serialization.Codec;

public final class ccp
extends Enum<ccp>
implements azk {
    public static final /* enum */ ccp a = new ccp("major_negative", -5, 100, 10, 10);
    public static final /* enum */ ccp b = new ccp("minor_negative", -1, 200, 20, 20);
    public static final /* enum */ ccp c = new ccp("minor_positive", 1, 25, 1, 5);
    public static final /* enum */ ccp d = new ccp("major_positive", 5, 20, 0, 20);
    public static final /* enum */ ccp e = new ccp("trading", 1, 25, 2, 20);
    public static final int f = 25;
    public static final int g = 20;
    public static final int h = 2;
    public final String i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public static final Codec<ccp> n;
    private static final /* synthetic */ ccp[] o;

    public static ccp[] values() {
        return (ccp[])o.clone();
    }

    public static ccp valueOf(String $$0) {
        return Enum.valueOf(ccp.class, $$0);
    }

    private ccp(String $$0, int $$1, int $$2, int $$3, int $$4) {
        this.i = $$0;
        this.j = $$1;
        this.k = $$2;
        this.l = $$3;
        this.m = $$4;
    }

    @Override
    public String c() {
        return this.i;
    }

    private static /* synthetic */ ccp[] a() {
        return new ccp[]{a, b, c, d, e};
    }

    static {
        o = ccp.a();
        n = azk.a(ccp::values);
    }
}

