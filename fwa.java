/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;

public class fwa<T extends ckm>
extends fvt<T> {
    private static final int a = 8;
    private final fyk b;
    private final fyk[] f = new fyk[8];

    public fwa(fyk $$0) {
        this.b = $$0;
        Arrays.setAll(this.f, $$1 -> $$0.b(fwa.a($$1)));
    }

    private static String a(int $$0) {
        return "cube" + $$0;
    }

    public static fyq b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        for (int $$2 = 0; $$2 < 8; ++$$2) {
            int $$3 = 0;
            int $$4 = $$2;
            if ($$2 == 2) {
                $$3 = 24;
                $$4 = 10;
            } else if ($$2 == 3) {
                $$3 = 24;
                $$4 = 19;
            }
            $$1.a(fwa.a($$2), fyp.c().a($$3, $$4).a(-4.0f, 16 + $$2, -4.0f, 8.0f, 1.0f, 8.0f), fym.a);
        }
        $$1.a("inside_cube", fyp.c().a(0, 16).a(-2.0f, 18.0f, -2.0f, 4.0f, 4.0f, 4.0f), fym.a);
        return fyq.a($$0, 64, 32);
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3) {
        float $$4 = ayo.i($$3, ((ckm)$$0).cc, ((ckm)$$0).cb);
        if ($$4 < 0.0f) {
            $$4 = 0.0f;
        }
        for (int $$5 = 0; $$5 < this.f.length; ++$$5) {
            this.f[$$5].c = (float)(-(4 - $$5)) * $$4 * 1.7f;
        }
    }

    @Override
    public fyk a() {
        return this.b;
    }
}

