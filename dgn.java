/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.mojang.serialization.MapCodec
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMaps
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 */
import com.google.common.collect.ImmutableList;
import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMaps;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import java.util.List;
import java.util.function.ToIntFunction;

public class dgn
extends deq
implements dna {
    public static final MapCodec<dgn> c = dgn.b(dgn::new);
    public static final int d = 1;
    public static final int e = 4;
    public static final duc f = dts.az;
    public static final dtt g = deq.b;
    public static final dtt h = dts.C;
    public static final ToIntFunction<dtc> i = $$0 -> $$0.c(g) != false ? 3 * $$0.c(f) : 0;
    private static final Int2ObjectMap<List<exc>> j = ad.a(() -> {
        Int2ObjectOpenHashMap $$0 = new Int2ObjectOpenHashMap();
        $$0.defaultReturnValue((Object)ImmutableList.of());
        $$0.put(1, (Object)ImmutableList.of((Object)new exc(0.5, 0.5, 0.5)));
        $$0.put(2, (Object)ImmutableList.of((Object)new exc(0.375, 0.44, 0.5), (Object)new exc(0.625, 0.5, 0.44)));
        $$0.put(3, (Object)ImmutableList.of((Object)new exc(0.5, 0.313, 0.625), (Object)new exc(0.375, 0.44, 0.5), (Object)new exc(0.56, 0.5, 0.44)));
        $$0.put(4, (Object)ImmutableList.of((Object)new exc(0.44, 0.313, 0.56), (Object)new exc(0.625, 0.44, 0.56), (Object)new exc(0.375, 0.44, 0.375), (Object)new exc(0.56, 0.5, 0.375)));
        return Int2ObjectMaps.unmodifiable((Int2ObjectMap)$$0);
    });
    private static final exv k = dfy.a(7.0, 0.0, 7.0, 9.0, 6.0, 9.0);
    private static final exv l = dfy.a(5.0, 0.0, 6.0, 11.0, 6.0, 9.0);
    private static final exv m = dfy.a(5.0, 0.0, 6.0, 10.0, 6.0, 11.0);
    private static final exv n = dfy.a(5.0, 0.0, 5.0, 11.0, 6.0, 10.0);

    public MapCodec<dgn> a() {
        return c;
    }

    public dgn(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)((dtc)((dtc)this.E.b()).a(f, 1)).a(g, false)).a(h, false));
    }

    @Override
    protected bqt a(cuq $$0, dtc $$1, dcw $$2, jd $$3, cmx $$4, bqq $$5, ewy $$6) {
        if ($$0.e() && $$4.fZ().e && $$1.c(g).booleanValue()) {
            dgn.a($$4, $$1, (dcx)$$2, $$3);
            return bqt.a($$2.B);
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5, $$6);
    }

    @Override
    protected boolean a(dtc $$0, cyd $$1) {
        if (!$$1.h() && $$1.n().g() == this.r() && $$0.c(f) < 4) {
            return true;
        }
        return super.a($$0, $$1);
    }

    @Override
    public dtc a(cyd $$0) {
        dtc $$1 = $$0.q().a_($$0.a());
        if ($$1.a(this)) {
            return (dtc)$$1.a(f);
        }
        epe $$2 = $$0.q().b_($$0.a());
        boolean $$3 = $$2.a() == epf.c;
        return (dtc)super.a($$0).a(h, $$3);
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$0.c(h).booleanValue()) {
            $$3.a($$4, epf.c, epf.c.a($$3));
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    protected epe b_(dtc $$0) {
        if ($$0.c(h).booleanValue()) {
            return epf.c.a(false);
        }
        return super.b_($$0);
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        switch ($$0.c(f)) {
            default: {
                return k;
            }
            case 2: {
                return l;
            }
            case 3: {
                return m;
            }
            case 4: 
        }
        return n;
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(f, g, h);
    }

    @Override
    public boolean a(dcx $$0, jd $$1, dtc $$2, epe $$3) {
        if ($$2.c(h).booleanValue() || $$3.a() != epf.c) {
            return false;
        }
        dtc $$4 = (dtc)$$2.a(h, true);
        if ($$2.c(g).booleanValue()) {
            dgn.a(null, $$4, $$0, $$1);
        } else {
            $$0.a($$1, $$4, 3);
        }
        $$0.a($$1, $$3.a(), $$3.a().a($$0));
        return true;
    }

    public static boolean g(dtc $$02) {
        return $$02.a(awe.af, (dtb.a $$0) -> $$0.b(g) && $$0.b(h)) && $$02.c(g) == false && $$02.c(h) == false;
    }

    @Override
    protected Iterable<exc> b(dtc $$0) {
        return (Iterable)j.get($$0.c(f).intValue());
    }

    @Override
    protected boolean d(dtc $$0) {
        return $$0.c(h) == false && super.d($$0);
    }

    @Override
    protected boolean a(dtc $$0, dcz $$1, jd $$2) {
        return dfy.a($$1, $$2.e(), ji.b);
    }
}

