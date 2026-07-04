/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.function.IntFunction;
import javax.annotation.Nullable;

public final class exx
extends Enum<exx>
implements azk {
    public static final /* enum */ exx a = new exx(0, "list");
    public static final /* enum */ exx b = new exx(1, "sidebar");
    public static final /* enum */ exx c = new exx(2, "below_name");
    public static final /* enum */ exx d = new exx(3, "sidebar.team.black");
    public static final /* enum */ exx e = new exx(4, "sidebar.team.dark_blue");
    public static final /* enum */ exx f = new exx(5, "sidebar.team.dark_green");
    public static final /* enum */ exx g = new exx(6, "sidebar.team.dark_aqua");
    public static final /* enum */ exx h = new exx(7, "sidebar.team.dark_red");
    public static final /* enum */ exx i = new exx(8, "sidebar.team.dark_purple");
    public static final /* enum */ exx j = new exx(9, "sidebar.team.gold");
    public static final /* enum */ exx k = new exx(10, "sidebar.team.gray");
    public static final /* enum */ exx l = new exx(11, "sidebar.team.dark_gray");
    public static final /* enum */ exx m = new exx(12, "sidebar.team.blue");
    public static final /* enum */ exx n = new exx(13, "sidebar.team.green");
    public static final /* enum */ exx o = new exx(14, "sidebar.team.aqua");
    public static final /* enum */ exx p = new exx(15, "sidebar.team.red");
    public static final /* enum */ exx q = new exx(16, "sidebar.team.light_purple");
    public static final /* enum */ exx r = new exx(17, "sidebar.team.yellow");
    public static final /* enum */ exx s = new exx(18, "sidebar.team.white");
    public static final azk.a<exx> t;
    public static final IntFunction<exx> u;
    private final int v;
    private final String w;
    private static final /* synthetic */ exx[] x;

    public static exx[] values() {
        return (exx[])x.clone();
    }

    public static exx valueOf(String $$0) {
        return Enum.valueOf(exx.class, $$0);
    }

    private exx(int $$0, String $$1) {
        this.v = $$0;
        this.w = $$1;
    }

    public int a() {
        return this.v;
    }

    @Override
    public String c() {
        return this.w;
    }

    @Nullable
    public static exx a(n $$0) {
        return switch ($$0) {
            default -> throw new MatchException(null, null);
            case n.a -> d;
            case n.b -> e;
            case n.c -> f;
            case n.d -> g;
            case n.e -> h;
            case n.f -> i;
            case n.g -> j;
            case n.h -> k;
            case n.i -> l;
            case n.j -> m;
            case n.k -> n;
            case n.l -> o;
            case n.m -> p;
            case n.n -> q;
            case n.o -> r;
            case n.p -> s;
            case n.r, n.u, n.t, n.v, n.q, n.s -> null;
        };
    }

    private static /* synthetic */ exx[] b() {
        return new exx[]{a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s};
    }

    static {
        x = exx.b();
        t = azk.a(exx::values);
        u = axe.a(exx::a, exx.values(), axe.a.a);
    }
}

