/*
 * Decompiled with CFR 0.152.
 */
import java.util.function.IntFunction;

public final class ffx
extends Enum<ffx>
implements ayr {
    public static final /* enum */ ffx a = new ffx(0, "options.off");
    public static final /* enum */ ffx b = new ffx(1, "options.attack.crosshair");
    public static final /* enum */ ffx c = new ffx(2, "options.attack.hotbar");
    private static final IntFunction<ffx> d;
    private final int e;
    private final String f;
    private static final /* synthetic */ ffx[] g;

    public static ffx[] values() {
        return (ffx[])g.clone();
    }

    public static ffx valueOf(String $$0) {
        return Enum.valueOf(ffx.class, $$0);
    }

    private ffx(int $$0, String $$1) {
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

    public static ffx a(int $$0) {
        return d.apply($$0);
    }

    private static /* synthetic */ ffx[] c() {
        return new ffx[]{a, b, c};
    }

    static {
        g = ffx.c();
        d = axe.a(ffx::a, ffx.values(), axe.a.b);
    }
}

