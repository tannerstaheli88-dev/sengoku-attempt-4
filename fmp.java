/*
 * Decompiled with CFR 0.152.
 */
public final class fmp
extends Enum<fmp> {
    public static final /* enum */ fmp a = new fmp();
    public static final /* enum */ fmp b = new fmp();
    private static final /* synthetic */ fmp[] c;

    public static fmp[] values() {
        return (fmp[])c.clone();
    }

    public static fmp valueOf(String $$0) {
        return Enum.valueOf(fmp.class, $$0);
    }

    public fmp a() {
        return switch (this.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> b;
            case 1 -> a;
        };
    }

    public fmq b() {
        return switch (this.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> fmq.d;
            case 1 -> fmq.b;
        };
    }

    public fmq c() {
        return switch (this.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> fmq.c;
            case 1 -> fmq.a;
        };
    }

    public fmq a(boolean $$0) {
        return $$0 ? this.b() : this.c();
    }

    private static /* synthetic */ fmp[] d() {
        return new fmp[]{a, b};
    }

    static {
        c = fmp.d();
    }
}

