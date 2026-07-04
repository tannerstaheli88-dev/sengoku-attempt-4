/*
 * Decompiled with CFR 0.152.
 */
public class gmy
extends glo<cpf> {
    private final gft g;

    public gmy(gkj.a $$0) {
        super($$0, fyj.bH);
        this.g = $$0.c();
    }

    @Override
    protected void a(cpf $$0, float $$1, dtc $$2, fbi $$3, gez $$4, int $$5) {
        int $$6 = $$0.C();
        if ($$6 > -1 && (float)$$6 - $$1 + 1.0f < 10.0f) {
            float $$7 = 1.0f - ((float)$$6 - $$1 + 1.0f) / 10.0f;
            $$7 = ayo.a($$7, 0.0f, 1.0f);
            $$7 *= $$7;
            $$7 *= $$7;
            float $$8 = 1.0f + $$7 * 0.3f;
            $$3.b($$8, $$8, $$8);
        }
        gmy.a(this.g, $$2, $$3, $$4, $$5, $$6 > -1 && $$6 / 5 % 2 == 0);
    }

    public static void a(gft $$0, dtc $$1, fbi $$2, gez $$3, int $$4, boolean $$5) {
        int $$7;
        if ($$5) {
            int $$6 = gqc.a(gqc.a(1.0f), 10);
        } else {
            $$7 = gqc.d;
        }
        $$0.a($$1, $$2, $$3, $$4, $$7);
    }
}

