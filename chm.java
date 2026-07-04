/*
 * Decompiled with CFR 0.152.
 */
import java.util.function.IntFunction;

public final class chm
extends Enum<chm> {
    public static final /* enum */ chm a = new chm(0);
    public static final /* enum */ chm b = new chm(1);
    public static final /* enum */ chm c = new chm(2);
    public static final /* enum */ chm d = new chm(3);
    public static final /* enum */ chm e = new chm(4);
    private static final IntFunction<chm> f;
    private final int g;
    private static final /* synthetic */ chm[] h;

    public static chm[] values() {
        return (chm[])h.clone();
    }

    public static chm valueOf(String $$0) {
        return Enum.valueOf(chm.class, $$0);
    }

    private chm(int $$0) {
        this.g = $$0;
    }

    public int a() {
        return this.g;
    }

    public static chm a(int $$0) {
        return f.apply($$0);
    }

    private static /* synthetic */ chm[] b() {
        return new chm[]{a, b, c, d, e};
    }

    static {
        h = chm.b();
        f = axe.a(chm::a, chm.values(), axe.a.b);
    }
}

