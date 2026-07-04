/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import java.util.function.BiConsumer;
import javax.annotation.Nullable;

public abstract class deq
extends dfy {
    public static final int a = 3;
    public static final dtt b = dts.r;

    protected abstract MapCodec<? extends deq> a();

    protected deq(dtb.d $$0) {
        super($$0);
    }

    protected abstract Iterable<exc> b(dtc var1);

    public static boolean c(dtc $$0) {
        return $$0.b(b) && ($$0.a(awe.af) || $$0.a(awe.bl)) && $$0.c(b) != false;
    }

    @Override
    protected void a(dcw $$0, dtc $$1, ewy $$2, cnp $$3) {
        if (!$$0.B && $$3.bR() && this.d($$1)) {
            deq.a((dcx)$$0, $$1, $$2.a(), true);
        }
    }

    protected boolean d(dtc $$0) {
        return $$0.c(b) == false;
    }

    @Override
    public void a(dtc $$0, dcw $$1, jd $$2, ayw $$32) {
        if (!$$0.c(b).booleanValue()) {
            return;
        }
        this.b($$0).forEach($$3 -> deq.a($$1, $$3.b($$2.u(), $$2.v(), $$2.w()), $$32));
    }

    private static void a(dcw $$0, exc $$1, ayw $$2) {
        float $$3 = $$2.i();
        if ($$3 < 0.3f) {
            $$0.a(lm.ae, $$1.c, $$1.d, $$1.e, 0.0, 0.0, 0.0);
            if ($$3 < 0.17f) {
                $$0.a($$1.c + 0.5, $$1.d + 0.5, $$1.e + 0.5, avp.dJ, avq.e, 1.0f + $$2.i(), $$2.i() * 0.7f + 0.3f, false);
            }
        }
        $$0.a(lm.aJ, $$1.c, $$1.d, $$1.e, 0.0, 0.0, 0.0);
    }

    public static void a(@Nullable cmx $$0, dtc $$1, dcx $$22, jd $$3) {
        deq.a($$22, $$1, $$3, false);
        if ($$1.b() instanceof deq) {
            ((deq)$$1.b()).b($$1).forEach($$2 -> $$22.a(lm.ae, (double)$$3.u() + $$2.a(), (double)$$3.v() + $$2.b(), (double)$$3.w() + $$2.c(), 0.0, (double)0.1f, 0.0));
        }
        $$22.a(null, $$3, avp.dL, avq.e, 1.0f, 1.0f);
        $$22.a((bsr)$$0, dxz.c, $$3);
    }

    private static void a(dcx $$0, dtc $$1, jd $$2, boolean $$3) {
        $$0.a($$2, (dtc)$$1.a(b, $$3), 11);
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dco $$3, BiConsumer<cuq, jd> $$4) {
        if ($$3.n() && $$0.c(b).booleanValue()) {
            deq.a(null, $$0, (dcx)$$1, $$2);
        }
        super.a($$0, $$1, $$2, $$3, $$4);
    }
}

