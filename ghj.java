/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;

public class ghj
extends ghn {
    private static final String a = "plank";
    private static final String b = "vChains";
    private static final String c = "normalChains";
    private static final String d = "chainL1";
    private static final String e = "chainL2";
    private static final String f = "chainR1";
    private static final String g = "chainR2";
    private static final String h = "board";
    private static final float i = 1.0f;
    private static final float j = 0.9f;
    private static final exc k = new exc(0.0, -0.32f, 0.073f);
    private final Map<dup, a> l = (Map)dup.a().collect(ImmutableMap.toImmutableMap($$0 -> $$0, $$1 -> new a($$02.a(fyj.b($$1)))));

    public ghj(gha.a $$02) {
        super($$02);
    }

    @Override
    public float b() {
        return 1.0f;
    }

    @Override
    public float c() {
        return 0.9f;
    }

    @Override
    public void a(drs $$0, float $$1, fbi $$2, gez $$3, int $$4, int $$5) {
        dtc $$6 = $$0.n();
        dmz $$7 = (dmz)$$6.b();
        dup $$8 = dmz.a($$7);
        a $$9 = this.l.get($$8);
        $$9.a($$6);
        this.a($$0, $$2, $$3, $$4, $$5, $$6, $$7, $$8, $$9);
    }

    @Override
    void a(fbi $$0, float $$1, dtc $$2) {
        $$0.a(0.5, 0.9375, 0.5);
        $$0.a(a.d.rotationDegrees($$1));
        $$0.a(0.0f, -0.3125f, 0.0f);
    }

    @Override
    void a(fbi $$0, int $$1, int $$2, fwg $$3, fbm $$4) {
        a $$5 = (a)$$3;
        $$5.a.a($$0, $$4, $$1, $$2);
    }

    @Override
    gsq a(dup $$0) {
        return gfo.b($$0);
    }

    @Override
    exc d() {
        return k;
    }

    public static fyq e() {
        fys $$0 = new fys();
        fyt $$1 = $$0.a();
        $$1.a(h, fyp.c().a(0, 12).a(-7.0f, 0.0f, -1.0f, 14.0f, 10.0f, 2.0f), fym.a);
        $$1.a(a, fyp.c().a(0, 0).a(-8.0f, -6.0f, -2.0f, 16.0f, 2.0f, 4.0f), fym.a);
        fyt $$2 = $$1.a(c, fyp.c(), fym.a);
        $$2.a(d, fyp.c().a(0, 6).a(-1.5f, 0.0f, 0.0f, 3.0f, 6.0f, 0.0f), fym.a(-5.0f, -6.0f, 0.0f, 0.0f, -0.7853982f, 0.0f));
        $$2.a(e, fyp.c().a(6, 6).a(-1.5f, 0.0f, 0.0f, 3.0f, 6.0f, 0.0f), fym.a(-5.0f, -6.0f, 0.0f, 0.0f, 0.7853982f, 0.0f));
        $$2.a(f, fyp.c().a(0, 6).a(-1.5f, 0.0f, 0.0f, 3.0f, 6.0f, 0.0f), fym.a(5.0f, -6.0f, 0.0f, 0.0f, -0.7853982f, 0.0f));
        $$2.a(g, fyp.c().a(6, 6).a(-1.5f, 0.0f, 0.0f, 3.0f, 6.0f, 0.0f), fym.a(5.0f, -6.0f, 0.0f, 0.0f, 0.7853982f, 0.0f));
        $$1.a(b, fyp.c().a(14, 6).a(-6.0f, -6.0f, 0.0f, 12.0f, 6.0f, 0.0f), fym.a);
        return fyq.a($$0, 64, 32);
    }

    public static final class a
    extends fwg {
        public final fyk a;
        public final fyk b;
        public final fyk c;
        public final fyk d;

        public a(fyk $$0) {
            super(gfh::e);
            this.a = $$0;
            this.b = $$0.b(ghj.a);
            this.d = $$0.b(ghj.c);
            this.c = $$0.b(ghj.b);
        }

        public void a(dtc $$0) {
            boolean $$1;
            this.b.k = $$1 = !($$0.b() instanceof dgx);
            this.c.k = false;
            this.d.k = true;
            if (!$$1) {
                boolean $$2 = $$0.c(dts.a);
                this.d.k = !$$2;
                this.c.k = $$2;
            }
        }

        @Override
        public void a(fbi $$0, fbm $$1, int $$2, int $$3, int $$4) {
            this.a.a($$0, $$1, $$2, $$3, $$4);
        }
    }
}

