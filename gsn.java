/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.joml.Quaternionf
 */
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;
import org.joml.Quaternionf;

public final class gsn
extends Enum<gsn>
implements gsv {
    public static final /* enum */ gsn a = new gsn(0, 0);
    public static final /* enum */ gsn b = new gsn(0, 90);
    public static final /* enum */ gsn c = new gsn(0, 180);
    public static final /* enum */ gsn d = new gsn(0, 270);
    public static final /* enum */ gsn e = new gsn(90, 0);
    public static final /* enum */ gsn f = new gsn(90, 90);
    public static final /* enum */ gsn g = new gsn(90, 180);
    public static final /* enum */ gsn h = new gsn(90, 270);
    public static final /* enum */ gsn i = new gsn(180, 0);
    public static final /* enum */ gsn j = new gsn(180, 90);
    public static final /* enum */ gsn k = new gsn(180, 180);
    public static final /* enum */ gsn l = new gsn(180, 270);
    public static final /* enum */ gsn m = new gsn(270, 0);
    public static final /* enum */ gsn n = new gsn(270, 90);
    public static final /* enum */ gsn o = new gsn(270, 180);
    public static final /* enum */ gsn p = new gsn(270, 270);
    private static final int q = 360;
    private static final Map<Integer, gsn> r;
    private final j s;
    private final h t;
    private final int u;
    private static final /* synthetic */ gsn[] v;

    public static gsn[] values() {
        return (gsn[])v.clone();
    }

    public static gsn valueOf(String $$0) {
        return Enum.valueOf(gsn.class, $$0);
    }

    private static int b(int $$0, int $$1) {
        return $$0 * 360 + $$1;
    }

    private gsn(int $$0, int $$1) {
        this.u = gsn.b($$0, $$1);
        Quaternionf $$2 = new Quaternionf().rotateYXZ((float)(-$$1) * ((float)Math.PI / 180), (float)(-$$0) * ((float)Math.PI / 180), 0.0f);
        h $$3 = h.a;
        for (int $$4 = 0; $$4 < $$1; $$4 += 90) {
            $$3 = $$3.a(h.u);
        }
        for (int $$5 = 0; $$5 < $$0; $$5 += 90) {
            $$3 = $$3.a(h.s);
        }
        this.s = new j(null, $$2, null, null);
        this.t = $$3;
    }

    @Override
    public j b() {
        return this.s;
    }

    public static gsn a(int $$0, int $$1) {
        return r.get(gsn.b(ayo.b($$0, 360), ayo.b($$1, 360)));
    }

    public h a() {
        return this.t;
    }

    private static /* synthetic */ gsn[] d() {
        return new gsn[]{a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p};
    }

    static {
        v = gsn.d();
        r = Arrays.stream(gsn.values()).collect(Collectors.toMap($$0 -> $$0.u, $$0 -> $$0));
    }
}

