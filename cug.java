/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Suppliers
 *  com.google.common.collect.BiMap
 *  com.google.common.collect.ImmutableBiMap
 */
import com.google.common.base.Suppliers;
import com.google.common.collect.BiMap;
import com.google.common.collect.ImmutableBiMap;
import java.util.Optional;
import java.util.function.Supplier;

public class cug
extends cul
implements cvv {
    public static final Supplier<BiMap<dfy, dfy>> a = Suppliers.memoize(() -> ImmutableBiMap.builder().put((Object)dga.qW, (Object)dga.rw).put((Object)dga.qX, (Object)dga.ry).put((Object)dga.qY, (Object)dga.rx).put((Object)dga.qZ, (Object)dga.rz).put((Object)dga.rf, (Object)dga.rD).put((Object)dga.re, (Object)dga.rC).put((Object)dga.rd, (Object)dga.rB).put((Object)dga.rc, (Object)dga.rA).put((Object)dga.rv, (Object)dga.rL).put((Object)dga.ru, (Object)dga.rK).put((Object)dga.rt, (Object)dga.rJ).put((Object)dga.rs, (Object)dga.rI).put((Object)dga.rr, (Object)dga.rH).put((Object)dga.rq, (Object)dga.rG).put((Object)dga.rp, (Object)dga.rF).put((Object)dga.ro, (Object)dga.rE).put((Object)dga.rj, (Object)dga.rn).put((Object)dga.ri, (Object)dga.rm).put((Object)dga.rh, (Object)dga.rl).put((Object)dga.rg, (Object)dga.rk).put((Object)dga.rM, (Object)dga.rQ).put((Object)dga.rN, (Object)dga.rR).put((Object)dga.rP, (Object)dga.rT).put((Object)dga.rO, (Object)dga.rS).put((Object)dga.rU, (Object)dga.rY).put((Object)dga.rV, (Object)dga.rZ).put((Object)dga.rX, (Object)dga.sb).put((Object)dga.rW, (Object)dga.sa).put((Object)dga.sc, (Object)dga.sg).put((Object)dga.sd, (Object)dga.sh).put((Object)dga.se, (Object)dga.si).put((Object)dga.sf, (Object)dga.sj).put((Object)dga.sk, (Object)dga.so).put((Object)dga.sl, (Object)dga.sp).put((Object)dga.sm, (Object)dga.sq).put((Object)dga.sn, (Object)dga.sr).build());
    public static final Supplier<BiMap<dfy, dfy>> b = Suppliers.memoize(() -> a.get().inverse());

    public cug(cul.a $$0) {
        super($$0);
    }

    @Override
    public bqr a(cyf $$0) {
        dcw $$1 = $$0.q();
        jd $$2 = $$0.a();
        dtc $$32 = $$1.a_($$2);
        return cug.a($$32).map($$3 -> {
            cmx $$4 = $$0.o();
            cuq $$5 = $$0.n();
            if ($$4 instanceof aqv) {
                an.N.a((aqv)$$4, $$2, $$5);
            }
            $$5.h(1);
            $$1.a($$2, (dtc)$$3, 11);
            $$1.a(dxz.c, $$2, dxz.a.a($$4, $$3));
            $$1.a($$4, 3003, $$2, 0);
            return bqr.a($$2.B);
        }).orElse(bqr.e);
    }

    public static Optional<dtc> a(dtc $$0) {
        return Optional.ofNullable((dfy)a.get().get((Object)$$0.b())).map($$1 -> $$1.l($$0));
    }

    @Override
    public boolean a(dcw $$0, drs $$1, boolean $$2, cmx $$3) {
        if ($$1.b(true)) {
            $$0.a(null, 3003, $$1.aD_(), 0);
            return true;
        }
        return false;
    }

    @Override
    public boolean a(drt $$0, cmx $$1) {
        return true;
    }
}

