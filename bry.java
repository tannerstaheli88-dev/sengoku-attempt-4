/*
 * Decompiled with CFR 0.152.
 */
public final class bry
extends Enum<bry> {
    public static final /* enum */ bry a = new bry(n.j);
    public static final /* enum */ bry b = new bry(n.m);
    public static final /* enum */ bry c = new bry(n.j);
    private final n d;
    private static final /* synthetic */ bry[] e;

    public static bry[] values() {
        return (bry[])e.clone();
    }

    public static bry valueOf(String $$0) {
        return Enum.valueOf(bry.class, $$0);
    }

    private bry(n $$0) {
        this.d = $$0;
    }

    public n a() {
        return this.d;
    }

    private static /* synthetic */ bry[] b() {
        return new bry[]{a, b, c};
    }

    static {
        e = bry.b();
    }
}

