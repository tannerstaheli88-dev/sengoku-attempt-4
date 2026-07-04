/*
 * Decompiled with CFR 0.152.
 */
public final class aii
extends Enum<aii> {
    public static final /* enum */ aii a = new aii();
    public static final /* enum */ aii b = new aii();
    public static final /* enum */ aii c = new aii();
    private static final int d = 1;
    private static final int e = 2;
    private static final int f = 3;
    private static final /* synthetic */ aii[] g;

    public static aii[] values() {
        return (aii[])g.clone();
    }

    public static aii valueOf(String $$0) {
        return Enum.valueOf(aii.class, $$0);
    }

    public static aii a(int $$0) {
        return switch ($$0) {
            case 1 -> a;
            case 2 -> b;
            case 3 -> c;
            default -> throw new IllegalArgumentException("Unknown connection intent: " + $$0);
        };
    }

    public int a() {
        return switch (this.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> 1;
            case 1 -> 2;
            case 2 -> 3;
        };
    }

    private static /* synthetic */ aii[] b() {
        return new aii[]{a, b, c};
    }

    static {
        g = aii.b();
    }
}

