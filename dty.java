/*
 * Decompiled with CFR 0.152.
 */
public final class dty
extends Enum<dty>
implements azk {
    public static final /* enum */ dty a = new dty(ji.a);
    public static final /* enum */ dty b = new dty(ji.b);
    private final ji c;
    private static final /* synthetic */ dty[] d;

    public static dty[] values() {
        return (dty[])d.clone();
    }

    public static dty valueOf(String $$0) {
        return Enum.valueOf(dty.class, $$0);
    }

    private dty(ji $$0) {
        this.c = $$0;
    }

    public ji a() {
        return this.c;
    }

    public String toString() {
        return this.c();
    }

    @Override
    public String c() {
        return this == a ? "upper" : "lower";
    }

    public dty b() {
        return this == a ? b : a;
    }

    private static /* synthetic */ dty[] d() {
        return new dty[]{a, b};
    }

    static {
        d = dty.d();
    }
}

