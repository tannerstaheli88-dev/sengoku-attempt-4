/*
 * Decompiled with CFR 0.152.
 */
public final class bqr
extends Enum<bqr> {
    public static final /* enum */ bqr a = new bqr();
    public static final /* enum */ bqr b = new bqr();
    public static final /* enum */ bqr c = new bqr();
    public static final /* enum */ bqr d = new bqr();
    public static final /* enum */ bqr e = new bqr();
    public static final /* enum */ bqr f = new bqr();
    private static final /* synthetic */ bqr[] g;

    public static bqr[] values() {
        return (bqr[])g.clone();
    }

    public static bqr valueOf(String $$0) {
        return Enum.valueOf(bqr.class, $$0);
    }

    public boolean a() {
        return this == a || this == c || this == d || this == b;
    }

    public boolean b() {
        return this == a || this == b;
    }

    public boolean c() {
        return this == a || this == c;
    }

    public static bqr a(boolean $$0) {
        return $$0 ? a : c;
    }

    private static /* synthetic */ bqr[] d() {
        return new bqr[]{a, b, c, d, e, f};
    }

    static {
        g = bqr.d();
    }
}

