/*
 * Decompiled with CFR 0.152.
 */
public final class fgl
extends Enum<fgl> {
    public static final /* enum */ fgl a = new fgl();
    public static final /* enum */ fgl b = new fgl();
    public static final /* enum */ fgl c = new fgl();
    public static final /* enum */ fgl d = new fgl();
    private static final /* synthetic */ fgl[] e;

    public static fgl[] values() {
        return (fgl[])e.clone();
    }

    public static fgl valueOf(String $$0) {
        return Enum.valueOf(fgl.class, $$0);
    }

    public boolean a() {
        return this == b;
    }

    public boolean b() {
        return this == c || this == d;
    }

    private static /* synthetic */ fgl[] c() {
        return new fgl[]{a, b, c, d};
    }

    static {
        e = fgl.c();
    }
}

