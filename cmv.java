/*
 * Decompiled with CFR 0.152.
 */
import java.util.function.IntFunction;

public final class cmv
extends Enum<cmv>
implements ayr {
    public static final /* enum */ cmv a = new cmv(0, "options.chat.visibility.full");
    public static final /* enum */ cmv b = new cmv(1, "options.chat.visibility.system");
    public static final /* enum */ cmv c = new cmv(2, "options.chat.visibility.hidden");
    private static final IntFunction<cmv> d;
    private final int e;
    private final String f;
    private static final /* synthetic */ cmv[] g;

    public static cmv[] values() {
        return (cmv[])g.clone();
    }

    public static cmv valueOf(String $$0) {
        return Enum.valueOf(cmv.class, $$0);
    }

    private cmv(int $$0, String $$1) {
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

    public static cmv a(int $$0) {
        return d.apply($$0);
    }

    private static /* synthetic */ cmv[] c() {
        return new cmv[]{a, b, c};
    }

    static {
        g = cmv.c();
        d = axe.a(cmv::a, cmv.values(), axe.a.b);
    }
}

