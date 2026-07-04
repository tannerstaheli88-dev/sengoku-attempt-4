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

public class dpa
extends deu {
    public static final MapCodec<dpa> c = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)dnb.a.b.fieldOf("kind").forGetter(deu::b), dpa.u()).apply((Applicative)$$0, dpa::new));
    public static final dtw d = dju.aE;
    private static final Map<ji, exv> b = Maps.newEnumMap((Map)ImmutableMap.of((Object)ji.c, (Object)dfy.a(4.0, 4.0, 8.0, 12.0, 12.0, 16.0), (Object)ji.d, (Object)dfy.a(4.0, 4.0, 0.0, 12.0, 12.0, 8.0), (Object)ji.f, (Object)dfy.a(0.0, 4.0, 4.0, 8.0, 12.0, 12.0), (Object)ji.e, (Object)dfy.a(8.0, 4.0, 4.0, 16.0, 12.0, 12.0)));

    public MapCodec<? extends dpa> a() {
        return c;
    }

    protected dpa(dnb.a $$0, dtb.d $$1) {
        super($$0, $$1);
        this.k((dtc)this.o().a(d, ji.c));
    }

    @Override
    public String g() {
        return this.r().a();
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return b.get($$0.c(d));
    }

    @Override
    public dtc a(cyd $$0) {
        ji[] $$4;
        dtc $$1 = super.a($$0);
        dcw $$2 = $$0.q();
        jd $$3 = $$0.a();
        for (ji $$5 : $$4 = $$0.f()) {
            if (!$$5.o().d()) continue;
            ji $$6 = $$5.g();
            $$1 = (dtc)$$1.a(d, $$6);
            if ($$2.a_($$3.a($$5)).a($$0)) continue;
            return $$1;
        }
        return null;
    }

    @Override
    protected dtc a(dtc $$0, dmm $$1) {
        return (dtc)$$0.a(d, $$1.a($$0.c(d)));
    }

    @Override
    protected dtc a(dtc $$0, dkv $$1) {
        return $$0.a($$1.a($$0.c(d)));
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        super.a($$0);
        $$0.a(new duf[]{d});
    }
}

