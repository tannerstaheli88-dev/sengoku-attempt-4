/*
 * Decompiled with CFR 0.152.
 */
public final class dug
extends Enum<dug>
implements azk {
    public static final /* enum */ dug a = new dug("north_south");
    public static final /* enum */ dug b = new dug("east_west");
    public static final /* enum */ dug c = new dug("ascending_east");
    public static final /* enum */ dug d = new dug("ascending_west");
    public static final /* enum */ dug e = new dug("ascending_north");
    public static final /* enum */ dug f = new dug("ascending_south");
    public static final /* enum */ dug g = new dug("south_east");
    public static final /* enum */ dug h = new dug("south_west");
    public static final /* enum */ dug i = new dug("north_west");
    public static final /* enum */ dug j = new dug("north_east");
    private final String k;
    private static final /* synthetic */ dug[] l;

    public static dug[] values() {
        return (dug[])l.clone();
    }

    public static dug valueOf(String $$0) {
        return Enum.valueOf(dug.class, $$0);
    }

    private dug(String $$0) {
        this.k = $$0;
    }

    public String a() {
        return this.k;
    }

    public String toString() {
        return this.k;
    }

    public boolean b() {
        return this == e || this == c || this == f || this == d;
    }

    @Override
    public String c() {
        return this.k;
    }

    private static /* synthetic */ dug[] d() {
        return new dug[]{a, b, c, d, e, f, g, h, i, j};
    }

    static {
        l = dug.d();
    }
}

