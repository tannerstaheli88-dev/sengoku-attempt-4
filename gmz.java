/*
 * Decompiled with CFR 0.152.
 */
public class gmz
extends gki<cji> {
    private final gft a;

    public gmz(gkj.a $$0) {
        super($$0);
        this.e = 0.5f;
        this.a = $$0.c();
    }

    @Override
    public void a(cji $$0, float $$1, float $$2, fbi $$3, gez $$4, int $$5) {
        $$3.a();
        $$3.a(0.0f, 0.5f, 0.0f);
        int $$6 = $$0.t();
        if ((float)$$6 - $$2 + 1.0f < 10.0f) {
            float $$7 = 1.0f - ((float)$$6 - $$2 + 1.0f) / 10.0f;
            $$7 = ayo.a($$7, 0.0f, 1.0f);
            $$7 *= $$7;
            $$7 *= $$7;
            float $$8 = 1.0f + $$7 * 0.3f;
            $$3.b($$8, $$8, $$8);
        }
        $$3.a(a.d.rotationDegrees(-90.0f));
        $$3.a(-0.5f, -0.5f, 0.5f);
        $$3.a(a.d.rotationDegrees(90.0f));
        gmy.a(this.a, $$0.v(), $$3, $$4, $$5, $$6 / 5 % 2 == 0);
        $$3.b();
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    public akr a(cji $$0) {
        return gqk.e;
    }
}

