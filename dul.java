/*
 * Decompiled with CFR 0.152.
 */
public final class dul
extends Enum<dul>
implements azk {
    public static final /* enum */ dul a = new dul("straight");
    public static final /* enum */ dul b = new dul("inner_left");
    public static final /* enum */ dul c = new dul("inner_right");
    public static final /* enum */ dul d = new dul("outer_left");
    public static final /* enum */ dul e = new dul("outer_right");
    private final String f;
    private static final /* synthetic */ dul[] g;

    public static dul[] values() {
        return (dul[])g.clone();
    }

    public static dul valueOf(String $$0) {
        return Enum.valueOf(dul.class, $$0);
    }

    private dul(String $$0) {
        this.f = $$0;
    }

    public String toString() {
        return this.f;
    }

    @Override
    public String c() {
        return this.f;
    }

    private static /* synthetic */ dul[] a() {
        return new dul[]{a, b, c, d, e};
    }

    static {
        g = dul.a();
    }
}

