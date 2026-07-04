/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Maps
 *  com.mojang.datafixers.DataFixUtils
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.datafixers.DataFixUtils;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Map;
import java.util.Optional;

public class dez
extends dgh {
    public static final MapCodec<dez> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)akq.a(lu.f).fieldOf("fruit").forGetter($$0 -> $$0.e), (App)akq.a(lu.f).fieldOf("stem").forGetter($$0 -> $$0.f), (App)akq.a(lu.K).fieldOf("seed").forGetter($$0 -> $$0.g), dez.u()).apply((Applicative)$$02, dez::new));
    public static final dtw b = dju.aE;
    protected static final float c = 2.0f;
    private static final Map<ji, exv> d = Maps.newEnumMap((Map)ImmutableMap.of((Object)ji.d, (Object)dfy.a(6.0, 0.0, 6.0, 10.0, 10.0, 16.0), (Object)ji.e, (Object)dfy.a(0.0, 0.0, 6.0, 10.0, 10.0, 10.0), (Object)ji.c, (Object)dfy.a(6.0, 0.0, 0.0, 10.0, 10.0, 10.0), (Object)ji.f, (Object)dfy.a(6.0, 0.0, 6.0, 16.0, 10.0, 10.0)));
    private final akq<dfy> e;
    private final akq<dfy> f;
    private final akq<cul> g;

    public MapCodec<dez> a() {
        return a;
    }

    protected dez(akq<dfy> $$0, akq<dfy> $$1, akq<cul> $$2, dtb.d $$3) {
        super($$3);
        this.k((dtc)((dtc)this.E.b()).a(b, ji.c));
        this.f = $$0;
        this.e = $$1;
        this.g = $$2;
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return d.get($$0.c(b));
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        Optional<dfy> $$6;
        if (!$$2.a(this.e) && $$1 == $$0.c(b) && ($$6 = $$3.H_().d(lu.f).e(this.f)).isPresent()) {
            return (dtc)$$6.get().o().b(dnv.c, 7);
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    protected boolean b(dtc $$0, dcc $$1, jd $$2) {
        return $$0.a(dga.cC);
    }

    @Override
    public cuq a(dcz $$0, jd $$1, dtc $$2) {
        return new cuq((dcv)DataFixUtils.orElse($$0.H_().d(lu.K).e(this.g), (Object)this));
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

