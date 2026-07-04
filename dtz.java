/*
 * Decompiled with CFR 0.152.
 */
public final class dtz
extends Enum<dtz>
implements azk {
    public static final /* enum */ dtz a = new dtz("tip_merge");
    public static final /* enum */ dtz b = new dtz("tip");
    public static final /* enum */ dtz c = new dtz("frustum");
    public static final /* enum */ dtz d = new dtz("middle");
    public static final /* enum */ dtz e = new dtz("base");
    private final String f;
    private static final /* synthetic */ dtz[] g;

    public static dtz[] values() {
        return (dtz[])g.clone();
    }

    public static dtz valueOf(String $$0) {
        return Enum.valueOf(dtz.class, $$0);
    }

    private dtz(String $$0) {
        this.f = $$0;
    }

    public String toString() {
        return this.f;
    }

    @Override
    public String c() {
        return this.f;
    }

    private static /* synthetic */ dtz[] a() {
        return new dtz[]{a, b, c, d, e};
    }

    static {
        g = dtz.a();
    }
}

