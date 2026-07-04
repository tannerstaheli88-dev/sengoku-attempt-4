/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  io.netty.buffer.ByteBuf
 */
import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import java.util.function.IntFunction;
import java.util.function.Predicate;

public final class bsz
extends Enum<bsz>
implements azk {
    public static final /* enum */ bsz a = new bsz(0, "any", $$0 -> true);
    public static final /* enum */ bsz b = new bsz(1, "mainhand", bsy.a);
    public static final /* enum */ bsz c = new bsz(2, "offhand", bsy.b);
    public static final /* enum */ bsz d = new bsz(3, "hand", $$0 -> $$0.a() == bsy.a.a);
    public static final /* enum */ bsz e = new bsz(4, "feet", bsy.c);
    public static final /* enum */ bsz f = new bsz(5, "legs", bsy.d);
    public static final /* enum */ bsz g = new bsz(6, "chest", bsy.e);
    public static final /* enum */ bsz h = new bsz(7, "head", bsy.f);
    public static final /* enum */ bsz i = new bsz(8, "armor", bsy::f);
    public static final /* enum */ bsz j = new bsz(9, "body", bsy.g);
    public static final IntFunction<bsz> k;
    public static final Codec<bsz> l;
    public static final yx<ByteBuf, bsz> m;
    private final int n;
    private final String o;
    private final Predicate<bsy> p;
    private static final /* synthetic */ bsz[] q;

    public static bsz[] values() {
        return (bsz[])q.clone();
    }

    public static bsz valueOf(String $$0) {
        return Enum.valueOf(bsz.class, $$0);
    }

    private bsz(int $$0, String $$1, Predicate<bsy> $$2) {
        this.n = $$0;
        this.o = $$1;
        this.p = $$2;
    }

    private bsz(int $$0, String $$12, bsy $$2) {
        this($$0, $$12, (bsy $$1) -> $$1 == $$2);
    }

    public static bsz a(bsy $$0) {
        return switch ($$0) {
            default -> throw new MatchException(null, null);
            case bsy.a -> b;
            case bsy.b -> c;
            case bsy.c -> e;
            case bsy.d -> f;
            case bsy.e -> g;
            case bsy.f -> h;
            case bsy.g -> j;
        };
    }

    @Override
    public String c() {
        return this.o;
    }

    public boolean b(bsy $$0) {
        return this.p.test($$0);
    }

    private static /* synthetic */ bsz[] a() {
        return new bsz[]{a, b, c, d, e, f, g, h, i, j};
    }

    static {
        q = bsz.a();
        k = axe.a($$0 -> $$0.n, bsz.values(), axe.a.a);
        l = azk.a(bsz::values);
        m = yv.a(k, (T $$0) -> $$0.n);
    }
}

