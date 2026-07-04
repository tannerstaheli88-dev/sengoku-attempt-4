/*
 * Decompiled with CFR 0.152.
 */
public final class dtn
extends Enum<dtn>
implements azk {
    public static final /* enum */ dtn a = new dtn("floor");
    public static final /* enum */ dtn b = new dtn("wall");
    public static final /* enum */ dtn c = new dtn("ceiling");
    private final String d;
    private static final /* synthetic */ dtn[] e;

    public static dtn[] values() {
        return (dtn[])e.clone();
    }

    public static dtn valueOf(String $$0) {
        return Enum.valueOf(dtn.class, $$0);
    }

    private dtn(String $$0) {
        this.d = $$0;
    }

    @Override
    public String c() {
        return this.d;
    }

    private static /* synthetic */ dtn[] a() {
        return new dtn[]{a, b, c};
    }

    static {
        e = dtn.a();
    }
}

