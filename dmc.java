/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import javax.annotation.Nullable;

public class dmc
extends dfy {
    public static final MapCodec<dmc> a = dmc.b(dmc::new);
    public static final dtt b = dmd.d;

    public MapCodec<dmc> a() {
        return a;
    }

    public dmc(dtb.d $$0) {
        super($$0);
        this.k((dtc)this.o().a(b, false));
    }

    @Override
    @Nullable
    public dtc a(cyd $$0) {
        return (dtc)this.o().a(b, $$0.q().C($$0.a()));
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dfy $$3, jd $$4, boolean $$5) {
        if ($$1.B) {
            return;
        }
        boolean $$6 = $$0.c(b);
        if ($$6 != $$1.C($$2)) {
            if ($$6) {
                $$1.a($$2, (dfy)this, 4);
            } else {
                $$1.a($$2, (dtc)$$0.a(b), 2);
            }
        }
    }

    @Override
    protected void a(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        if ($$0.c(b).booleanValue() && !$$1.C($$2)) {
            $$1.a($$2, (dtc)$$0.a(b), 2);
        }
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{b});
    }
}

