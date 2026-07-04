/*
 * Decompiled with CFR 0.152.
 */
public final class bqt
extends Enum<bqt> {
    public static final /* enum */ bqt a = new bqt();
    public static final /* enum */ bqt b = new bqt();
    public static final /* enum */ bqt c = new bqt();
    public static final /* enum */ bqt d = new bqt();
    public static final /* enum */ bqt e = new bqt();
    public static final /* enum */ bqt f = new bqt();
    private static final /* synthetic */ bqt[] g;

    public static bqt[] values() {
        return (bqt[])g.clone();
    }

    public static bqt valueOf(String $$0) {
        return Enum.valueOf(bqt.class, $$0);
    }

    public boolean a() {
        return this.b().a();
    }

    public static bqt a(boolean $$0) {
        return $$0 ? a : b;
    }

    public bqr b() {
        return switch (this.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> bqr.a;
            case 1 -> bqr.c;
            case 2 -> bqr.d;
            case 3, 4 -> bqr.e;
            case 5 -> bqr.f;
        };
    }

    private static /* synthetic */ bqt[] c() {
        return new bqt[]{a, b, c, d, e, f};
    }

    static {
        g = bqt.c();
    }
}

