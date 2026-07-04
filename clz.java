/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;

public final class clz
extends Enum<clz> {
    public static final /* enum */ clz a = new clz(0, avp.BH, avp.BP);
    public static final /* enum */ clz b = new clz(40, avp.BG, avp.BQ);
    public static final /* enum */ clz c = new clz(80, avp.BI, avp.BQ);
    private static final clz[] d;
    private final int e;
    private final avo f;
    private final avo g;
    private static final /* synthetic */ clz[] h;

    public static clz[] values() {
        return (clz[])h.clone();
    }

    public static clz valueOf(String $$0) {
        return Enum.valueOf(clz.class, $$0);
    }

    private clz(int $$0, avo $$1, avo $$2) {
        this.e = $$0;
        this.f = $$1;
        this.g = $$2;
    }

    public int a() {
        return this.e;
    }

    public avo b() {
        return this.f;
    }

    public avo c() {
        return this.g;
    }

    public static clz a(int $$0) {
        for (clz $$1 : d) {
            if ($$0 < $$1.e) continue;
            return $$1;
        }
        return a;
    }

    public boolean d() {
        return this == c;
    }

    private static /* synthetic */ clz[] e() {
        return new clz[]{a, b, c};
    }

    static {
        h = clz.e();
        d = ad.a(clz.values(), (? super T $$02) -> Arrays.sort($$02, ($$0, $$1) -> Integer.compare($$1.e, $$0.e)));
    }
}

