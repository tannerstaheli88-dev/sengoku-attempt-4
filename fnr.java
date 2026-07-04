/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 */
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;

public class fnr
extends fod {
    private static final long a = 2000L;
    private final arh b;
    private long c = -1L;
    private boolean r;
    private static final Object2IntMap<dvz> s = (Object2IntMap)ad.a(new Object2IntOpenHashMap(), (? super T $$0) -> {
        $$0.defaultReturnValue(0);
        $$0.put((Object)dvz.c, 0x545454);
        $$0.put((Object)dvz.d, 0x999999);
        $$0.put((Object)dvz.e, 6250897);
        $$0.put((Object)dvz.f, 8434258);
        $$0.put((Object)dvz.g, 0xD1D1D1);
        $$0.put((Object)dvz.h, 7497737);
        $$0.put((Object)dvz.i, 3159410);
        $$0.put((Object)dvz.j, 2213376);
        $$0.put((Object)dvz.k, 0xCCCCCC);
        $$0.put((Object)dvz.l, 16769184);
        $$0.put((Object)dvz.m, 15884384);
        $$0.put((Object)dvz.n, 0xFFFFFF);
    });

    public fnr(arh $$0) {
        super(fgg.a);
        this.b = $$0;
    }

    @Override
    public boolean aJ_() {
        return false;
    }

    @Override
    protected boolean aS_() {
        return false;
    }

    @Override
    public void j() {
        this.r = true;
        this.d(true);
    }

    @Override
    protected void b(fmi $$0) {
        if (this.r) {
            $$0.a(fmh.a, (wz)wz.c("narrator.loading.done"));
        } else {
            $$0.a(fmh.a, this.m());
        }
    }

    private wz m() {
        return wz.a("loading.progress", ayo.a(this.b.f(), 0, 100));
    }

    @Override
    public void a(fhz $$0, int $$1, int $$2, float $$3) {
        super.a($$0, $$1, $$2, $$3);
        long $$4 = ad.c();
        if ($$4 - this.c > 2000L) {
            this.c = $$4;
            this.d(true);
        }
        int $$5 = this.m / 2;
        int $$6 = this.n / 2;
        fnr.a($$0, this.b, $$5, $$6, 2, 0);
        int $$7 = this.b.e() + this.o.b + 2;
        $$0.a(this.o, this.m(), $$5, $$6 - $$7, 0xFFFFFF);
    }

    public static void a(fhz $$0, arh $$1, int $$2, int $$3, int $$4, int $$5) {
        int $$6 = $$4 + $$5;
        int $$7 = $$1.d();
        int $$8 = $$7 * $$6 - $$5;
        int $$9 = $$1.e();
        int $$10 = $$9 * $$6 - $$5;
        int $$11 = $$2 - $$10 / 2;
        int $$12 = $$3 - $$10 / 2;
        int $$13 = $$8 / 2 + 1;
        int $$14 = -16772609;
        $$0.a(() -> {
            if ($$5 != 0) {
                $$0.a($$2 - $$13, $$3 - $$13, $$2 - $$13 + 1, $$3 + $$13, -16772609);
                $$0.a($$2 + $$13 - 1, $$3 - $$13, $$2 + $$13, $$3 + $$13, -16772609);
                $$0.a($$2 - $$13, $$3 - $$13, $$2 + $$13, $$3 - $$13 + 1, -16772609);
                $$0.a($$2 - $$13, $$3 + $$13 - 1, $$2 + $$13, $$3 + $$13, -16772609);
            }
            for (int $$11 = 0; $$11 < $$9; ++$$11) {
                for (int $$12 = 0; $$12 < $$9; ++$$12) {
                    dvz $$13 = $$1.a($$11, $$12);
                    int $$14 = $$11 + $$11 * $$6;
                    int $$15 = $$12 + $$12 * $$6;
                    $$0.a($$14, $$15, $$14 + $$4, $$15 + $$4, s.getInt((Object)$$13) | 0xFF000000);
                }
            }
        });
    }
}

