/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.Map;

public final class fgw
extends Enum<fgw> {
    public static final /* enum */ fgw a = new fgw(new cuq(cut.qS));
    public static final /* enum */ fgw b = new fgw(new cuq(dga.cj));
    public static final /* enum */ fgw c = new fgw(new cuq(cut.lH));
    public static final /* enum */ fgw d = new fgw(new cuq(cut.pe), new cuq(cut.oW));
    public static final /* enum */ fgw e = new fgw(new cuq(cut.qA), new cuq(cut.ou));
    public static final /* enum */ fgw f = new fgw(new cuq(cut.qS));
    public static final /* enum */ fgw g = new fgw(new cuq(cut.pX));
    public static final /* enum */ fgw h = new fgw(new cuq(dga.b));
    public static final /* enum */ fgw i = new fgw(new cuq(cut.qA), new cuq(cut.oA));
    public static final /* enum */ fgw j = new fgw(new cuq(cut.qS));
    public static final /* enum */ fgw k = new fgw(new cuq(dga.dI));
    public static final /* enum */ fgw l = new fgw(new cuq(cut.pc), new cuq(cut.pQ));
    public static final /* enum */ fgw m = new fgw(new cuq(cut.qS));
    public static final /* enum */ fgw n = new fgw(new cuq(cut.pX));
    public static final /* enum */ fgw o = new fgw(new cuq(cut.fF));
    public static final /* enum */ fgw p = new fgw(new cuq(cut.pT));
    public static final /* enum */ fgw q = new fgw(new cuq(cut.pX));
    public static final /* enum */ fgw r = new fgw(new cuq(cut.hB));
    public static final List<fgw> s;
    public static final List<fgw> t;
    public static final List<fgw> u;
    public static final List<fgw> v;
    public static final Map<fgw, List<fgw>> w;
    private final List<cuq> x;
    private static final /* synthetic */ fgw[] y;

    public static fgw[] values() {
        return (fgw[])y.clone();
    }

    public static fgw valueOf(String $$0) {
        return Enum.valueOf(fgw.class, $$0);
    }

    private fgw(cuq ... $$0) {
        this.x = ImmutableList.copyOf((Object[])$$0);
    }

    public static List<fgw> a(crj $$0) {
        return switch ($$0) {
            default -> throw new MatchException(null, null);
            case crj.a -> v;
            case crj.b -> u;
            case crj.c -> t;
            case crj.d -> s;
        };
    }

    public List<cuq> a() {
        return this.x;
    }

    private static /* synthetic */ fgw[] b() {
        return new fgw[]{a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r};
    }

    static {
        y = fgw.b();
        s = ImmutableList.of((Object)((Object)m), (Object)((Object)n));
        t = ImmutableList.of((Object)((Object)j), (Object)((Object)k), (Object)((Object)l));
        u = ImmutableList.of((Object)((Object)f), (Object)((Object)g), (Object)((Object)h), (Object)((Object)i));
        v = ImmutableList.of((Object)((Object)a), (Object)((Object)d), (Object)((Object)b), (Object)((Object)e), (Object)((Object)c));
        w = ImmutableMap.of((Object)((Object)a), (Object)ImmutableList.of((Object)((Object)d), (Object)((Object)b), (Object)((Object)e), (Object)((Object)c)), (Object)((Object)f), (Object)ImmutableList.of((Object)((Object)g), (Object)((Object)h), (Object)((Object)i)), (Object)((Object)j), (Object)ImmutableList.of((Object)((Object)k), (Object)((Object)l)), (Object)((Object)m), (Object)ImmutableList.of((Object)((Object)n)));
    }
}

