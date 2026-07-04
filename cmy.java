/*
 * Decompiled with CFR 0.152.
 */
public final class cmy
extends Enum<cmy> {
    public static final /* enum */ cmy a = new cmy(0, "cape");
    public static final /* enum */ cmy b = new cmy(1, "jacket");
    public static final /* enum */ cmy c = new cmy(2, "left_sleeve");
    public static final /* enum */ cmy d = new cmy(3, "right_sleeve");
    public static final /* enum */ cmy e = new cmy(4, "left_pants_leg");
    public static final /* enum */ cmy f = new cmy(5, "right_pants_leg");
    public static final /* enum */ cmy g = new cmy(6, "hat");
    private final int h;
    private final int i;
    private final String j;
    private final wz k;
    private static final /* synthetic */ cmy[] l;

    public static cmy[] values() {
        return (cmy[])l.clone();
    }

    public static cmy valueOf(String $$0) {
        return Enum.valueOf(cmy.class, $$0);
    }

    private cmy(int $$0, String $$1) {
        this.h = $$0;
        this.i = 1 << $$0;
        this.j = $$1;
        this.k = wz.c("options.modelPart." + $$1);
    }

    public int a() {
        return this.i;
    }

    public int b() {
        return this.h;
    }

    public String c() {
        return this.j;
    }

    public wz d() {
        return this.k;
    }

    private static /* synthetic */ cmy[] e() {
        return new cmy[]{a, b, c, d, e, f, g};
    }

    static {
        l = cmy.e();
    }
}

