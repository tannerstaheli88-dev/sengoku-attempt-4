/*
 * Decompiled with CFR 0.152.
 */
public class fvo<T extends bsr>
extends fvt<T> {
    private final fyk a;
    private final fyk[] b = new fyk[9];

    public fvo(fyk $$0) {
        this.a = $$0;
        for (int $$1 = 0; $$1 < this.b.length; ++$$1) {
            this.b[$$1] = $$0.b(fvo.a($$1));
        }
    }

    private static String a(int $$0) {
        return "tentacle" + $$0;
    }

    public static fyq b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        $$1.a("body", fyp.c().a(0, 0).a(-8.0f, -8.0f, -8.0f, 16.0f, 16.0f, 16.0f), fym.a(0.0f, 17.6f, 0.0f));
        ayw $$2 = ayw.a(1660L);
        for (int $$3 = 0; $$3 < 9; ++$$3) {
            float $$4 = (((float)($$3 % 3) - (float)($$3 / 3 % 2) * 0.5f + 0.25f) / 2.0f * 2.0f - 1.0f) * 5.0f;
            float $$5 = ((float)($$3 / 3) / 2.0f * 2.0f - 1.0f) * 5.0f;
            int $$6 = $$2.a(7) + 8;
            $$1.a(fvo.a($$3), fyp.c().a(0, 0).a(-1.0f, 0.0f, -1.0f, 2.0f, $$6, 2.0f), fym.a($$4, 24.6f, $$5));
        }
        return fyq.a($$0, 64, 32);
    }

    @Override
    public void a(T $$0, float $$1, float $$2, float $$3, float $$4, float $$5) {
        for (int $$6 = 0; $$6 < this.b.length; ++$$6) {
            this.b[$$6].e = 0.2f * ayo.a($$3 * 0.3f + (float)$$6) + 0.4f;
        }
    }

    @Override
    public fyk a() {
        return this.a;
    }
}

