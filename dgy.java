/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import javax.annotation.Nullable;

public class dgy
extends dml
implements dna {
    public static final MapCodec<dgy> a = dgy.b(dgy::new);
    public static final dtt b = dts.C;
    protected static final float c = 6.5f;
    protected static final float d = 9.5f;
    protected static final exv e = dfy.a(6.5, 0.0, 6.5, 9.5, 16.0, 9.5);
    protected static final exv f = dfy.a(6.5, 6.5, 0.0, 9.5, 9.5, 16.0);
    protected static final exv g = dfy.a(0.0, 6.5, 6.5, 16.0, 9.5, 9.5);

    public MapCodec<dgy> a() {
        return a;
    }

    public dgy(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)((dtc)this.E.b()).a(b, false)).a(i, ji.a.b));
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        switch ((ji.a)$$0.c(i)) {
            default: {
                return g;
            }
            case c: {
                return f;
            }
            case b: 
        }
        return e;
    }

    @Override
    @Nullable
    public dtc a(cyd $$0) {
        epe $$1 = $$0.q().b_($$0.a());
        boolean $$2 = $$1.a() == epf.c;
        return (dtc)super.a($$0).a(b, $$2);
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$0.c(b).booleanValue()) {
            $$3.a($$4, epf.c, epf.c.a($$3));
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{b}).a(new duf[]{i});
    }

    @Override
    protected epe b_(dtc $$0) {
        if ($$0.c(b).booleanValue()) {
            return epf.c.a(false);
        }
        return super.b_($$0);
    }

    @Override
    protected boolean a(dtc $$0, ept $$1) {
        return false;
    }
}

