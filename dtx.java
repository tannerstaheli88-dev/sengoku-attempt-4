/*
 * Decompiled with CFR 0.152.
 */
public final class dtx
extends Enum<dtx>
implements azk {
    public static final /* enum */ dtx a = new dtx();
    public static final /* enum */ dtx b = new dtx();
    private static final /* synthetic */ dtx[] c;

    public static dtx[] values() {
        return (dtx[])c.clone();
    }

    public static dtx valueOf(String $$0) {
        return Enum.valueOf(dtx.class, $$0);
    }

    public String toString() {
        return this.c();
    }

    @Override
    public String c() {
        return this == a ? "left" : "right";
    }

    private static /* synthetic */ dtx[] a() {
        return new dtx[]{a, b};
    }

    static {
        c = dtx.a();
    }
}

