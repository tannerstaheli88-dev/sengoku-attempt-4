/*
 * Decompiled with CFR 0.152.
 */
public final class dxt
extends Enum<dxt> {
    public static final /* enum */ dxt a = new dxt(false, false);
    public static final /* enum */ dxt b = new dxt(true, false);
    public static final /* enum */ dxt c = new dxt(true, true);
    private final boolean d;
    private final boolean e;
    private static final /* synthetic */ dxt[] f;

    public static dxt[] values() {
        return (dxt[])f.clone();
    }

    public static dxt valueOf(String $$0) {
        return Enum.valueOf(dxt.class, $$0);
    }

    private dxt(boolean $$0, boolean $$1) {
        this.d = $$0;
        this.e = $$1;
    }

    public boolean a() {
        return this.e;
    }

    public boolean b() {
        return this.d;
    }

    public static dxt a(aql $$0) {
        if ($$0.a(aql.d)) {
            return c;
        }
        if ($$0.a(aql.b)) {
            return b;
        }
        return a;
    }

    private static /* synthetic */ dxt[] c() {
        return new dxt[]{a, b, c};
    }

    static {
        f = dxt.c();
    }
}

