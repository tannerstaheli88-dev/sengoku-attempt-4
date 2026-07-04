/*
 * Decompiled with CFR 0.152.
 */
public final class dun
extends Enum<dun>
implements azk {
    public static final /* enum */ dun a = new dun("none", true);
    public static final /* enum */ dun b = new dun("unstable", false);
    public static final /* enum */ dun c = new dun("partial", true);
    public static final /* enum */ dun d = new dun("full", true);
    private final String e;
    private final boolean f;
    private static final /* synthetic */ dun[] g;

    public static dun[] values() {
        return (dun[])g.clone();
    }

    public static dun valueOf(String $$0) {
        return Enum.valueOf(dun.class, $$0);
    }

    private dun(String $$0, boolean $$1) {
        this.e = $$0;
        this.f = $$1;
    }

    @Override
    public String c() {
        return this.e;
    }

    public boolean a() {
        return this.f;
    }

    private static /* synthetic */ dun[] b() {
        return new dun[]{a, b, c, d};
    }

    static {
        g = dun.b();
    }
}

