/*
 * Decompiled with CFR 0.152.
 */
import java.util.function.IntFunction;

public final class fgq
extends Enum<fgq> {
    public static final /* enum */ fgq a = new fgq(0, "options.narrator.off");
    public static final /* enum */ fgq b = new fgq(1, "options.narrator.all");
    public static final /* enum */ fgq c = new fgq(2, "options.narrator.chat");
    public static final /* enum */ fgq d = new fgq(3, "options.narrator.system");
    private static final IntFunction<fgq> e;
    private final int f;
    private final wz g;
    private static final /* synthetic */ fgq[] h;

    public static fgq[] values() {
        return (fgq[])h.clone();
    }

    public static fgq valueOf(String $$0) {
        return Enum.valueOf(fgq.class, $$0);
    }

    private fgq(int $$0, String $$1) {
        this.f = $$0;
        this.g = wz.c($$1);
    }

    public int a() {
        return this.f;
    }

    public wz b() {
        return this.g;
    }

    public static fgq a(int $$0) {
        return e.apply($$0);
    }

    public boolean c() {
        return this == b || this == c;
    }

    public boolean d() {
        return this == b || this == d;
    }

    private static /* synthetic */ fgq[] e() {
        return new fgq[]{a, b, c, d};
    }

    static {
        h = fgq.e();
        e = axe.a(fgq::a, fgq.values(), axe.a.b);
    }
}

