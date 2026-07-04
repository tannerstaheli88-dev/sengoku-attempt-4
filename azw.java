/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.DSL$TypeReference
 *  com.mojang.datafixers.DataFixer
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.Dynamic
 *  com.mojang.serialization.DynamicOps
 */
import com.mojang.datafixers.DSL;
import com.mojang.datafixers.DataFixer;
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import java.util.Set;

public final class azw
extends Enum<azw> {
    public static final /* enum */ azw a = new azw(bgr.a);
    public static final /* enum */ azw b = new azw(bgr.b);
    public static final /* enum */ azw c = new azw(bgr.c);
    public static final /* enum */ azw d = new azw(bgr.d);
    public static final /* enum */ azw e = new azw(bgr.e);
    public static final /* enum */ azw f = new azw(bgr.f);
    public static final /* enum */ azw g = new azw(bgr.g);
    public static final /* enum */ azw h = new azw(bgr.h);
    public static final /* enum */ azw i = new azw(bgr.i);
    public static final /* enum */ azw j = new azw(bgr.j);
    public static final /* enum */ azw k = new azw(bgr.k);
    public static final /* enum */ azw l = new azw(bgr.l);
    public static final /* enum */ azw m = new azw(bgr.m);
    public static final /* enum */ azw n = new azw(bgr.o);
    public static final /* enum */ azw o = new azw(bgr.n);
    public static final /* enum */ azw p = new azw(bgr.p);
    public static final /* enum */ azw q = new azw(bgr.q);
    public static final /* enum */ azw r = new azw(bgr.M);
    public static final /* enum */ azw s = new azw(bgr.r);
    public static final Set<DSL.TypeReference> t;
    private final DSL.TypeReference u;
    private static final /* synthetic */ azw[] v;

    public static azw[] values() {
        return (azw[])v.clone();
    }

    public static azw valueOf(String $$0) {
        return Enum.valueOf(azw.class, $$0);
    }

    private azw(DSL.TypeReference $$0) {
        this.u = $$0;
    }

    static int a() {
        return ab.b().d().c();
    }

    public <A> Codec<A> a(final Codec<A> $$0, final DataFixer $$1, final int $$2) {
        return new Codec<A>(){

            public <T> DataResult<T> encode(A $$02, DynamicOps<T> $$12, T $$22) {
                return $$0.encode($$02, $$12, $$22).flatMap($$1 -> $$12.mergeToMap($$1, $$12.createString("DataVersion"), $$12.createInt(azw.a())));
            }

            public <T> DataResult<Pair<A, T>> decode(DynamicOps<T> $$02, T $$12) {
                int $$22 = $$02.get($$12, "DataVersion").flatMap(arg_0 -> $$02.getNumberValue(arg_0)).map(Number::intValue).result().orElse($$2);
                Dynamic $$3 = new Dynamic($$02, $$02.remove($$12, "DataVersion"));
                Dynamic $$4 = azw.this.a($$1, $$3, $$22);
                return $$0.decode($$4);
            }
        };
    }

    public <T> Dynamic<T> a(DataFixer $$0, Dynamic<T> $$1, int $$2, int $$3) {
        return $$0.update(this.u, $$1, $$2, $$3);
    }

    public <T> Dynamic<T> a(DataFixer $$0, Dynamic<T> $$1, int $$2) {
        return this.a($$0, $$1, $$2, azw.a());
    }

    public ub a(DataFixer $$0, ub $$1, int $$2, int $$3) {
        return (ub)this.a($$0, new Dynamic((DynamicOps)up.a, (Object)$$1), $$2, $$3).getValue();
    }

    public ub a(DataFixer $$0, ub $$1, int $$2) {
        return this.a($$0, $$1, $$2, azw.a());
    }

    private static /* synthetic */ azw[] b() {
        return new azw[]{a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s};
    }

    static {
        v = azw.b();
        t = Set.of(azw.a.u);
    }
}

