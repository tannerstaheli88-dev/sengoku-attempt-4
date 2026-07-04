/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.IntComparator
 */
import it.unimi.dsi.fastutil.ints.IntComparator;

public final class fmq
extends Enum<fmq> {
    public static final /* enum */ fmq a = new fmq();
    public static final /* enum */ fmq b = new fmq();
    public static final /* enum */ fmq c = new fmq();
    public static final /* enum */ fmq d = new fmq();
    private final IntComparator e = ($$0, $$1) -> $$0 == $$1 ? 0 : (this.b($$0, $$1) ? -1 : 1);
    private static final /* synthetic */ fmq[] f;

    public static fmq[] values() {
        return (fmq[])f.clone();
    }

    public static fmq valueOf(String $$0) {
        return Enum.valueOf(fmq.class, $$0);
    }

    public fmp a() {
        return switch (this.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0, 1 -> fmp.b;
            case 2, 3 -> fmp.a;
        };
    }

    public fmq b() {
        return switch (this.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> b;
            case 1 -> a;
            case 2 -> d;
            case 3 -> c;
        };
    }

    public boolean c() {
        return switch (this.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0, 2 -> false;
            case 1, 3 -> true;
        };
    }

    public boolean a(int $$0, int $$1) {
        if (this.c()) {
            return $$0 > $$1;
        }
        return $$1 > $$0;
    }

    public boolean b(int $$0, int $$1) {
        if (this.c()) {
            return $$0 < $$1;
        }
        return $$1 < $$0;
    }

    public IntComparator d() {
        return this.e;
    }

    private static /* synthetic */ fmq[] e() {
        return new fmq[]{a, b, c, d};
    }

    static {
        f = fmq.e();
    }
}

