/*
 * Decompiled with CFR 0.152.
 */
import java.util.function.IntFunction;

public final class fgh
extends Enum<fgh>
implements ayr {
    public static final /* enum */ fgh a = new fgh(0, "options.graphics.fast");
    public static final /* enum */ fgh b = new fgh(1, "options.graphics.fancy");
    public static final /* enum */ fgh c = new fgh(2, "options.graphics.fabulous");
    private static final IntFunction<fgh> d;
    private final int e;
    private final String f;
    private static final /* synthetic */ fgh[] g;

    public static fgh[] values() {
        return (fgh[])g.clone();
    }

    public static fgh valueOf(String $$0) {
        return Enum.valueOf(fgh.class, $$0);
    }

    private fgh(int $$0, String $$1) {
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

    public String toString() {
        return switch (this.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> "fast";
            case 1 -> "fancy";
            case 2 -> "fabulous";
        };
    }

    public static fgh a(int $$0) {
        return d.apply($$0);
    }

    private static /* synthetic */ fgh[] c() {
        return new fgh[]{a, b, c};
    }

    static {
        g = fgh.c();
        d = axe.a(fgh::a, fgh.values(), axe.a.b);
    }
}

