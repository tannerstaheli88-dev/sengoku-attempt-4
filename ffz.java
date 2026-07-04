/*
 * Decompiled with CFR 0.152.
 */
public final class ffz
extends Enum<ffz> {
    public static final /* enum */ ffz a = new ffz(true, false);
    public static final /* enum */ ffz b = new ffz(false, false);
    public static final /* enum */ ffz c = new ffz(false, true);
    private static final ffz[] d;
    private final boolean e;
    private final boolean f;
    private static final /* synthetic */ ffz[] g;

    public static ffz[] values() {
        return (ffz[])g.clone();
    }

    public static ffz valueOf(String $$0) {
        return Enum.valueOf(ffz.class, $$0);
    }

    private ffz(boolean $$0, boolean $$1) {
        this.e = $$0;
        this.f = $$1;
    }

    public boolean a() {
        return this.e;
    }

    public boolean b() {
        return this.f;
    }

    public ffz c() {
        return d[(this.ordinal() + 1) % d.length];
    }

    private static /* synthetic */ ffz[] d() {
        return new ffz[]{a, b, c};
    }

    static {
        g = ffz.d();
        d = ffz.values();
    }
}

