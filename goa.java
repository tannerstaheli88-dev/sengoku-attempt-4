/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;

public class goa<T extends btn, M extends fvk<T>>
extends gov<T, M> {
    private final float a;
    private final float b;
    private final float c;
    private final Map<dnb.a, fxh> d;
    private final gev e;

    public goa(gmf<T, M> $$0, fyg $$1, gev $$2) {
        this($$0, $$1, 1.0f, 1.0f, 1.0f, $$2);
    }

    public goa(gmf<T, M> $$0, fyg $$1, float $$2, float $$3, float $$4, gev $$5) {
        super($$0);
        this.a = $$2;
        this.b = $$3;
        this.c = $$4;
        this.d = gho.a($$1);
        this.e = $$5;
    }

    @Override
    public void a(fbi $$0, gez $$1, int $$2, T $$3, float $$4, float $$5, float $$6, float $$7, float $$8, float $$9) {
        csf $$24;
        boolean $$12;
        cuq $$10 = ((btn)$$3).a(bsy.f);
        if ($$10.e()) {
            return;
        }
        cul $$11 = $$10.g();
        $$0.a();
        $$0.b(this.a, this.b, this.c);
        boolean bl2 = $$12 = $$3 instanceof cmk || $$3 instanceof ckx;
        if (((btn)$$3).o_() && !($$3 instanceof cmk)) {
            float $$13 = 2.0f;
            float $$14 = 1.4f;
            $$0.a(0.0f, 0.03125f, 0.0f);
            $$0.b(0.7f, 0.7f, 0.7f);
            $$0.a(0.0f, 1.0f, 0.0f);
        }
        ((fvs)this.c()).d().a($$0);
        if ($$11 instanceof cso && ((cso)$$11).d() instanceof deu) {
            bup $$22;
            float $$15 = 1.1875f;
            $$0.b(1.1875f, -1.1875f, -1.1875f);
            if ($$12) {
                $$0.a(0.0f, 0.0625f, 0.0f);
            }
            cxu $$16 = $$10.a(kq.W);
            $$0.a(-0.5, 0.0, -0.5);
            dnb.a $$17 = ((deu)((cso)$$11).d()).b();
            fxh $$18 = this.d.get($$17);
            gfh $$19 = gho.a($$17, $$16);
            bsr bsr2 = ((bsr)$$3).dc();
            if (bsr2 instanceof btn) {
                btn $$20 = (btn)bsr2;
                bup $$21 = $$20.aU;
            } else {
                $$22 = ((btn)$$3).aU;
            }
            float $$23 = $$22.c($$6);
            gho.a(null, 180.0f, $$23, $$0, $$1, $$2, $$18, $$19);
        } else if (!($$11 instanceof csf) || ($$24 = (csf)$$11).m() != bsy.f) {
            goa.a($$0, $$12);
            this.e.a((btn)$$3, $$10, cun.f, false, $$0, $$1, $$2);
        }
        $$0.b();
    }

    public static void a(fbi $$0, boolean $$1) {
        float $$2 = 0.625f;
        $$0.a(0.0f, -0.25f, 0.0f);
        $$0.a(a.d.rotationDegrees(180.0f));
        $$0.b(0.625f, -0.625f, -0.625f);
        if ($$1) {
            $$0.a(0.0f, 0.1875f, 0.0f);
        }
    }
}

