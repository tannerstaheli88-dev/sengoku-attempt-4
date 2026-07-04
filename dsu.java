/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import java.util.Collections;
import java.util.List;
import javax.annotation.Nullable;

public class dsu
extends dfk {
    public static final MapCodec<dsu> a = dsu.b(dsu::new);
    public static final dtw b = dsw.a;
    public static final dua<due> c = dsw.c;

    public MapCodec<dsu> a() {
        return a;
    }

    public dsu(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)((dtc)this.E.b()).a(b, ji.c)).a(c, due.a));
    }

    @Override
    @Nullable
    public dqh a(jd $$0, dtc $$1) {
        return null;
    }

    public static dqh a(jd $$0, dtc $$1, dtc $$2, ji $$3, boolean $$4, boolean $$5) {
        return new dsy($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    @Nullable
    public <T extends dqh> dqi<T> a(dcw $$0, dtc $$1, dqj<T> $$2) {
        return dsu.a($$2, dqj.k, dsy::a);
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
        if ($$0.a($$3.b())) {
            return;
        }
        dqh $$5 = $$1.c_($$2);
        if ($$5 instanceof dsy) {
            ((dsy)$$5).k();
        }
    }

    @Override
    public void a(dcx $$0, jd $$1, dtc $$2) {
        jd $$3 = $$1.a($$2.c(b).g());
        dtc $$4 = $$0.a_($$3);
        if ($$4.b() instanceof dsv && $$4.c(dsv.c).booleanValue()) {
            $$0.a($$3, false);
        }
    }

    @Override
    protected bqr a(dtc $$0, dcw $$1, jd $$2, cmx $$3, ewy $$4) {
        if (!$$1.B && $$1.c_($$2) == null) {
            $$1.a($$2, false);
            return bqr.c;
        }
        return bqr.e;
    }

    @Override
    protected List<cuq> a(dtc $$0, eru.a $$1) {
        dsy $$2 = this.a((dcc)$$1.a(), jd.a($$1.a(eun.f)));
        if ($$2 == null) {
            return Collections.emptyList();
        }
        return $$2.j().a($$1);
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return exs.a();
    }

    @Override
    protected exv b(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        dsy $$4 = this.a($$1, $$2);
        if ($$4 != null) {
            return $$4.a($$1, $$2);
        }
        return exs.a();
    }

    @Nullable
    private dsy a(dcc $$0, jd $$1) {
        dqh $$2 = $$0.c_($$1);
        if ($$2 instanceof dsy) {
            return (dsy)$$2;
        }
        return null;
    }

    @Override
    public cuq a(dcz $$0, jd $$1, dtc $$2) {
        return cuq.l;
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
        $$0.a(b, c);
    }

    @Override
    protected boolean a(dtc $$0, ept $$1) {
        return false;
    }
}

