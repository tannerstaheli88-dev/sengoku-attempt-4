/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class dog
extends dfy {
    public static final MapCodec<dog> a = dog.b(dog::new);
    private static final duc b = dts.aT;
    private static final int c = 20;
    private static final int d = 8;

    public MapCodec<dog> a() {
        return a;
    }

    public dog(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)this.E.b()).a(b, 0));
    }

    @Override
    protected void a(dcw $$0, dtc $$1, ewy $$2, cnp $$3) {
        int $$4 = dog.a((dcx)$$0, $$1, $$2, $$3);
        bsr $$5 = $$3.s();
        if ($$5 instanceof aqv) {
            aqv $$6 = (aqv)$$5;
            $$6.a(avz.aE);
            an.M.a($$6, $$3, $$2.e(), $$4);
        }
    }

    private static int a(dcx $$0, dtc $$1, ewy $$2, bsr $$3) {
        int $$5;
        int $$4 = dog.a($$2, $$2.e());
        int n2 = $$5 = $$3 instanceof cnd ? 20 : 8;
        if (!$$0.P().a($$2.a(), $$1.b())) {
            dog.a($$0, $$1, $$4, $$2.a(), $$5);
        }
        return $$4;
    }

    private static int a(ewy $$0, exc $$1) {
        double $$9;
        ji $$2 = $$0.b();
        double $$3 = Math.abs(ayo.e($$1.c) - 0.5);
        double $$4 = Math.abs(ayo.e($$1.d) - 0.5);
        double $$5 = Math.abs(ayo.e($$1.e) - 0.5);
        ji.a $$6 = $$2.o();
        if ($$6 == ji.a.b) {
            double $$7 = Math.max($$3, $$5);
        } else if ($$6 == ji.a.c) {
            double $$8 = Math.max($$3, $$4);
        } else {
            $$9 = Math.max($$4, $$5);
        }
        return Math.max(1, ayo.c(15.0 * ayo.a((0.5 - $$9) / 0.5, 0.0, 1.0)));
    }

    private static void a(dcx $$0, dtc $$1, int $$2, jd $$3, int $$4) {
        $$0.a($$3, (dtc)$$1.a(b, $$2), 3);
        $$0.a($$3, $$1.b(), $$4);
    }

    @Override
    protected void a(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        if ($$0.c(b) != 0) {
            $$1.a($$2, (dtc)$$0.a(b, 0), 3);
        }
    }

    @Override
    protected int a(dtc $$0, dcc $$1, jd $$2, ji $$3) {
        return $$0.c(b);
    }

    @Override
    protected boolean e_(dtc $$0) {
        return true;
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{b});
    }

    @Override
    protected void b(dtc $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
        if ($$1.x_() || $$0.a($$3.b())) {
            return;
        }
        if ($$0.c(b) > 0 && !$$1.P().a($$2, this)) {
            $$1.a($$2, (dtc)$$0.a(b, 0), 18);
        }
    }
}

