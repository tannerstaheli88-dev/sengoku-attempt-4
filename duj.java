/*
 * Decompiled with CFR 0.152.
 */
public final class duj
extends Enum<duj>
implements azk {
    public static final /* enum */ duj a = new duj("inactive");
    public static final /* enum */ duj b = new duj("active");
    public static final /* enum */ duj c = new duj("cooldown");
    private final String d;
    private static final /* synthetic */ duj[] e;

    public static duj[] values() {
        return (duj[])e.clone();
    }

    public static duj valueOf(String $$0) {
        return Enum.valueOf(duj.class, $$0);
    }

    private duj(String $$0) {
        this.d = $$0;
    }

    public String toString() {
        return this.d;
    }

    @Override
    public String c() {
        return this.d;
    }

    private static /* synthetic */ duj[] a() {
        return new duj[]{a, b, c};
    }

    static {
        e = duj.a();
    }
}

