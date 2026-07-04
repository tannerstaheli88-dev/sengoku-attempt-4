/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class dhm
extends dfy {
    public static final MapCodec<dhm> a = dhm.b(dhm::new);
    public static final dtt b = dts.w;
    public static final dtt c = dts.r;

    protected MapCodec<? extends dhm> a() {
        return a;
    }

    public dhm(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)this.o().a(c, false)).a(b, false));
    }

    @Override
    protected void b(dtc $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
        if ($$3.b() != $$0.b() && $$1 instanceof aqu) {
            aqu $$5 = (aqu)$$1;
            this.a($$0, $$5, $$2);
        }
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dfy $$3, jd $$4, boolean $$5) {
        if ($$1 instanceof aqu) {
            aqu $$6 = (aqu)$$1;
            this.a($$0, $$6, $$2);
        }
    }

    public void a(dtc $$0, aqu $$1, jd $$2) {
        boolean $$3 = $$1.C($$2);
        if ($$3 == $$0.c(b)) {
            return;
        }
        dtc $$4 = $$0;
        if (!$$0.c(b).booleanValue()) {
            $$1.a(null, $$2, ($$4 = (dtc)$$4.a(c)).c(c) != false ? avp.fG : avp.fH, avq.e);
        }
        $$1.a($$2, (dtc)$$4.a(b, $$3), 3);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(c, b);
    }

    @Override
    protected boolean c_(dtc $$0) {
        return true;
    }

    @Override
    protected int a(dtc $$0, dcw $$1, jd $$2) {
        return $$1.a_($$2).c(c) != false ? 15 : 0;
    }
}

