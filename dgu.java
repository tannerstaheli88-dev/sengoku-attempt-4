/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.function.ToIntFunction;
import javax.annotation.Nullable;

public interface dgu {
    public static final exv t_ = dfy.a(1.0, 0.0, 1.0, 15.0, 16.0, 15.0);
    public static final dtt u_ = dts.D;

    public static bqr a(@Nullable bsr $$0, dtc $$1, dcw $$2, jd $$3) {
        if ($$1.c(u_).booleanValue()) {
            dfy.a($$2, $$3, new cuq(cut.wv, 1));
            float $$4 = ayo.b($$2.z, 0.8f, 1.2f);
            $$2.a(null, $$3, avp.ee, avq.e, 1.0f, $$4);
            dtc $$5 = (dtc)$$1.a(u_, false);
            $$2.a($$3, $$5, 2);
            $$2.a(dxz.c, $$3, dxz.a.a($$0, $$5));
            return bqr.a($$2.B);
        }
        return bqr.e;
    }

    public static boolean h_(dtc $$0) {
        return $$0.b(u_) && $$0.c(u_) != false;
    }

    public static ToIntFunction<dtc> i_(int $$0) {
        return $$1 -> $$1.c(dts.D) != false ? $$0 : 0;
    }
}

