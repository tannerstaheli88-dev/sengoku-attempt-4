/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

public class bvx<E extends btn>
extends bvh<E> {
    private static final int c = 3;
    private static final int d = 60;
    private final Function<btn, Optional<bwv>> e;
    private final float f;

    public bvx(Function<btn, Optional<bwv>> $$0, float $$1, int $$2) {
        super(Map.of(ccs.n, cct.c, ccs.m, cct.c, ccs.aP, cct.c), $$2);
        this.e = $$0;
        this.f = $$1;
    }

    @Override
    protected boolean a(aqu $$0, E $$1) {
        return this.b($$1);
    }

    @Override
    protected boolean a(aqu $$0, E $$1, long $$2) {
        return this.b($$1);
    }

    @Override
    protected void d(aqu $$0, E $$12, long $$2) {
        this.e.apply((btn)$$12).ifPresent($$1 -> bvj.a($$12, $$1, this.f, 3));
    }

    @Override
    protected void c(aqu $$0, E $$1, long $$22) {
        cuq $$6;
        Optional<bwv> $$3 = this.e.apply((btn)$$1);
        if ($$3.isEmpty()) {
            return;
        }
        bwv $$4 = $$3.get();
        double $$5 = $$4.a().f(((bsr)$$1).by());
        if ($$5 < 3.0 && !($$6 = ((cmi)$$1).x().a(0, 1)).e()) {
            bvx.a($$1, $$6, bvx.a($$4));
            if ($$1 instanceof cgk) {
                cgk $$7 = (cgk)$$1;
                cgl.a((btn)$$7).ifPresent($$2 -> this.a($$4, $$6, (aqv)$$2));
            }
            ((btn)$$1).dT().a(ccs.aP, Integer.valueOf(60));
        }
    }

    private void a(bwv $$0, cuq $$1, aqv $$2) {
        jd $$3 = $$0.b().e();
        an.aa.a($$2, $$3, $$1);
    }

    private boolean b(E $$0) {
        if (((cmi)$$0).x().c()) {
            return false;
        }
        Optional<bwv> $$1 = this.e.apply((btn)$$0);
        return $$1.isPresent();
    }

    private static exc a(bwv $$0) {
        return $$0.a().b(0.0, 1.0, 0.0);
    }

    public static void a(btn $$0, cuq $$1, exc $$2) {
        exc $$3 = new exc(0.2f, 0.3f, 0.2f);
        bvj.a($$0, $$1, $$2, $$3, 0.2f);
        dcw $$4 = $$0.dO();
        if ($$4.Z() % 7L == 0L && $$4.z.j() < 0.9) {
            float $$5 = ad.a(cgk.d, $$4.E_()).floatValue();
            $$4.a(null, $$0, avp.g, avq.g, 1.0f, $$5);
        }
    }
}

