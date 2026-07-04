/*
 * Decompiled with CFR 0.152.
 */
public final class fav
extends Enum<fav> {
    public static final /* enum */ fav a = new fav(0);
    public static final /* enum */ fav b = new fav(1);
    private final int c;
    private static final /* synthetic */ fav[] d;

    public static fav[] values() {
        return (fav[])d.clone();
    }

    public static fav valueOf(String $$0) {
        return Enum.valueOf(fav.class, $$0);
    }

    private fav(int $$0) {
        this.c = $$0;
    }

    public int a() {
        return this.c;
    }

    private static /* synthetic */ fav[] b() {
        return new fav[]{a, b};
    }

    static {
        d = fav.b();
    }
}

