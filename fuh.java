/*
 * Decompiled with CFR 0.152.
 */
public class fuh {
    public static void a(fyk $$0, fyk $$1, fyk $$2, boolean $$3) {
        fyk $$4 = $$3 ? $$0 : $$1;
        fyk $$5 = $$3 ? $$1 : $$0;
        $$4.f = ($$3 ? -0.3f : 0.3f) + $$2.f;
        $$5.f = ($$3 ? 0.6f : -0.6f) + $$2.f;
        $$4.e = -1.5707964f + $$2.e + 0.1f;
        $$5.e = -1.5f + $$2.e;
    }

    public static void a(fyk $$0, fyk $$1, btn $$2, boolean $$3) {
        fyk $$4 = $$3 ? $$0 : $$1;
        fyk $$5 = $$3 ? $$1 : $$0;
        $$4.f = $$3 ? -0.8f : 0.8f;
        $$5.e = $$4.e = -0.97079635f;
        float $$6 = ctc.b($$2.ft(), $$2);
        float $$7 = ayo.a((float)$$2.fv(), 0.0f, $$6);
        float $$8 = $$7 / $$6;
        $$5.f = ayo.i($$8, 0.4f, 0.85f) * (float)($$3 ? 1 : -1);
        $$5.e = ayo.i($$8, $$5.e, -1.5707964f);
    }

    public static <T extends btp> void a(fyk $$0, fyk $$1, T $$2, float $$3, float $$4) {
        float $$5 = ayo.a($$3 * (float)Math.PI);
        float $$6 = ayo.a((1.0f - (1.0f - $$3) * (1.0f - $$3)) * (float)Math.PI);
        $$0.g = 0.0f;
        $$1.g = 0.0f;
        $$0.f = 0.15707964f;
        $$1.f = -0.15707964f;
        if ($$2.fq() == btg.b) {
            $$0.e = -1.8849558f + ayo.b($$4 * 0.09f) * 0.15f;
            $$1.e = -0.0f + ayo.b($$4 * 0.19f) * 0.5f;
            $$0.e += $$5 * 2.2f - $$6 * 0.4f;
            $$1.e += $$5 * 1.2f - $$6 * 0.4f;
        } else {
            $$0.e = -0.0f + ayo.b($$4 * 0.19f) * 0.5f;
            $$1.e = -1.8849558f + ayo.b($$4 * 0.09f) * 0.15f;
            $$0.e += $$5 * 1.2f - $$6 * 0.4f;
            $$1.e += $$5 * 2.2f - $$6 * 0.4f;
        }
        fuh.a($$0, $$1, $$4);
    }

    public static void a(fyk $$0, float $$1, float $$2) {
        $$0.g += $$2 * (ayo.b($$1 * 0.09f) * 0.05f + 0.05f);
        $$0.e += $$2 * (ayo.a($$1 * 0.067f) * 0.05f);
    }

    public static void a(fyk $$0, fyk $$1, float $$2) {
        fuh.a($$0, $$2, 1.0f);
        fuh.a($$1, $$2, -1.0f);
    }

    public static void a(fyk $$0, fyk $$1, boolean $$2, float $$3, float $$4) {
        float $$7;
        float $$5 = ayo.a($$3 * (float)Math.PI);
        float $$6 = ayo.a((1.0f - (1.0f - $$3) * (1.0f - $$3)) * (float)Math.PI);
        $$1.g = 0.0f;
        $$0.g = 0.0f;
        $$1.f = -(0.1f - $$5 * 0.6f);
        $$0.f = 0.1f - $$5 * 0.6f;
        $$1.e = $$7 = (float)(-Math.PI) / ($$2 ? 1.5f : 2.25f);
        $$0.e = $$7;
        $$1.e += $$5 * 1.2f - $$6 * 0.4f;
        $$0.e += $$5 * 1.2f - $$6 * 0.4f;
        fuh.a($$1, $$0, $$4);
    }
}

