/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.serialization.MapCodec
 */
import com.google.common.collect.Lists;
import com.mojang.serialization.MapCodec;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

public class dmd
extends dfo {
    public static final MapCodec<dmd> c = dmd.b(dmd::new);
    public static final dtt d = dts.r;
    private static final Map<dcc, List<a>> h = new WeakHashMap<dcc, List<a>>();
    public static final int e = 60;
    public static final int f = 8;
    public static final int g = 160;
    private static final int i = 2;

    public MapCodec<? extends dmd> a() {
        return c;
    }

    protected dmd(dtb.d $$0) {
        super($$0);
        this.k((dtc)((dtc)this.E.b()).a(d, true));
    }

    @Override
    protected void b(dtc $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
        for (ji $$5 : ji.values()) {
            $$1.a($$2.a($$5), this);
        }
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
        if ($$4) {
            return;
        }
        for (ji $$5 : ji.values()) {
            $$1.a($$2.a($$5), this);
        }
    }

    @Override
    protected int a(dtc $$0, dcc $$1, jd $$2, ji $$3) {
        if ($$0.c(d).booleanValue() && ji.b != $$3) {
            return 15;
        }
        return 0;
    }

    protected boolean a(dcw $$0, jd $$1, dtc $$2) {
        return $$0.b($$1.e(), ji.a);
    }

    @Override
    protected void a(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        boolean $$4 = this.a((dcw)$$1, $$2, $$0);
        List<a> $$5 = h.get($$1);
        while ($$5 != null && !$$5.isEmpty() && $$1.Z() - $$5.get((int)0).b > 60L) {
            $$5.remove(0);
        }
        if ($$0.c(d).booleanValue()) {
            if ($$4) {
                $$1.a($$2, (dtc)$$0.a(d, false), 3);
                if (dmd.a((dcw)$$1, $$2, true)) {
                    $$1.c(1502, $$2, 0);
                    $$1.a($$2, $$1.a_($$2).b(), 160);
                }
            }
        } else if (!$$4 && !dmd.a((dcw)$$1, $$2, false)) {
            $$1.a($$2, (dtc)$$0.a(d, true), 3);
        }
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dfy $$3, jd $$4, boolean $$5) {
        if ($$0.c(d).booleanValue() == this.a($$1, $$2, $$0) && !$$1.P().b($$2, this)) {
            $$1.a($$2, (dfy)this, 2);
        }
    }

    @Override
    protected int b(dtc $$0, dcc $$1, jd $$2, ji $$3) {
        if ($$3 == ji.a) {
            return $$0.b($$1, $$2, $$3);
        }
        return 0;
    }

    @Override
    protected boolean e_(dtc $$0) {
        return true;
    }

    @Override
    public void a(dtc $$0, dcw $$1, jd $$2, ayw $$3) {
        if (!$$0.c(d).booleanValue()) {
            return;
        }
        double $$4 = (double)$$2.u() + 0.5 + ($$3.j() - 0.5) * 0.2;
        double $$5 = (double)$$2.v() + 0.7 + ($$3.j() - 0.5) * 0.2;
        double $$6 = (double)$$2.w() + 0.5 + ($$3.j() - 0.5) * 0.2;
        $$1.a(lh.b, $$4, $$5, $$6, 0.0, 0.0, 0.0);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{d});
    }

    private static boolean a(dcw $$02, jd $$1, boolean $$2) {
        List $$3 = h.computeIfAbsent($$02, $$0 -> Lists.newArrayList());
        if ($$2) {
            $$3.add(new a($$1.j(), $$02.Z()));
        }
        int $$4 = 0;
        for (a $$5 : $$3) {
            if (!$$5.a.equals($$1) || ++$$4 < 8) continue;
            return true;
        }
        return false;
    }

    public static class a {
        final jd a;
        final long b;

        public a(jd $$0, long $$1) {
            this.a = $$0;
            this.b = $$1;
        }
    }
}

