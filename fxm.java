/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;

public class fxm<T extends bsr>
extends fvt<T> {
    private final fyk[] a = new fyk[8];
    private final fyk b;

    public fxm(fyk $$0) {
        this.b = $$0;
        Arrays.setAll(this.a, $$1 -> $$0.b(fxm.a($$1)));
    }

    private static String a(int $$0) {
        return "tentacle" + $$0;
    }

    public static fyq b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        fyo $$2 = new fyo(0.02f);
        int $$3 = -16;
        $$1.a("body", fyp.c().a(0, 0).a(-6.0f, -8.0f, -6.0f, 12.0f, 16.0f, 12.0f, $$2), fym.a(0.0f, 8.0f, 0.0f));
        int $$4 = 8;
        fyp $$5 = fyp.c().a(48, 0).a(-1.0f, 0.0f, -1.0f, 2.0f, 18.0f, 2.0f);
        for (int $$6 = 0; $$6 < 8; ++$$6) {
            double $$7 = (double)$$6 * Math.PI * 2.0 / 8.0;
            float $$8 = (float)Math.cos($$7) * 5.0f;
            float $$9 = 15.0f;
            float $$10 = (float)Math.sin($$7) * 5.0f;
            $$7 = (double)$$6 * Math.PI * -2.0 / 8.0 + 1.5707963267948966;
            float $$11 = (float)$$7;
            $$1.a(fxm.a($$6), $$5, fym.a($$8, 15.0f, $$10, 0.0f, $$11, 0.0f));
        }
        return fyq.a($$0, 64, 32);
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        for (fyk $$6 : this.a) {
            $$6.e = $$3;
        }
    }

    @Override
    public fyk a() {
        return this.b;
    }
}

