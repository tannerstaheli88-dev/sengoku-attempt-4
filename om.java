/*
 * Decompiled with CFR 0.152.
 */
public final class om
extends Enum<om> {
    public static final /* enum */ om a = new om("building_blocks");
    public static final /* enum */ om b = new om("decorations");
    public static final /* enum */ om c = new om("redstone");
    public static final /* enum */ om d = new om("transportation");
    public static final /* enum */ om e = new om("tools");
    public static final /* enum */ om f = new om("combat");
    public static final /* enum */ om g = new om("food");
    public static final /* enum */ om h = new om("brewing");
    public static final /* enum */ om i = new om("misc");
    private final String j;
    private static final /* synthetic */ om[] k;

    public static om[] values() {
        return (om[])k.clone();
    }

    public static om valueOf(String $$0) {
        return Enum.valueOf(om.class, $$0);
    }

    private om(String $$0) {
        this.j = $$0;
    }

    public String a() {
        return this.j;
    }

    private static /* synthetic */ om[] b() {
        return new om[]{a, b, c, d, e, f, g, h, i};
    }

    static {
        k = om.b();
    }
}

