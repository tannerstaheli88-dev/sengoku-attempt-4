/*
 * Decompiled with CFR 0.152.
 */
public final class zh
extends Enum<zh> {
    public static final /* enum */ zh a = new zh("serverbound");
    public static final /* enum */ zh b = new zh("clientbound");
    private final String c;
    private static final /* synthetic */ zh[] d;

    public static zh[] values() {
        return (zh[])d.clone();
    }

    public static zh valueOf(String $$0) {
        return Enum.valueOf(zh.class, $$0);
    }

    private zh(String $$0) {
        this.c = $$0;
    }

    public zh a() {
        return this == b ? a : b;
    }

    public String b() {
        return this.c;
    }

    private static /* synthetic */ zh[] c() {
        return new zh[]{a, b};
    }

    static {
        d = zh.c();
    }
}

