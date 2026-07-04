/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class dlf
extends dgh {
    public static final MapCodec<dlf> a = dlf.b(dlf::new);
    public static final int b = 3;
    public static final duc c = dts.as;
    private static final exv[] d = new exv[]{dfy.a(0.0, 0.0, 0.0, 16.0, 5.0, 16.0), dfy.a(0.0, 0.0, 0.0, 16.0, 8.0, 16.0), dfy.a(0.0, 0.0, 0.0, 16.0, 11.0, 16.0), dfy.a(0.0, 0.0, 0.0, 16.0, 14.0, 16.0)};

    public MapCodec<dlf> a() {
        return a;
    }

    protected dlf(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)this.E.b()).a(c, 0));
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return d[$$0.c(c)];
    }

    @Override
    protected boolean b(dtc $$0, dcc $$1, jd $$2) {
        return $$0.a(dga.dW);
    }

    @Override
    protected boolean d_(dtc $$0) {
        return $$0.c(c) < 3;
    }

    @Override
    protected void b(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        int $$4 = $$0.c(c);
        if ($$4 < 3 && $$3.a(10) == 0) {
            $$0 = (dtc)$$0.a(c, $$4 + 1);
            $$1.a($$2, $$0, 2);
        }
    }

    @Override
    public cuq a(dcz $$0, jd $$1, dtc $$2) {
        return new cuq(cut.sj);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{c});
    }
}

