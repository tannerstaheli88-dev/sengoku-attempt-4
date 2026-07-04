/*
 * Decompiled with CFR 0.152.
 */
public class ggx
implements ggz<dqf> {
    public static final gsq a = new gsq(gqk.e, akr.b("entity/bell/bell_body"));
    private static final String b = "bell_body";
    private final fyk c;

    public ggx(gha.a $$0) {
        fyk $$1 = $$0.a(fyj.l);
        this.c = $$1.b(b);
    }

    public static fyq b() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        fyt $$2 = $$1.a(b, fyp.c().a(0, 0).a(-3.0f, -6.0f, -3.0f, 6.0f, 7.0f, 6.0f), fym.a(8.0f, 12.0f, 8.0f));
        $$2.a("bell_base", fyp.c().a(0, 13).a(4.0f, 4.0f, 4.0f, 8.0f, 2.0f, 8.0f), fym.a(-8.0f, -12.0f, -8.0f));
        return fyq.a($$0, 32, 32);
    }

    @Override
    public void a(dqf $$0, float $$1, fbi $$2, gez $$3, int $$4, int $$5) {
        float $$6 = (float)$$0.a + $$1;
        float $$7 = 0.0f;
        float $$8 = 0.0f;
        if ($$0.b) {
            float $$9 = ayo.a($$6 / (float)Math.PI) / (4.0f + $$6 / 3.0f);
            if ($$0.c == ji.c) {
                $$7 = -$$9;
            } else if ($$0.c == ji.d) {
                $$7 = $$9;
            } else if ($$0.c == ji.f) {
                $$8 = -$$9;
            } else if ($$0.c == ji.e) {
                $$8 = $$9;
            }
        }
        this.c.e = $$7;
        this.c.g = $$8;
        fbm $$10 = a.a($$3, gfh::c);
        this.c.a($$2, $$10, $$4, $$5);
    }
}

