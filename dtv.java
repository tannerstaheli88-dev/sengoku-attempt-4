/*
 * Decompiled with CFR 0.152.
 */
public final class dtv
extends Enum<dtv>
implements azk {
    public static final /* enum */ dtv a = new dtv("compare");
    public static final /* enum */ dtv b = new dtv("subtract");
    private final String c;
    private static final /* synthetic */ dtv[] d;

    public static dtv[] values() {
        return (dtv[])d.clone();
    }

    public static dtv valueOf(String $$0) {
        return Enum.valueOf(dtv.class, $$0);
    }

    private dtv(String $$0) {
        this.c = $$0;
    }

    public String toString() {
        return this.c;
    }

    @Override
    public String c() {
        return this.c;
    }

    private static /* synthetic */ dtv[] a() {
        return new dtv[]{a, b};
    }

    static {
        d = dtv.a();
    }
}

