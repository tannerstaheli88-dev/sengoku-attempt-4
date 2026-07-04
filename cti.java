/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 *  javax.annotation.Nullable
 *  org.jetbrains.annotations.Contract
 */
import io.netty.buffer.ByteBuf;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.Arrays;
import java.util.function.IntFunction;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import org.jetbrains.annotations.Contract;

public final class cti
extends Enum<cti>
implements azk {
    public static final /* enum */ cti a = new cti(0, "white", 0xF9FFFE, epi.i, 0xF0F0F0, 0xFFFFFF);
    public static final /* enum */ cti b = new cti(1, "orange", 16351261, epi.p, 15435844, 16738335);
    public static final /* enum */ cti c = new cti(2, "magenta", 13061821, epi.q, 12801229, 0xFF00FF);
    public static final /* enum */ cti d = new cti(3, "light_blue", 3847130, epi.r, 6719955, 10141901);
    public static final /* enum */ cti e = new cti(4, "yellow", 16701501, epi.s, 14602026, 0xFFFF00);
    public static final /* enum */ cti f = new cti(5, "lime", 8439583, epi.t, 4312372, 0xBFFF00);
    public static final /* enum */ cti g = new cti(6, "pink", 15961002, epi.u, 14188952, 16738740);
    public static final /* enum */ cti h = new cti(7, "gray", 4673362, epi.v, 0x434343, 0x808080);
    public static final /* enum */ cti i = new cti(8, "light_gray", 0x9D9D97, epi.w, 0xABABAB, 0xD3D3D3);
    public static final /* enum */ cti j = new cti(9, "cyan", 1481884, epi.x, 2651799, 65535);
    public static final /* enum */ cti k = new cti(10, "purple", 8991416, epi.y, 8073150, 10494192);
    public static final /* enum */ cti l = new cti(11, "blue", 3949738, epi.z, 2437522, 255);
    public static final /* enum */ cti m = new cti(12, "brown", 8606770, epi.A, 5320730, 9127187);
    public static final /* enum */ cti n = new cti(13, "green", 6192150, epi.B, 3887386, 65280);
    public static final /* enum */ cti o = new cti(14, "red", 11546150, epi.C, 11743532, 0xFF0000);
    public static final /* enum */ cti p = new cti(15, "black", 0x1D1D21, epi.D, 0x1E1B1B, 0);
    private static final IntFunction<cti> s;
    private static final Int2ObjectOpenHashMap<cti> t;
    public static final azk.a<cti> q;
    public static final yx<ByteBuf, cti> r;
    private final int u;
    private final String v;
    private final epi w;
    private final int x;
    private final int y;
    private final int z;
    private static final /* synthetic */ cti[] A;

    public static cti[] values() {
        return (cti[])A.clone();
    }

    public static cti valueOf(String $$0) {
        return Enum.valueOf(cti.class, $$0);
    }

    private cti(int $$0, String $$1, int $$2, epi $$3, int $$4, int $$5) {
        this.u = $$0;
        this.v = $$1;
        this.w = $$3;
        this.z = $$5;
        this.x = axy.b.e($$2);
        this.y = $$4;
    }

    public int a() {
        return this.u;
    }

    public String b() {
        return this.v;
    }

    public int d() {
        return this.x;
    }

    public epi e() {
        return this.w;
    }

    public int f() {
        return this.y;
    }

    public int g() {
        return this.z;
    }

    public static cti a(int $$0) {
        return s.apply($$0);
    }

    @Nullable
    @Contract(value="_,!null->!null;_,null->_")
    public static cti a(String $$0, @Nullable cti $$1) {
        cti $$2 = q.a($$0);
        return $$2 != null ? $$2 : $$1;
    }

    @Nullable
    public static cti b(int $$0) {
        return (cti)t.get($$0);
    }

    public String toString() {
        return this.v;
    }

    @Override
    public String c() {
        return this.v;
    }

    private static /* synthetic */ cti[] h() {
        return new cti[]{a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p};
    }

    static {
        A = cti.h();
        s = axe.a(cti::a, cti.values(), axe.a.a);
        t = new Int2ObjectOpenHashMap(Arrays.stream(cti.values()).collect(Collectors.toMap($$0 -> $$0.y, $$0 -> $$0)));
        q = azk.a(cti::values);
        r = yv.a(s, cti::a);
    }
}

