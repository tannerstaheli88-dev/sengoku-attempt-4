/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import javax.annotation.Nullable;

public class dou
extends dfk {
    public static final MapCodec<dou> a = dou.b(dou::new);
    public static final duf<dsp> b = dts.bz;
    public static final dtw c = dju.aE;
    public static final dtt d = dts.bA;

    public MapCodec<dou> a() {
        return a;
    }

    public dou(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)((dtc)((dtc)this.E.b()).a(c, ji.c)).a(b, dsp.a)).a(d, false));
    }

    /*
     * WARNING - void declaration
     */
    @Override
    public bqt a(cuq $$0, dtc $$1, dcw $$2, jd $$3, cmx $$4, bqq $$5, ewy $$6) {
        void $$10;
        void $$8;
        if ($$0.e() || $$1.c(b) != dsp.b) {
            return bqt.d;
        }
        if (!($$2 instanceof aqu)) {
            return bqt.b;
        }
        aqu $$7 = (aqu)$$2;
        dqh dqh2 = $$8.c_($$3);
        if (!(dqh2 instanceof dsk)) {
            return bqt.d;
        }
        dsk $$9 = (dsk)dqh2;
        dsk.b.a((aqu)$$8, $$3, $$1, $$10.f(), $$10.b(), $$10.c(), $$4, $$0);
        return bqt.a;
    }

    @Override
    @Nullable
    public dqh a(jd $$0, dtc $$1) {
        return new dsk($$0, $$1);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(c, b, d);
    }

    @Override
    @Nullable
    public <T extends dqh> dqi<T> a(dcw $$02, dtc $$12, dqj<T> $$22) {
        dqi<T> dqi2;
        if ($$02 instanceof aqu) {
            aqu $$32 = (aqu)$$02;
            dqi2 = dou.a($$22, dqj.R, (dcw $$1, jd $$2, dtc $$3, ? super E $$4) -> dsk.b.a($$32, $$2, $$3, $$4.f(), $$4.b(), $$4.c()));
        } else {
            dqi2 = dou.a($$22, dqj.R, (dcw $$0, jd $$1, dtc $$2, ? super E $$3) -> dsk.a.a($$0, $$1, $$2, $$3.d(), $$3.c()));
        }
        return dqi2;
    }

    @Override
    public dtc a(cyd $$0) {
        return (dtc)this.o().a(c, $$0.g().g());
    }

    @Override
    public dtc a(dtc $$0, dmm $$1) {
        return (dtc)$$0.a(c, $$1.a($$0.c(c)));
    }

    @Override
    public dtc a(dtc $$0, dkv $$1) {
        return $$0.a($$1.a($$0.c(c)));
    }

    @Override
    public dmf a_(dtc $$0) {
        return dmf.c;
    }
}

