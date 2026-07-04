/*
 * Decompiled with CFR 0.152.
 */
public final class dtq
extends Enum<dtq>
implements azk {
    public static final /* enum */ dtq a = new dtq("floor");
    public static final /* enum */ dtq b = new dtq("ceiling");
    public static final /* enum */ dtq c = new dtq("single_wall");
    public static final /* enum */ dtq d = new dtq("double_wall");
    private final String e;
    private static final /* synthetic */ dtq[] f;

    public static dtq[] values() {
        return (dtq[])f.clone();
    }

    public static dtq valueOf(String $$0) {
        return Enum.valueOf(dtq.class, $$0);
    }

    private dtq(String $$0) {
        this.e = $$0;
    }

    @Override
    public String c() {
        return this.e;
    }

    private static /* synthetic */ dtq[] a() {
        return new dtq[]{a, b, c, d};
    }

    static {
        f = dtq.a();
    }
}

