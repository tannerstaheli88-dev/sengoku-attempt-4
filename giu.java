/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
import com.google.common.collect.Maps;
import java.util.Locale;
import java.util.Map;

public class giu
implements gim.a {
    private final Map<Integer, eps> a = Maps.newHashMap();
    private final Map<Integer, Float> b = Maps.newHashMap();
    private final Map<Integer, Long> c = Maps.newHashMap();
    private static final long d = 5000L;
    private static final float e = 80.0f;
    private static final boolean f = true;
    private static final boolean g = false;
    private static final boolean h = false;
    private static final boolean i = true;
    private static final boolean j = true;
    private static final float k = 0.02f;

    public void a(int $$0, eps $$1, float $$2) {
        this.a.put($$0, $$1);
        this.c.put($$0, ad.c());
        this.b.put($$0, Float.valueOf($$2));
    }

    @Override
    public void a(fbi $$0, gez $$1, double $$2, double $$3, double $$4) {
        if (this.a.isEmpty()) {
            return;
        }
        long $$5 = ad.c();
        for (Integer $$6 : this.a.keySet()) {
            eps $$7 = this.a.get($$6);
            float $$8 = this.b.get($$6).floatValue();
            giu.a($$0, $$1, $$7, $$8, true, true, $$2, $$3, $$4);
        }
        for (Integer $$9 : this.c.keySet().toArray(new Integer[0])) {
            if ($$5 - this.c.get($$9) <= 5000L) continue;
            this.a.remove($$9);
            this.c.remove($$9);
        }
    }

    public static void a(fbi $$0, gez $$1, eps $$2, float $$3, boolean $$4, boolean $$5, double $$6, double $$7, double $$8) {
        giu.a($$0, $$1.getBuffer(gfh.a(6.0)), $$2, $$6, $$7, $$8);
        jd $$9 = $$2.l();
        if (giu.a($$9, $$6, $$7, $$8) <= 80.0f) {
            gim.a($$0, $$1, new ewx((float)$$9.u() + 0.25f, (float)$$9.v() + 0.25f, (double)$$9.w() + 0.25, (float)$$9.u() + 0.75f, (float)$$9.v() + 0.75f, (float)$$9.w() + 0.75f).d(-$$6, -$$7, -$$8), 0.0f, 1.0f, 0.0f, 0.5f);
            for (int $$10 = 0; $$10 < $$2.e(); ++$$10) {
                epq $$11 = $$2.a($$10);
                if (!(giu.a($$11.a(), $$6, $$7, $$8) <= 80.0f)) continue;
                float $$12 = $$10 == $$2.f() ? 1.0f : 0.0f;
                float $$13 = $$10 == $$2.f() ? 0.0f : 1.0f;
                gim.a($$0, $$1, new ewx((float)$$11.a + 0.5f - $$3, (float)$$11.b + 0.01f * (float)$$10, (float)$$11.c + 0.5f - $$3, (float)$$11.a + 0.5f + $$3, (float)$$11.b + 0.25f + 0.01f * (float)$$10, (float)$$11.c + 0.5f + $$3).d(-$$6, -$$7, -$$8), $$12, 0.0f, $$13, 0.5f);
            }
        }
        eps.a $$14 = $$2.k();
        if ($$4 && $$14 != null) {
            for (epq $$15 : $$14.b()) {
                if (!(giu.a($$15.a(), $$6, $$7, $$8) <= 80.0f)) continue;
                gim.a($$0, $$1, new ewx((float)$$15.a + 0.5f - $$3 / 2.0f, (float)$$15.b + 0.01f, (float)$$15.c + 0.5f - $$3 / 2.0f, (float)$$15.a + 0.5f + $$3 / 2.0f, (double)$$15.b + 0.1, (float)$$15.c + 0.5f + $$3 / 2.0f).d(-$$6, -$$7, -$$8), 1.0f, 0.8f, 0.8f, 0.5f);
            }
            for (epq $$16 : $$14.a()) {
                if (!(giu.a($$16.a(), $$6, $$7, $$8) <= 80.0f)) continue;
                gim.a($$0, $$1, new ewx((float)$$16.a + 0.5f - $$3 / 2.0f, (float)$$16.b + 0.01f, (float)$$16.c + 0.5f - $$3 / 2.0f, (float)$$16.a + 0.5f + $$3 / 2.0f, (double)$$16.b + 0.1, (float)$$16.c + 0.5f + $$3 / 2.0f).d(-$$6, -$$7, -$$8), 0.8f, 1.0f, 1.0f, 0.5f);
            }
        }
        if ($$5) {
            for (int $$17 = 0; $$17 < $$2.e(); ++$$17) {
                epq $$18 = $$2.a($$17);
                if (!(giu.a($$18.a(), $$6, $$7, $$8) <= 80.0f)) continue;
                gim.a($$0, $$1, String.valueOf((Object)$$18.l), (double)$$18.a + 0.5, (double)$$18.b + 0.75, (double)$$18.c + 0.5, -1, 0.02f, true, 0.0f, true);
                gim.a($$0, $$1, String.format(Locale.ROOT, "%.2f", Float.valueOf($$18.k)), (double)$$18.a + 0.5, (double)$$18.b + 0.25, (double)$$18.c + 0.5, -1, 0.02f, true, 0.0f, true);
            }
        }
    }

    public static void a(fbi $$0, fbm $$1, eps $$2, double $$3, double $$4, double $$5) {
        for (int $$6 = 0; $$6 < $$2.e(); ++$$6) {
            epq $$7 = $$2.a($$6);
            if (giu.a($$7.a(), $$3, $$4, $$5) > 80.0f) continue;
            float $$8 = (float)$$6 / (float)$$2.e() * 0.33f;
            int $$9 = $$6 == 0 ? 0 : ayo.h($$8, 0.9f, 0.9f);
            int $$10 = $$9 >> 16 & 0xFF;
            int $$11 = $$9 >> 8 & 0xFF;
            int $$12 = $$9 & 0xFF;
            $$1.a($$0.c(), (float)((double)$$7.a - $$3 + 0.5), (float)((double)$$7.b - $$4 + 0.5), (float)((double)$$7.c - $$5 + 0.5)).a($$10, $$11, $$12, 255);
        }
    }

    private static float a(jd $$0, double $$1, double $$2, double $$3) {
        return (float)(Math.abs((double)$$0.u() - $$1) + Math.abs((double)$$0.v() - $$2) + Math.abs((double)$$0.w() - $$3));
    }
}

