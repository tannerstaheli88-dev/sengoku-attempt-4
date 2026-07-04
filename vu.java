/*
 * Decompiled with CFR 0.152.
 */
public final class vu
extends Enum<vu> {
    public static final /* enum */ vu a = new vu("handshake");
    public static final /* enum */ vu b = new vu("play");
    public static final /* enum */ vu c = new vu("status");
    public static final /* enum */ vu d = new vu("login");
    public static final /* enum */ vu e = new vu("configuration");
    private final String f;
    private static final /* synthetic */ vu[] g;

    public static vu[] values() {
        return (vu[])g.clone();
    }

    public static vu valueOf(String $$0) {
        return Enum.valueOf(vu.class, $$0);
    }

    private vu(String $$0) {
        this.f = $$0;
    }

    public String a() {
        return this.f;
    }

    private static /* synthetic */ vu[] b() {
        return new vu[]{a, b, c, d, e};
    }

    static {
        g = vu.b();
    }
}

