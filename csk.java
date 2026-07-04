/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap$Builder
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;
import java.util.Optional;
import javax.annotation.Nullable;

public class csk
extends cte {
    protected static final Map<dfy, dfy> a = new ImmutableMap.Builder().put((Object)dga.ao, (Object)dga.aw).put((Object)dga.U, (Object)dga.al).put((Object)dga.au, (Object)dga.aC).put((Object)dga.aa, (Object)dga.ak).put((Object)dga.as, (Object)dga.aA).put((Object)dga.Y, (Object)dga.ai).put((Object)dga.at, (Object)dga.aB).put((Object)dga.Z, (Object)dga.aj).put((Object)dga.aq, (Object)dga.ay).put((Object)dga.W, (Object)dga.ag).put((Object)dga.ar, (Object)dga.az).put((Object)dga.X, (Object)dga.ah).put((Object)dga.ap, (Object)dga.ax).put((Object)dga.V, (Object)dga.af).put((Object)dga.oj, (Object)dga.ok).put((Object)dga.ol, (Object)dga.om).put((Object)dga.os, (Object)dga.ot).put((Object)dga.ou, (Object)dga.ov).put((Object)dga.av, (Object)dga.aD).put((Object)dga.ab, (Object)dga.am).put((Object)dga.ae, (Object)dga.an).build();

    public csk(cwi $$0, cul.a $$1) {
        super($$0, awe.bB, $$1);
    }

    @Override
    public bqr a(cyf $$0) {
        dcw $$1 = $$0.q();
        jd $$2 = $$0.a();
        cmx $$3 = $$0.o();
        if (csk.b($$0)) {
            return bqr.e;
        }
        Optional<dtc> $$4 = this.a($$1, $$2, $$3, $$1.a_($$2));
        if ($$4.isEmpty()) {
            return bqr.e;
        }
        cuq $$5 = $$0.n();
        if ($$3 instanceof aqv) {
            an.N.a((aqv)$$3, $$2, $$5);
        }
        $$1.a($$2, $$4.get(), 11);
        $$1.a(dxz.c, $$2, dxz.a.a($$3, $$4.get()));
        if ($$3 != null) {
            $$5.a(1, (btn)$$3, btn.d($$0.p()));
        }
        return bqr.a($$1.B);
    }

    private static boolean b(cyf $$0) {
        cmx $$1 = $$0.o();
        return $$0.p().equals((Object)bqq.a) && $$1.eU().a(cut.vs) && !$$1.fN();
    }

    private Optional<dtc> a(dcw $$0, jd $$12, @Nullable cmx $$2, dtc $$3) {
        Optional<dtc> $$4 = this.a($$3);
        if ($$4.isPresent()) {
            $$0.a($$2, $$12, avp.aH, avq.e, 1.0f, 1.0f);
            return $$4;
        }
        Optional<dtc> $$5 = dpe.b($$3);
        if ($$5.isPresent()) {
            $$0.a($$2, $$12, avp.aI, avq.e, 1.0f, 1.0f);
            $$0.a($$2, 3005, $$12, 0);
            return $$5;
        }
        Optional<dtc> $$6 = Optional.ofNullable((dfy)cug.b.get().get((Object)$$3.b())).map($$1 -> $$1.l($$3));
        if ($$6.isPresent()) {
            $$0.a($$2, $$12, avp.aJ, avq.e, 1.0f, 1.0f);
            $$0.a($$2, 3004, $$12, 0);
            return $$6;
        }
        return Optional.empty();
    }

    private Optional<dtc> a(dtc $$0) {
        return Optional.ofNullable(a.get($$0.b())).map($$1 -> (dtc)$$1.o().a(dml.i, $$0.c(dml.i)));
    }
}

