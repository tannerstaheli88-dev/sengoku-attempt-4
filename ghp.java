/*
 * Decompiled with CFR 0.152.
 */
public class ghp
implements ggz<drw> {
    private final gkh a;

    public ghp(gha.a $$0) {
        this.a = $$0.c();
    }

    @Override
    public void a(drw $$0, float $$1, fbi $$2, gez $$3, int $$4, int $$5) {
        dcw $$6 = $$0.i();
        if ($$6 == null) {
            return;
        }
        dby $$7 = $$0.c();
        bsr $$8 = $$7.b($$6, $$0.aD_());
        if ($$8 != null) {
            ghp.a($$1, $$2, $$3, $$4, $$8, this.a, $$7.b(), $$7.a());
        }
    }

    public static void a(float $$0, fbi $$1, gez $$2, int $$3, bsr $$4, gkh $$5, double $$6, double $$7) {
        $$1.a();
        $$1.a(0.5f, 0.0f, 0.5f);
        float $$8 = 0.53125f;
        float $$9 = Math.max($$4.dj(), $$4.dk());
        if ((double)$$9 > 1.0) {
            $$8 /= $$9;
        }
        $$1.a(0.0f, 0.4f, 0.0f);
        $$1.a(a.d.rotationDegrees((float)ayo.d((double)$$0, $$6, $$7) * 10.0f));
        $$1.a(0.0f, -0.2f, 0.0f);
        $$1.a(a.b.rotationDegrees(-30.0f));
        $$1.b($$8, $$8, $$8);
        $$5.a($$4, 0.0, 0.0, 0.0, 0.0f, $$0, $$1, $$2, $$3);
        $$1.b();
    }
}

