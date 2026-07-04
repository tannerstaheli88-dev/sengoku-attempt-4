/*
 * Decompiled with CFR 0.152.
 */
import java.util.function.IntFunction;

public final class fgv
extends Enum<fgv>
implements ayr {
    public static final /* enum */ fgv a = new fgv(0, "options.prioritizeChunkUpdates.none");
    public static final /* enum */ fgv b = new fgv(1, "options.prioritizeChunkUpdates.byPlayer");
    public static final /* enum */ fgv c = new fgv(2, "options.prioritizeChunkUpdates.nearby");
    private static final IntFunction<fgv> d;
    private final int e;
    private final String f;
    private static final /* synthetic */ fgv[] g;

    public static fgv[] values() {
        return (fgv[])g.clone();
    }

    public static fgv valueOf(String $$0) {
        return Enum.valueOf(fgv.class, $$0);
    }

    private fgv(int $$0, String $$1) {
        this.e = $$0;
        this.f = $$1;
    }

    @Override
    public int a() {
        return this.e;
    }

    @Override
    public String b() {
        return this.f;
    }

    public static fgv a(int $$0) {
        return d.apply($$0);
    }

    private static /* synthetic */ fgv[] c() {
        return new fgv[]{a, b, c};
    }

    static {
        g = fgv.c();
        d = axe.a(fgv::a, fgv.values(), axe.a.b);
    }
}

