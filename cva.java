/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class cva
extends cwh {
    public cva(cul.a $$0) {
        super($$0);
    }

    @Override
    public void a(cuq $$0, cul.b $$1, List<wz> $$2, cwm $$3) {
        cwu $$4 = $$0.a(kq.G, cwu.a);
        $$4.a($$2::add, 0.25f, $$1.b());
    }

    @Override
    public bqs<cuq> a(dcw $$0, cmx $$1, bqq $$2) {
        $$0.a(null, $$1.dt(), $$1.dv(), $$1.dz(), avp.nX, avq.g, 0.5f, 0.4f / ($$0.E_().i() * 0.4f + 0.8f));
        return super.a($$0, $$1, $$2);
    }
}

