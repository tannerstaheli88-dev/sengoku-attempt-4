/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Maps
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Map;

public class dow
extends dep {
    public static final MapCodec<dow> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)cti.q.fieldOf("color").forGetter(dep::b), dow.u()).apply((Applicative)$$0, dow::new));
    public static final dtw b = dju.aE;
    private static final Map<ji, exv> c = Maps.newEnumMap((Map)ImmutableMap.of((Object)ji.c, (Object)dfy.a(0.0, 0.0, 14.0, 16.0, 12.5, 16.0), (Object)ji.d, (Object)dfy.a(0.0, 0.0, 0.0, 16.0, 12.5, 2.0), (Object)ji.e, (Object)dfy.a(14.0, 0.0, 0.0, 16.0, 12.5, 16.0), (Object)ji.f, (Object)dfy.a(0.0, 0.0, 0.0, 2.0, 12.5, 16.0)));

    public MapCodec<dow> a() {
        return a;
    }

    public dow(cti $$0, dtb.d $$1) {
        super($$0, $$1);
        this.k((dtc)((dtc)this.E.b()).a(b, ji.c));
    }

    @Override
    public String g() {
        return this.r().a();
    }

    @Override
    protected boolean a(dtc $$0, dcz $$1, jd $$2) {
        return $$1.a_($$2.a($$0.c(b).g())).e();
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$1 == $$0.c(b).g() && !$$0.a($$3, $$4)) {
            return dga.a.o();
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return c.get($$0.c(b));
    }

    @Override
    public dtc a(cyd $$0) {
        ji[] $$4;
        dtc $$1 = this.o();
        dcw $$2 = $$0.q();
        jd $$3 = $$0.a();
        for (ji $$5 : $$4 = $$0.f()) {
            ji $$6;
            if (!$$5.o().d() || !($$1 = (dtc)$$1.a(b, $$6 = $$5.g())).a((dcz)$$2, $$3)) continue;
            return $$1;
        }
        return null;
    }

    @Override
    protected dtc a(dtc $$0, dmm $$1) {
        return (dtc)$$0.a(b, $$1.a($$0.c(b)));
    }

    @Override
    protected dtc a(dtc $$0, dkv $$1) {
        return $$0.a($$1.a($$0.c(b)));
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{b});
    }
}

