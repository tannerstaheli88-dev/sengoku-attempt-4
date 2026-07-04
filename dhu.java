/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 */
import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.Map;

public abstract class dhu
extends dfy
implements dna {
    public static final dtt a = dlm.b;
    public static final dtt b = dlm.c;
    public static final dtt c = dlm.d;
    public static final dtt d = dlm.e;
    public static final dtt e = dts.C;
    protected static final Map<ji, dtt> f = dlm.h.entrySet().stream().filter($$0 -> ((ji)$$0.getKey()).o().d()).collect(ad.a());
    protected final exv[] g;
    protected final exv[] h;
    private final Object2IntMap<dtc> i = new Object2IntOpenHashMap();

    protected dhu(float $$0, float $$1, float $$2, float $$3, float $$4, dtb.d $$5) {
        super($$5);
        this.g = this.a($$0, $$1, $$4, 0.0f, $$4);
        this.h = this.a($$0, $$1, $$2, 0.0f, $$3);
        for (dtc $$6 : this.E.a()) {
            this.g($$6);
        }
    }

    protected abstract MapCodec<? extends dhu> a();

    protected exv[] a(float $$0, float $$1, float $$2, float $$3, float $$4) {
        float $$5 = 8.0f - $$0;
        float $$6 = 8.0f + $$0;
        float $$7 = 8.0f - $$1;
        float $$8 = 8.0f + $$1;
        exv $$9 = dfy.a($$5, 0.0, $$5, $$6, $$2, $$6);
        exv $$10 = dfy.a($$7, $$3, 0.0, $$8, $$4, $$8);
        exv $$11 = dfy.a($$7, $$3, $$7, $$8, $$4, 16.0);
        exv $$12 = dfy.a(0.0, $$3, $$7, $$8, $$4, $$8);
        exv $$13 = dfy.a($$7, $$3, $$7, 16.0, $$4, $$8);
        exv $$14 = exs.a($$10, $$13);
        exv $$15 = exs.a($$11, $$12);
        exv[] $$16 = new exv[]{exs.a(), $$11, $$12, $$15, $$10, exs.a($$11, $$10), exs.a($$12, $$10), exs.a($$15, $$10), $$13, exs.a($$11, $$13), exs.a($$12, $$13), exs.a($$15, $$13), $$14, exs.a($$11, $$14), exs.a($$12, $$14), exs.a($$15, $$14)};
        for (int $$17 = 0; $$17 < 16; ++$$17) {
            $$16[$$17] = exs.a($$9, $$16[$$17]);
        }
        return $$16;
    }

    @Override
    protected boolean a_(dtc $$0, dcc $$1, jd $$2) {
        return $$0.c(e) == false;
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return this.h[this.g($$0)];
    }

    @Override
    protected exv b(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return this.g[this.g($$0)];
    }

    private static int a(ji $$0) {
        return 1 << $$0.e();
    }

    protected int g(dtc $$02) {
        return this.i.computeIntIfAbsent((Object)$$02, $$0 -> {
            int $$1 = 0;
            if ($$0.c(a).booleanValue()) {
                $$1 |= dhu.a(ji.c);
            }
            if ($$0.c(b).booleanValue()) {
                $$1 |= dhu.a(ji.f);
            }
            if ($$0.c(c).booleanValue()) {
                $$1 |= dhu.a(ji.d);
            }
            if ($$0.c(d).booleanValue()) {
                $$1 |= dhu.a(ji.e);
            }
            return $$1;
        });
    }

    @Override
    protected epe b_(dtc $$0) {
        if ($$0.c(e).booleanValue()) {
            return epf.c.a(false);
        }
        return super.b_($$0);
    }

    @Override
    protected boolean a(dtc $$0, ept $$1) {
        return false;
    }

    @Override
    protected dtc a(dtc $$0, dmm $$1) {
        switch ($$1) {
            case c: {
                return (dtc)((dtc)((dtc)((dtc)$$0.a(a, $$0.c(c))).a(b, $$0.c(d))).a(c, $$0.c(a))).a(d, $$0.c(b));
            }
            case d: {
                return (dtc)((dtc)((dtc)((dtc)$$0.a(a, $$0.c(b))).a(b, $$0.c(c))).a(c, $$0.c(d))).a(d, $$0.c(a));
            }
            case b: {
                return (dtc)((dtc)((dtc)((dtc)$$0.a(a, $$0.c(d))).a(b, $$0.c(a))).a(c, $$0.c(b))).a(d, $$0.c(c));
            }
        }
        return $$0;
    }

    @Override
    protected dtc a(dtc $$0, dkv $$1) {
        switch ($$1) {
            case b: {
                return (dtc)((dtc)$$0.a(a, $$0.c(c))).a(c, $$0.c(a));
            }
            case c: {
                return (dtc)((dtc)$$0.a(b, $$0.c(d))).a(d, $$0.c(b));
            }
        }
        return super.a($$0, $$1);
    }
}

