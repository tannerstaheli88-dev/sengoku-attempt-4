/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.Maps
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Maps;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Map;

public class dgo
extends deq {
    public static final MapCodec<dgo> c = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)lt.e.r().fieldOf("candle").forGetter($$0 -> $$0.k), dgo.u()).apply((Applicative)$$02, dgo::new));
    public static final dtt d = deq.b;
    protected static final float e = 1.0f;
    protected static final exv f = dfy.a(1.0, 0.0, 1.0, 15.0, 8.0, 15.0);
    protected static final exv g = dfy.a(7.0, 8.0, 7.0, 9.0, 14.0, 9.0);
    protected static final exv h = exs.a(f, g);
    private static final Map<dgn, dgo> i = Maps.newHashMap();
    private static final Iterable<exc> j = ImmutableList.of((Object)new exc(0.5, 1.0, 0.5));
    private final dgn k;

    public MapCodec<dgo> a() {
        return c;
    }

    /*
     * WARNING - void declaration
     */
    protected dgo(dfy $$0, dtb.d $$1) {
        super($$1);
        void $$3;
        this.k((dtc)((dtc)this.E.b()).a(d, false));
        if (!($$0 instanceof dgn)) {
            throw new IllegalArgumentException("Expected block to be of " + String.valueOf(dgn.class) + " was " + String.valueOf($$0.getClass()));
        }
        dgn $$2 = (dgn)$$0;
        i.put((dgn)$$3, this);
        this.k = $$3;
    }

    @Override
    protected Iterable<exc> b(dtc $$0) {
        return j;
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return h;
    }

    @Override
    protected bqt a(cuq $$0, dtc $$1, dcw $$2, jd $$3, cmx $$4, bqq $$5, ewy $$6) {
        if ($$0.a(cut.os) || $$0.a(cut.tX)) {
            return bqt.e;
        }
        if (dgo.a($$6) && $$0.e() && $$1.c(d).booleanValue()) {
            dgo.a($$4, $$1, (dcx)$$2, $$3);
            return bqt.a($$2.B);
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5, $$6);
    }

    @Override
    protected bqr a(dtc $$0, dcw $$1, jd $$2, cmx $$3, ewy $$4) {
        bqr $$5 = dgk.a((dcx)$$1, $$2, dga.eg.o(), $$3);
        if ($$5.a()) {
            dgo.c($$0, $$1, $$2);
        }
        return $$5;
    }

    private static boolean a(ewy $$0) {
        return $$0.e().d - (double)$$0.a().v() > 0.5;
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{d});
    }

    @Override
    public cuq a(dcz $$0, jd $$1, dtc $$2) {
        return new cuq(dga.eg);
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$1 == ji.a && !$$0.a($$3, $$4)) {
            return dga.a.o();
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    protected boolean a(dtc $$0, dcz $$1, jd $$2) {
        return $$1.a_($$2.e()).e();
    }

    @Override
    protected int a(dtc $$0, dcw $$1, jd $$2) {
        return dgk.d;
    }

    @Override
    protected boolean c_(dtc $$0) {
        return true;
    }

    @Override
    protected boolean a(dtc $$0, ept $$1) {
        return false;
    }

    public static dtc a(dgn $$0) {
        return i.get($$0).o();
    }

    public static boolean g(dtc $$0) {
        return $$0.a(awe.bl, (dtb.a $$1) -> $$1.b(d) && $$0.c(d) == false);
    }
}

