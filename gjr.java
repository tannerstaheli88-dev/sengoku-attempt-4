/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class gjr
extends glp<cfh, fuv<cfh>> {
    public gjr(gkj.a $$0) {
        super($$0, new fuv($$0.a(fyj.u)), 0.4f);
        this.a(new gnx(this, $$0.f()));
    }

    @Override
    public akr a(cfh $$0) {
        return $$0.gu();
    }

    @Override
    protected void a(cfh $$0, fbi $$1, float $$2) {
        super.a($$0, $$1, $$2);
        $$1.b(0.8f, 0.8f, 0.8f);
    }

    @Override
    protected void a(cfh $$0, fbi $$1, float $$2, float $$3, float $$4, float $$5) {
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
        float $$6 = $$0.H($$4);
        if ($$6 > 0.0f) {
            $$1.a(0.4f * $$6, 0.15f * $$6, 0.1f * $$6);
            $$1.a(a.f.rotationDegrees(ayo.j($$6, 0.0f, 90.0f)));
            jd $$7 = $$0.do();
            List<cmx> $$8 = $$0.dO().a(cmx.class, new ewx($$7).c(2.0, 2.0, 2.0));
            for (cmx $$9 : $$8) {
                if (!$$9.fH()) continue;
                $$1.a(0.15f * $$6, 0.0f, 0.0f);
                break;
            }
        }
    }
}

