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

public class djb
extends dfy {
    public static final MapCodec<djb> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)lt.e.r().fieldOf("potted").forGetter($$0 -> $$0.e), djb.u()).apply((Applicative)$$02, djb::new));
    private static final Map<dfy, dfy> d = Maps.newHashMap();
    public static final float b = 3.0f;
    protected static final exv c = dfy.a(5.0, 0.0, 5.0, 11.0, 6.0, 11.0);
    private final dfy e;

    public MapCodec<djb> a() {
        return a;
    }

    public djb(dfy $$0, dtb.d $$1) {
        super($$1);
        this.e = $$0;
        d.put($$0, this);
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return c;
    }

    @Override
    protected bqt a(cuq $$0, dtc $$1, dcw $$2, jd $$3, cmx $$4, bqq $$5, ewy $$6) {
        dfy dfy2;
        cul cul2 = $$0.g();
        if (cul2 instanceof cso) {
            cso $$7 = (cso)cul2;
            dfy2 = d.getOrDefault($$7.d(), dga.a);
        } else {
            dfy2 = dga.a;
        }
        dtc $$8 = dfy2.o();
        if ($$8.i()) {
            return bqt.d;
        }
        if (!this.m()) {
            return bqt.b;
        }
        $$2.a($$3, $$8, 3);
        $$2.a((bsr)$$4, dxz.c, $$3);
        $$4.a(avz.ah);
        $$0.a(1, (btn)$$4);
        return bqt.a($$2.B);
    }

    @Override
    protected bqr a(dtc $$0, dcw $$1, jd $$2, cmx $$3, ewy $$4) {
        if (this.m()) {
            return bqr.c;
        }
        cuq $$5 = new cuq(this.e);
        if (!$$3.i($$5)) {
            $$3.a($$5, false);
        }
        $$1.a($$2, dga.fR.o(), 3);
        $$1.a((bsr)$$3, dxz.c, $$2);
        return bqr.a($$1.B);
    }

    @Override
    public cuq a(dcz $$0, jd $$1, dtc $$2) {
        if (this.m()) {
            return super.a($$0, $$1, $$2);
        }
        return new cuq(this.e);
    }

    private boolean m() {
        return this.e == dga.a;
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$1 == ji.a && !$$0.a($$3, $$4)) {
            return dga.a.o();
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    public dfy b() {
        return this.e;
    }

    @Override
    protected boolean a(dtc $$0, ept $$1) {
        return false;
    }
}

