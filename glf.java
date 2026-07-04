/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 */
import com.google.common.annotations.VisibleForTesting;

public class glf
extends gki<cjh> {
    private static final float a = 0.15f;
    private static final float g = 0.0f;
    private static final float h = 0.0f;
    private static final float i = 0.09375f;
    private final glh j;
    private final ayw k = ayw.a();

    public glf(gkj.a $$0) {
        super($$0);
        this.j = $$0.b();
        this.e = 0.15f;
        this.f = 0.75f;
    }

    @Override
    public akr a(cjh $$0) {
        return gqk.e;
    }

    @Override
    public void a(cjh $$0, float $$1, float $$2, fbi $$3, gez $$4, int $$5) {
        $$3.a();
        cuq $$6 = $$0.p();
        this.k.b((long)glf.a($$6));
        gsm $$7 = this.j.a($$6, $$0.dO(), null, $$0.an());
        boolean $$8 = $$7.b();
        float $$9 = 0.25f;
        float $$10 = ayo.a(((float)$$0.t() + $$2) / 10.0f + $$0.c) * 0.1f + 0.1f;
        float $$11 = $$7.f().a((cun)cun.h).d.y();
        $$3.a(0.0f, $$10 + 0.25f * $$11, 0.0f);
        float $$12 = $$0.a($$2);
        $$3.a(a.d.rotation($$12));
        glf.a(this.j, $$3, $$4, $$5, $$6, $$7, $$8, this.k);
        $$3.b();
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    public static int a(cuq $$0) {
        return $$0.e() ? 187 : cul.a($$0.g()) + $$0.n();
    }

    @VisibleForTesting
    static int a(int $$0) {
        if ($$0 <= 1) {
            return 1;
        }
        if ($$0 <= 16) {
            return 2;
        }
        if ($$0 <= 32) {
            return 3;
        }
        if ($$0 <= 48) {
            return 4;
        }
        return 5;
    }

    public static void a(glh $$0, fbi $$1, gez $$2, int $$3, cuq $$4, ayw $$5, dcw $$6) {
        gsm $$7 = $$0.a($$4, $$6, null, 0);
        glf.a($$0, $$1, $$2, $$3, $$4, $$7, $$7.b(), $$5);
    }

    public static void a(glh $$0, fbi $$1, gez $$2, int $$3, cuq $$4, gsm $$5, boolean $$6, ayw $$7) {
        int $$8 = glf.a($$4.H());
        float $$9 = $$5.f().h.d.x();
        float $$10 = $$5.f().h.d.y();
        float $$11 = $$5.f().h.d.z();
        if (!$$6) {
            float $$12 = -0.0f * (float)($$8 - 1) * 0.5f * $$9;
            float $$13 = -0.0f * (float)($$8 - 1) * 0.5f * $$10;
            float $$14 = -0.09375f * (float)($$8 - 1) * 0.5f * $$11;
            $$1.a($$12, $$13, $$14);
        }
        for (int $$15 = 0; $$15 < $$8; ++$$15) {
            $$1.a();
            if ($$15 > 0) {
                if ($$6) {
                    float $$16 = ($$7.i() * 2.0f - 1.0f) * 0.15f;
                    float $$17 = ($$7.i() * 2.0f - 1.0f) * 0.15f;
                    float $$18 = ($$7.i() * 2.0f - 1.0f) * 0.15f;
                    $$1.a($$16, $$17, $$18);
                } else {
                    float $$19 = ($$7.i() * 2.0f - 1.0f) * 0.15f * 0.5f;
                    float $$20 = ($$7.i() * 2.0f - 1.0f) * 0.15f * 0.5f;
                    $$1.a($$19, $$20, 0.0f);
                }
            }
            $$0.a($$4, cun.h, false, $$1, $$2, $$3, gqc.d, $$5);
            $$1.b();
            if ($$6) continue;
            $$1.a(0.0f * $$9, 0.0f * $$10, 0.09375f * $$11);
        }
    }
}

