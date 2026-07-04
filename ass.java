/*
 * Decompiled with CFR 0.152.
 */
public final class ass
extends Enum<ass> {
    public static final /* enum */ ass a = new ass("assets");
    public static final /* enum */ ass b = new ass("data");
    private final String c;
    private static final /* synthetic */ ass[] d;

    public static ass[] values() {
        return (ass[])d.clone();
    }

    public static ass valueOf(String $$0) {
        return Enum.valueOf(ass.class, $$0);
    }

    private ass(String $$0) {
        this.c = $$0;
    }

    public String a() {
        return this.c;
    }

    private static /* synthetic */ ass[] b() {
        return new ass[]{a, b};
    }

    static {
        d = ass.b();
    }
}

