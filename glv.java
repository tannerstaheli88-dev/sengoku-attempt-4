/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
import com.google.common.collect.Maps;
import java.util.Map;

public class glv
extends glp<cft, fwj<cft>> {
    private static final Map<cft.a, akr> a = ad.a(Maps.newEnumMap(cft.a.class), $$0 -> {
        $$0.put(cft.a.a, akr.b("textures/entity/panda/panda.png"));
        $$0.put(cft.a.b, akr.b("textures/entity/panda/lazy_panda.png"));
        $$0.put(cft.a.c, akr.b("textures/entity/panda/worried_panda.png"));
        $$0.put(cft.a.d, akr.b("textures/entity/panda/playful_panda.png"));
        $$0.put(cft.a.e, akr.b("textures/entity/panda/brown_panda.png"));
        $$0.put(cft.a.f, akr.b("textures/entity/panda/weak_panda.png"));
        $$0.put(cft.a.g, akr.b("textures/entity/panda/aggressive_panda.png"));
    });

    public glv(gkj.a $$0) {
        super($$0, new fwj($$0.a(fyj.aG)), 0.9f);
        this.a(new gor(this, $$0.d()));
    }

    @Override
    public akr a(cft $$0) {
        return a.getOrDefault($$0.gw(), a.get(cft.a.a));
    }

    @Override
    protected void a(cft $$0, fbi $$1, float $$2, float $$3, float $$4, float $$5) {
        float $$27;
        float $$25;
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
        if ($$0.cd > 0) {
            float $$9;
            int $$6 = $$0.cd;
            int $$7 = $$6 + 1;
            float $$8 = 7.0f;
            float f2 = $$9 = $$0.o_() ? 0.3f : 0.8f;
            if ($$6 < 8) {
                float $$10 = (float)(90 * $$6) / 7.0f;
                float $$11 = (float)(90 * $$7) / 7.0f;
                float $$12 = this.a($$10, $$11, $$7, $$4, 8.0f);
                $$1.a(0.0f, ($$9 + 0.2f) * ($$12 / 90.0f), 0.0f);
                $$1.a(a.b.rotationDegrees(-$$12));
            } else if ($$6 < 16) {
                float $$13 = ((float)$$6 - 8.0f) / 7.0f;
                float $$14 = 90.0f + 90.0f * $$13;
                float $$15 = 90.0f + 90.0f * ((float)$$7 - 8.0f) / 7.0f;
                float $$16 = this.a($$14, $$15, $$7, $$4, 16.0f);
                $$1.a(0.0f, $$9 + 0.2f + ($$9 - 0.2f) * ($$16 - 90.0f) / 90.0f, 0.0f);
                $$1.a(a.b.rotationDegrees(-$$16));
            } else if ((float)$$6 < 24.0f) {
                float $$17 = ((float)$$6 - 16.0f) / 7.0f;
                float $$18 = 180.0f + 90.0f * $$17;
                float $$19 = 180.0f + 90.0f * ((float)$$7 - 16.0f) / 7.0f;
                float $$20 = this.a($$18, $$19, $$7, $$4, 24.0f);
                $$1.a(0.0f, $$9 + $$9 * (270.0f - $$20) / 90.0f, 0.0f);
                $$1.a(a.b.rotationDegrees(-$$20));
            } else if ($$6 < 32) {
                float $$21 = ((float)$$6 - 24.0f) / 7.0f;
                float $$22 = 270.0f + 90.0f * $$21;
                float $$23 = 270.0f + 90.0f * ((float)$$7 - 24.0f) / 7.0f;
                float $$24 = this.a($$22, $$23, $$7, $$4, 32.0f);
                $$1.a(0.0f, $$9 * ((360.0f - $$24) / 90.0f), 0.0f);
                $$1.a(a.b.rotationDegrees(-$$24));
            }
        }
        if (($$25 = $$0.H($$4)) > 0.0f) {
            $$1.a(0.0f, 0.8f * $$25, 0.0f);
            $$1.a(a.b.rotationDegrees(ayo.i($$25, $$0.dG(), $$0.dG() + 90.0f)));
            $$1.a(0.0f, -1.0f * $$25, 0.0f);
            if ($$0.gC()) {
                float $$26 = (float)(Math.cos((double)$$0.ai * 1.25) * Math.PI * (double)0.05f);
                $$1.a(a.d.rotationDegrees($$26));
                if ($$0.o_()) {
                    $$1.a(0.0f, 0.8f, 0.55f);
                }
            }
        }
        if (($$27 = $$0.I($$4)) > 0.0f) {
            float $$28 = $$0.o_() ? 0.5f : 1.3f;
            $$1.a(0.0f, $$28 * $$27, 0.0f);
            $$1.a(a.b.rotationDegrees(ayo.i($$27, $$0.dG(), $$0.dG() + 180.0f)));
        }
    }

    private float a(float $$0, float $$1, int $$2, float $$3, float $$4) {
        if ((float)$$2 < $$4) {
            return ayo.i($$3, $$0, $$1);
        }
        return $$0;
    }
}

