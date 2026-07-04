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
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Map;
import javax.annotation.Nullable;

public class doz
extends dmz {
    public static final MapCodec<doz> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)dup.a.fieldOf("wood_type").forGetter(dmz::d), doz.u()).apply((Applicative)$$0, doz::new));
    public static final dtw b = dju.aE;
    protected static final float c = 2.0f;
    protected static final float d = 4.5f;
    protected static final float e = 12.5f;
    private static final Map<ji, exv> i = Maps.newEnumMap((Map)ImmutableMap.of((Object)ji.c, (Object)dfy.a(0.0, 4.5, 14.0, 16.0, 12.5, 16.0), (Object)ji.d, (Object)dfy.a(0.0, 4.5, 0.0, 16.0, 12.5, 2.0), (Object)ji.f, (Object)dfy.a(0.0, 4.5, 0.0, 2.0, 12.5, 16.0), (Object)ji.e, (Object)dfy.a(14.0, 4.5, 0.0, 16.0, 12.5, 16.0)));

    public MapCodec<doz> a() {
        return a;
    }

    public doz(dup $$0, dtb.d $$1) {
        super($$0, $$1.a($$0.d()));
        this.k((dtc)((dtc)((dtc)this.E.b()).a(b, ji.c)).a(f, false));
    }

    @Override
    public String g() {
        return this.r().a();
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return i.get($$0.c(b));
    }

    @Override
    protected boolean a(dtc $$0, dcz $$1, jd $$2) {
        return $$1.a_($$2.a($$0.c(b).g())).e();
    }

    @Override
    @Nullable
    public dtc a(cyd $$0) {
        ji[] $$5;
        dtc $$1 = this.o();
        epe $$2 = $$0.q().b_($$0.a());
        dcw $$3 = $$0.q();
        jd $$4 = $$0.a();
        for (ji $$6 : $$5 = $$0.f()) {
            ji $$7;
            if (!$$6.o().d() || !($$1 = (dtc)$$1.a(b, $$7 = $$6.g())).a((dcz)$$3, $$4)) continue;
            return (dtc)$$1.a(f, $$2.a() == epf.c);
        }
        return null;
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$1.g() == $$0.c(b) && !$$0.a($$3, $$4)) {
            return dga.a.o();
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    public float g(dtc $$0) {
        return $$0.c(b).p();
    }

    @Override
    public exc m(dtc $$0) {
        exv $$1 = i.get($$0.c(b));
        return $$1.a().f();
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
        $$0.a(b, f);
    }
}

