/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.Lists;
import com.mojang.logging.LogUtils;
import java.util.List;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public abstract class glk<T extends btn, M extends fvk<T>>
extends gki<T>
implements gmf<T, M> {
    private static final Logger a = LogUtils.getLogger();
    private static final float i = 0.1f;
    protected M g;
    protected final List<gov<T, M>> h = Lists.newArrayList();

    public glk(gkj.a $$0, M $$1, float $$2) {
        super($$0);
        this.g = $$1;
        this.e = $$2;
    }

    protected final boolean a(gov<T, M> $$0) {
        return this.h.add($$0);
    }

    @Override
    public M a() {
        return this.g;
    }

    @Override
    public void a(T $$0, float $$1, float $$2, fbi $$3, gez $$4, int $$5) {
        ji $$12;
        bsr bsr2;
        $$3.a();
        ((fvk)this.g).c = this.d($$0, $$2);
        ((fvk)this.g).d = ((bsr)$$0).bS();
        ((fvk)this.g).e = ((btn)$$0).o_();
        float $$6 = ayo.j($$2, ((btn)$$0).aZ, ((btn)$$0).aY);
        float $$7 = ayo.j($$2, ((btn)$$0).bb, ((btn)$$0).ba);
        float $$8 = $$7 - $$6;
        if (((bsr)$$0).bS() && (bsr2 = ((bsr)$$0).dc()) instanceof btn) {
            btn $$9 = (btn)bsr2;
            $$6 = ayo.j($$2, $$9.aZ, $$9.aY);
            $$8 = $$7 - $$6;
            float $$10 = ayo.g($$8);
            if ($$10 < -85.0f) {
                $$10 = -85.0f;
            }
            if ($$10 >= 85.0f) {
                $$10 = 85.0f;
            }
            $$6 = $$7 - $$10;
            if ($$10 * $$10 > 2500.0f) {
                $$6 += $$10 * 0.2f;
            }
            $$8 = $$7 - $$6;
        }
        float $$11 = ayo.i($$2, ((btn)$$0).P, ((bsr)$$0).dG());
        if (glk.e($$0)) {
            $$11 *= -1.0f;
            $$8 *= -1.0f;
        }
        $$8 = ayo.g($$8);
        if (((bsr)$$0).c(bua.c) && ($$12 = ((btn)$$0).fJ()) != null) {
            float $$13 = ((bsr)$$0).d(bua.a) - 0.1f;
            $$3.a((float)(-$$12.j()) * $$13, 0.0f, (float)(-$$12.l()) * $$13);
        }
        float $$14 = ((btn)$$0).eb();
        $$3.b($$14, $$14, $$14);
        float $$15 = this.a($$0, $$2);
        this.a($$0, $$3, $$15, $$6, $$2, $$14);
        $$3.b(-1.0f, -1.0f, 1.0f);
        this.a($$0, $$3, $$2);
        $$3.a(0.0f, -1.501f, 0.0f);
        float $$16 = 0.0f;
        float $$17 = 0.0f;
        if (!((bsr)$$0).bS() && ((btn)$$0).bE()) {
            $$16 = ((btn)$$0).aU.b($$2);
            $$17 = ((btn)$$0).aU.c($$2);
            if (((btn)$$0).o_()) {
                $$17 *= 3.0f;
            }
            if ($$16 > 1.0f) {
                $$16 = 1.0f;
            }
        }
        ((fvk)this.g).a($$0, $$17, $$16, $$2);
        ((fvk)this.g).a($$0, $$17, $$16, $$15, $$8, $$11);
        fgo $$18 = fgo.Q();
        boolean $$19 = this.d($$0);
        boolean $$20 = !$$19 && !((bsr)$$0).d($$18.s);
        boolean $$21 = $$18.b((bsr)$$0);
        gfh $$22 = this.a($$0, $$19, $$20, $$21);
        if ($$22 != null) {
            fbm $$23 = $$4.getBuffer($$22);
            int $$24 = glk.c($$0, this.b($$0, $$2));
            ((fwg)this.g).a($$3, $$23, $$5, $$24, $$20 ? 0x26FFFFFF : -1);
        }
        if (!((bsr)$$0).R_()) {
            for (gov<T, M> $$25 : this.h) {
                $$25.a($$3, $$4, $$5, $$0, $$17, $$16, $$2, $$15, $$8, $$11);
            }
        }
        $$3.b();
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Nullable
    protected gfh a(T $$0, boolean $$1, boolean $$2, boolean $$3) {
        akr $$4 = this.a($$0);
        if ($$2) {
            return gfh.g($$4);
        }
        if ($$1) {
            return ((fwg)this.g).a($$4);
        }
        if ($$3) {
            return gfh.r($$4);
        }
        return null;
    }

    public static int c(btn $$0, float $$1) {
        return gqc.a(gqc.a($$1), gqc.a($$0.aO > 0 || $$0.aQ > 0));
    }

    protected boolean d(T $$0) {
        return !((bsr)$$0).ci();
    }

    private static float a(ji $$0) {
        switch ($$0) {
            case d: {
                return 90.0f;
            }
            case e: {
                return 0.0f;
            }
            case c: {
                return 270.0f;
            }
            case f: {
                return 180.0f;
            }
        }
        return 0.0f;
    }

    protected boolean a(T $$0) {
        return ((bsr)$$0).cp();
    }

    protected void a(T $$0, fbi $$1, float $$2, float $$3, float $$4, float $$5) {
        if (this.a($$0)) {
            $$3 += (float)(Math.cos((double)((btn)$$0).ai * 3.25) * Math.PI * (double)0.4f);
        }
        if (!((bsr)$$0).c(bua.c)) {
            $$1.a(a.d.rotationDegrees(180.0f - $$3));
        }
        if (((btn)$$0).aQ > 0) {
            float $$6 = ((float)((btn)$$0).aQ + $$4 - 1.0f) / 20.0f * 1.6f;
            if (($$6 = ayo.c($$6)) > 1.0f) {
                $$6 = 1.0f;
            }
            $$1.a(a.f.rotationDegrees($$6 * this.c($$0)));
        } else if (((btn)$$0).fn()) {
            $$1.a(a.b.rotationDegrees(-90.0f - ((bsr)$$0).dG()));
            $$1.a(a.d.rotationDegrees(((float)((btn)$$0).ai + $$4) * -75.0f));
        } else if (((bsr)$$0).c(bua.c)) {
            ji $$7 = ((btn)$$0).fJ();
            float $$8 = $$7 != null ? glk.a($$7) : $$3;
            $$1.a(a.d.rotationDegrees($$8));
            $$1.a(a.f.rotationDegrees(this.c($$0)));
            $$1.a(a.d.rotationDegrees(270.0f));
        } else if (glk.e($$0)) {
            $$1.a(0.0f, (((bsr)$$0).dk() + 0.1f) / $$5, 0.0f);
            $$1.a(a.f.rotationDegrees(180.0f));
        }
    }

    protected float d(T $$0, float $$1) {
        return ((btn)$$0).B($$1);
    }

    protected float a(T $$0, float $$1) {
        return (float)((btn)$$0).ai + $$1;
    }

    @Override
    protected float c(T $$0) {
        return 90.0f;
    }

    protected float b(T $$0, float $$1) {
        return 0.0f;
    }

    protected void a(T $$0, fbi $$1, float $$2) {
    }

    @Override
    protected boolean b(T $$0) {
        boolean $$5;
        float $$2;
        double $$1 = this.d.b((bsr)$$0);
        float f2 = $$2 = ((bsr)$$0).bZ() ? 32.0f : 64.0f;
        if ($$1 >= (double)($$2 * $$2)) {
            return false;
        }
        fgo $$3 = fgo.Q();
        geb $$4 = $$3.s;
        boolean bl2 = $$5 = !((bsr)$$0).d($$4);
        if ($$0 != $$4) {
            eyb $$6 = ((bsr)$$0).ck();
            eyb $$7 = $$4.ck();
            if ($$6 != null) {
                eyi.b $$8 = ((eyi)$$6).j();
                switch ($$8) {
                    case a: {
                        return $$5;
                    }
                    case b: {
                        return false;
                    }
                    case c: {
                        return $$7 == null ? $$5 : $$6.a($$7) && (((eyi)$$6).i() || $$5);
                    }
                    case d: {
                        return $$7 == null ? $$5 : !$$6.a($$7) && $$5;
                    }
                }
                return true;
            }
        }
        return fgo.M() && $$0 != $$3.an() && $$5 && !((bsr)$$0).bT();
    }

    public static boolean e(btn $$0) {
        String $$1;
        if (($$0 instanceof cmx || $$0.ai()) && ("Dinnerbone".equals($$1 = n.a($$0.ah().getString())) || "Grumm".equals($$1))) {
            return !($$0 instanceof cmx) || ((cmx)$$0).a(cmy.a);
        }
        return false;
    }

    protected float f(T $$0) {
        return super.c($$0) * ((btn)$$0).eb();
    }

    @Override
    protected /* synthetic */ float c(bsr bsr2) {
        return this.f((btn)bsr2);
    }
}

