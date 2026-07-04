/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.Maps;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Map;

public class dfd
extends dep {
    public static final MapCodec<dfd> a = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)cti.q.fieldOf("color").forGetter(dep::b), dfd.u()).apply((Applicative)$$0, dfd::new));
    public static final duc b = dts.ba;
    private static final Map<cti, dfy> c = Maps.newHashMap();
    private static final exv d = dfy.a(4.0, 0.0, 4.0, 12.0, 16.0, 12.0);

    public MapCodec<dfd> a() {
        return a;
    }

    public dfd(cti $$0, dtb.d $$1) {
        super($$0, $$1);
        this.k((dtc)((dtc)this.E.b()).a(b, 0));
        c.put($$0, this);
    }

    @Override
    protected boolean a(dtc $$0, dcz $$1, jd $$2) {
        return $$1.a_($$2.e()).e();
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return d;
    }

    @Override
    public dtc a(cyd $$0) {
        return (dtc)this.o().a(b, dui.a($$0.i() + 180.0f));
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$1 == ji.a && !$$0.a($$3, $$4)) {
            return dga.a.o();
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    protected dtc a(dtc $$0, dmm $$1) {
        return (dtc)$$0.a(b, $$1.a($$0.c(b), 16));
    }

    @Override
    protected dtc a(dtc $$0, dkv $$1) {
        return (dtc)$$0.a(b, $$1.a($$0.c(b), 16));
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{b});
    }

    public static dfy a(cti $$0) {
        return c.getOrDefault($$0, dga.iJ);
    }
}

