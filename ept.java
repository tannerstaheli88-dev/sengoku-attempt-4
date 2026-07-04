/*
 * Decompiled with CFR 0.152.
 */
public final class ept
extends Enum<ept> {
    public static final /* enum */ ept a = new ept();
    public static final /* enum */ ept b = new ept();
    public static final /* enum */ ept c = new ept();
    private static final /* synthetic */ ept[] d;

    public static ept[] values() {
        return (ept[])d.clone();
    }

    public static ept valueOf(String $$0) {
        return Enum.valueOf(ept.class, $$0);
    }

    private static /* synthetic */ ept[] a() {
        return new ept[]{a, b, c};
    }

    static {
        d = ept.a();
    }
}

