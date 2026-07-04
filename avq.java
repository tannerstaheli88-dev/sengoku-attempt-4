/*
 * Decompiled with CFR 0.152.
 */
public final class avq
extends Enum<avq> {
    public static final /* enum */ avq a = new avq("master");
    public static final /* enum */ avq b = new avq("music");
    public static final /* enum */ avq c = new avq("record");
    public static final /* enum */ avq d = new avq("weather");
    public static final /* enum */ avq e = new avq("block");
    public static final /* enum */ avq f = new avq("hostile");
    public static final /* enum */ avq g = new avq("neutral");
    public static final /* enum */ avq h = new avq("player");
    public static final /* enum */ avq i = new avq("ambient");
    public static final /* enum */ avq j = new avq("voice");
    private final String k;
    private static final /* synthetic */ avq[] l;

    public static avq[] values() {
        return (avq[])l.clone();
    }

    public static avq valueOf(String $$0) {
        return Enum.valueOf(avq.class, $$0);
    }

    private avq(String $$0) {
        this.k = $$0;
    }

    public String a() {
        return this.k;
    }

    private static /* synthetic */ avq[] b() {
        return new avq[]{a, b, c, d, e, f, g, h, i, j};
    }

    static {
        l = avq.b();
    }
}

