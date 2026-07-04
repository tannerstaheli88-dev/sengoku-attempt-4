/*
 * Decompiled with CFR 0.152.
 */
public final class dus
extends Enum<dus> {
    public static final /* enum */ dus a = new dus(4259712);
    public static final /* enum */ dus b = new dus(0xFF3030);
    public static final /* enum */ dus c = new dus(2138367);
    private final int d;
    private static final /* synthetic */ dus[] e;

    public static dus[] values() {
        return (dus[])e.clone();
    }

    public static dus valueOf(String $$0) {
        return Enum.valueOf(dus.class, $$0);
    }

    private dus(int $$0) {
        this.d = $$0;
    }

    public int a() {
        return this.d;
    }

    private static /* synthetic */ dus[] b() {
        return new dus[]{a, b, c};
    }

    static {
        e = dus.b();
    }
}

