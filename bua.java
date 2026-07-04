/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.buffer.ByteBuf
 */
import io.netty.buffer.ByteBuf;
import java.util.function.IntFunction;

public final class bua
extends Enum<bua> {
    public static final /* enum */ bua a = new bua(0);
    public static final /* enum */ bua b = new bua(1);
    public static final /* enum */ bua c = new bua(2);
    public static final /* enum */ bua d = new bua(3);
    public static final /* enum */ bua e = new bua(4);
    public static final /* enum */ bua f = new bua(5);
    public static final /* enum */ bua g = new bua(6);
    public static final /* enum */ bua h = new bua(7);
    public static final /* enum */ bua i = new bua(8);
    public static final /* enum */ bua j = new bua(9);
    public static final /* enum */ bua k = new bua(10);
    public static final /* enum */ bua l = new bua(11);
    public static final /* enum */ bua m = new bua(12);
    public static final /* enum */ bua n = new bua(13);
    public static final /* enum */ bua o = new bua(14);
    public static final /* enum */ bua p = new bua(15);
    public static final /* enum */ bua q = new bua(16);
    public static final /* enum */ bua r = new bua(17);
    public static final IntFunction<bua> s;
    public static final yx<ByteBuf, bua> t;
    private final int u;
    private static final /* synthetic */ bua[] v;

    public static bua[] values() {
        return (bua[])v.clone();
    }

    public static bua valueOf(String $$0) {
        return Enum.valueOf(bua.class, $$0);
    }

    private bua(int $$0) {
        this.u = $$0;
    }

    public int a() {
        return this.u;
    }

    private static /* synthetic */ bua[] b() {
        return new bua[]{a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r};
    }

    static {
        v = bua.b();
        s = axe.a(bua::a, bua.values(), axe.a.a);
        t = yv.a(s, bua::a);
    }
}

