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

public class doy
extends dmz {
    public static final MapCodec<doy> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)dup.a.fieldOf("wood_type").forGetter(dmz::d), doy.u()).apply((Applicative)$$0, doy::new));
    public static final dtw b = dju.aE;
    public static final exv c = dfy.a(0.0, 14.0, 6.0, 16.0, 16.0, 10.0);
    public static final exv d = dfy.a(6.0, 14.0, 0.0, 10.0, 16.0, 16.0);
    public static final exv e = exs.a(c, dfy.a(1.0, 0.0, 7.0, 15.0, 10.0, 9.0));
    public static final exv i = exs.a(d, dfy.a(7.0, 0.0, 1.0, 9.0, 10.0, 15.0));
    private static final Map<ji, exv> j = Maps.newEnumMap((Map)ImmutableMap.of((Object)ji.c, (Object)e, (Object)ji.d, (Object)e, (Object)ji.f, (Object)i, (Object)ji.e, (Object)i));

    public MapCodec<doy> a() {
        return a;
    }

    public doy(dup $$0, dtb.d $$1) {
        super($$0, $$1.a($$0.e()));
        this.k((dtc)((dtc)((dtc)this.E.b()).a(b, ji.c)).a(f, false));
    }

    @Override
    protected bqt a(cuq $$0, dtc $$1, dcw $$2, jd $$3, cmx $$4, bqq $$5, ewy $$6) {
        drs $$7;
        dqh dqh2 = $$2.c_($$3);
        if (dqh2 instanceof drs && this.a($$1, $$4, $$6, $$7 = (drs)dqh2, $$0)) {
            return bqt.e;
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5, $$6);
    }

    private boolean a(dtc $$0, cmx $$1, ewy $$2, drs $$3, cuq $$4) {
        return !$$3.a($$3.a($$1), $$1) && $$4.g() instanceof cud && !this.a($$2, $$0);
    }

    private boolean a(ewy $$0, dtc $$1) {
        return $$0.b().o() == $$1.c(b).o();
    }

    @Override
    public String g() {
        return this.r().a();
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return j.get($$0.c(b));
    }

    @Override
    protected exv b_(dtc $$0, dcc $$1, jd $$2) {
        return this.a($$0, $$1, $$2, exh.a());
    }

    @Override
    protected exv b(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        switch ($$0.c(b)) {
            case f: 
            case e: {
                return d;
            }
        }
        return c;
    }

    public boolean b(dtc $$0, dcz $$1, jd $$2) {
        ji $$3 = $$0.c(b).h();
        ji $$4 = $$0.c(b).i();
        return this.a($$1, $$0, $$2.a($$3), $$4) || this.a($$1, $$0, $$2.a($$4), $$3);
    }

    public boolean a(dcz $$0, dtc $$1, jd $$2, ji $$3) {
        dtc $$4 = $$0.a_($$2);
        if ($$4.a(awe.aA)) {
            return $$4.c(b).o().a($$1.c(b));
        }
        return $$4.a((dcc)$$0, $$2, $$3, doa.a);
    }

    @Override
    @Nullable
    public dtc a(cyd $$0) {
        dtc $$1 = this.o();
        epe $$2 = $$0.q().b_($$0.a());
        dcw $$3 = $$0.q();
        jd $$4 = $$0.a();
        for (ji $$5 : $$0.f()) {
            ji $$6;
            if (!$$5.o().d() || $$5.o().a($$0.k()) || !($$1 = (dtc)$$1.a(b, $$6 = $$5.g())).a((dcz)$$3, $$4) || !this.b($$1, (dcz)$$3, $$4)) continue;
            return (dtc)$$1.a(f, $$2.a() == epf.c);
        }
        return null;
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$1.o() == $$0.c(b).h().o() && !$$0.a($$3, $$4)) {
            return dga.a.o();
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    public float g(dtc $$0) {
        return $$0.c(b).p();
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

    @Override
    public dqh a(jd $$0, dtc $$1) {
        return new drf($$0, $$1);
    }

    @Override
    protected boolean a(dtc $$0, ept $$1) {
        return false;
    }

    @Override
    @Nullable
    public <T extends dqh> dqi<T> a(dcw $$0, dtc $$1, dqj<T> $$2) {
        return doy.a($$2, dqj.i, drs::a);
    }
}

