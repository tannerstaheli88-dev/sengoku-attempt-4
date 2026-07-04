/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import java.util.Arrays;
import java.util.UUID;
import javax.annotation.Nullable;

public abstract class dmz
extends dfk
implements dna {
    public static final dtt f = dts.C;
    protected static final float g = 4.0f;
    protected static final exv h = dfy.a(4.0, 0.0, 4.0, 12.0, 16.0, 12.0);
    private final dup a;

    protected dmz(dup $$0, dtb.d $$1) {
        super($$1);
        this.a = $$0;
    }

    protected abstract MapCodec<? extends dmz> a();

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$0.c(f).booleanValue()) {
            $$3.a($$4, epf.c, epf.c.a($$3));
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return h;
    }

    @Override
    public boolean a(dtc $$0) {
        return true;
    }

    @Override
    public dqh a(jd $$0, dtc $$1) {
        return new drs($$0, $$1);
    }

    /*
     * WARNING - void declaration
     */
    @Override
    protected bqt a(cuq $$0, dtc $$1, dcw $$2, jd $$3, cmx $$4, bqq $$5, ewy $$6) {
        void $$8;
        boolean $$11;
        cvv $$9;
        dqh dqh2 = $$2.c_($$3);
        if (!(dqh2 instanceof drs)) {
            return bqt.e;
        }
        drs $$7 = (drs)dqh2;
        cul cul2 = $$0.g();
        cvv $$10 = cul2 instanceof cvv ? ($$9 = (cvv)((Object)cul2)) : null;
        boolean bl2 = $$11 = $$10 != null && $$4.gk();
        if ($$2.B) {
            return $$11 || $$8.v() ? bqt.a : bqt.b;
        }
        if (!$$11 || $$8.v() || this.a($$4, (drs)$$8)) {
            return bqt.d;
        }
        boolean $$12 = $$8.a($$4);
        if ($$10.a($$8.a($$12), $$4) && $$10.a($$2, (drs)$$8, $$12, $$4)) {
            $$8.a($$4, $$2, $$3, $$12);
            $$4.b(avz.c.b($$0.g()));
            $$2.a(dxz.c, $$8.aD_(), dxz.a.a($$4, $$8.n()));
            $$0.a(1, (btn)$$4);
            return bqt.a;
        }
        return bqt.d;
    }

    /*
     * WARNING - void declaration
     */
    @Override
    protected bqr a(dtc $$0, dcw $$1, jd $$2, cmx $$3, ewy $$4) {
        void $$6;
        dqh dqh2 = $$1.c_($$2);
        if (!(dqh2 instanceof drs)) {
            return bqr.e;
        }
        drs $$5 = (drs)dqh2;
        if ($$1.B) {
            ad.b(new IllegalStateException("Expected to only call this on server"));
        }
        boolean $$7 = $$6.a($$3);
        boolean $$8 = $$6.a($$3, $$1, $$2, $$7);
        if ($$6.v()) {
            $$1.a(null, $$6.aD_(), $$6.d(), avq.e);
            return bqr.a;
        }
        if ($$8) {
            return bqr.a;
        }
        if (!this.a($$3, (drs)$$6) && $$3.gk() && this.b($$3, (drs)$$6, $$7)) {
            this.a($$3, (drs)$$6, $$7);
            return bqr.a;
        }
        return bqr.e;
    }

    private boolean b(cmx $$02, drs $$1, boolean $$2) {
        drt $$3 = $$1.a($$2);
        return Arrays.stream($$3.b($$02.Z())).allMatch($$0 -> $$0.equals(wy.a) || $$0.b() instanceof yg);
    }

    public abstract float g(dtc var1);

    public exc m(dtc $$0) {
        return new exc(0.5, 0.5, 0.5);
    }

    @Override
    protected epe b_(dtc $$0) {
        if ($$0.c(f).booleanValue()) {
            return epf.c.a(false);
        }
        return super.b_($$0);
    }

    public dup d() {
        return this.a;
    }

    public static dup a(dfy $$0) {
        dup $$2;
        if ($$0 instanceof dmz) {
            dup $$1 = ((dmz)$$0).d();
        } else {
            $$2 = dup.b;
        }
        return $$2;
    }

    public void a(cmx $$0, drs $$1, boolean $$2) {
        $$1.a($$0.cz());
        $$0.a($$1, $$2);
    }

    private boolean a(cmx $$0, drs $$1) {
        UUID $$2 = $$1.u();
        return $$2 != null && !$$2.equals($$0.cz());
    }

    @Override
    @Nullable
    public <T extends dqh> dqi<T> a(dcw $$0, dtc $$1, dqj<T> $$2) {
        return dmz.a($$2, dqj.h, drs::a);
    }
}

