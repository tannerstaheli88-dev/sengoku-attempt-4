/*
 * Decompiled with CFR 0.152.
 */
import java.util.function.IntFunction;

public final class fgt
extends Enum<fgt>
implements ayr {
    public static final /* enum */ fgt a = new fgt(0, "options.particles.all");
    public static final /* enum */ fgt b = new fgt(1, "options.particles.decreased");
    public static final /* enum */ fgt c = new fgt(2, "options.particles.minimal");
    private static final IntFunction<fgt> d;
    private final int e;
    private final String f;
    private static final /* synthetic */ fgt[] g;

    public static fgt[] values() {
        return (fgt[])g.clone();
    }

    public static fgt valueOf(String $$0) {
        return Enum.valueOf(fgt.class, $$0);
    }

    private fgt(int $$0, String $$1) {
        this.e = $$0;
        this.f = $$1;
    }

    @Override
    public String b() {
        return this.f;
    }

    @Override
    public int a() {
        return this.e;
    }

    public static fgt a(int $$0) {
        return d.apply($$0);
    }

    private static /* synthetic */ fgt[] c() {
        return new fgt[]{a, b, c};
    }

    static {
        g = fgt.c();
        d = axe.a(fgt::a, fgt.values(), axe.a.b);
    }
}

