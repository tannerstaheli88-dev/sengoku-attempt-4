/*
 * Decompiled with CFR 0.152.
 */
public final class dum
extends Enum<dum>
implements azk {
    public static final /* enum */ dum a = new dum("save");
    public static final /* enum */ dum b = new dum("load");
    public static final /* enum */ dum c = new dum("corner");
    public static final /* enum */ dum d = new dum("data");
    private final String e;
    private final wz f;
    private static final /* synthetic */ dum[] g;

    public static dum[] values() {
        return (dum[])g.clone();
    }

    public static dum valueOf(String $$0) {
        return Enum.valueOf(dum.class, $$0);
    }

    private dum(String $$0) {
        this.e = $$0;
        this.f = wz.c("structure_block.mode_info." + $$0);
    }

    @Override
    public String c() {
        return this.e;
    }

    public wz a() {
        return this.f;
    }

    private static /* synthetic */ dum[] b() {
        return new dum[]{a, b, c, d};
    }

    static {
        g = dum.b();
    }
}

