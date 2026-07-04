/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Maps
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.serialization.MapCodec;
import java.util.Map;
import javax.annotation.Nullable;

public class dfj
extends dfg {
    public static final MapCodec<dfj> b = dfj.b(dfj::new);
    public static final dtw c = dju.aE;
    private static final Map<ji, exv> e = Maps.newEnumMap((Map)ImmutableMap.of((Object)ji.c, (Object)dfy.a(0.0, 4.0, 5.0, 16.0, 12.0, 16.0), (Object)ji.d, (Object)dfy.a(0.0, 4.0, 0.0, 16.0, 12.0, 11.0), (Object)ji.e, (Object)dfy.a(5.0, 4.0, 0.0, 16.0, 12.0, 16.0), (Object)ji.f, (Object)dfy.a(0.0, 4.0, 0.0, 11.0, 12.0, 16.0)));

    public MapCodec<? extends dfj> a() {
        return b;
    }

    protected dfj(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)((dtc)this.E.b()).a(c, ji.c)).a(d, true));
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return e.get($$0.c(c));
    }

    @Override
    protected dtc a(dtc $$0, dmm $$1) {
        return (dtc)$$0.a(c, $$1.a($$0.c(c)));
    }

    @Override
    protected dtc a(dtc $$0, dkv $$1) {
        return $$0.a($$1.a($$0.c(c)));
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(c, d);
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$0.c(d).booleanValue()) {
            $$3.a($$4, epf.c, epf.c.a($$3));
        }
        if ($$1.g() == $$0.c(c) && !$$0.a($$3, $$4)) {
            return dga.a.o();
        }
        return $$0;
    }

    @Override
    protected boolean a(dtc $$0, dcz $$1, jd $$2) {
        ji $$3 = $$0.c(c);
        jd $$4 = $$2.a($$3.g());
        dtc $$5 = $$1.a_($$4);
        return $$5.d($$1, $$4, $$3);
    }

    @Override
    @Nullable
    public dtc a(cyd $$0) {
        ji[] $$4;
        dtc $$1 = super.a($$0);
        dcw $$2 = $$0.q();
        jd $$3 = $$0.a();
        for (ji $$5 : $$4 = $$0.f()) {
            if (!$$5.o().d() || !($$1 = (dtc)$$1.a(c, $$5.g())).a((dcz)$$2, $$3)) continue;
            return $$1;
        }
        return null;
    }
}

