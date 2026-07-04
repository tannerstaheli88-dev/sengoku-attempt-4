/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.List;
import java.util.function.Predicate;
import javax.annotation.Nullable;

public class cst
extends cvn {
    public static final int a = 20;
    public static final int b = 15;

    public cst(cul.a $$0) {
        super($$0);
    }

    @Override
    public void a(cuq $$0, dcw $$1, btn $$2, int $$3) {
        if (!($$2 instanceof cmx)) {
            return;
        }
        cmx $$4 = (cmx)$$2;
        cuq $$5 = $$4.g($$0);
        if ($$5.e()) {
            return;
        }
        int $$6 = this.a($$0, $$2) - $$3;
        float $$7 = cst.a($$6);
        if ((double)$$7 < 0.1) {
            return;
        }
        List<cuq> $$8 = cst.a($$0, $$5, $$4);
        if ($$1 instanceof aqu) {
            aqu $$9 = (aqu)$$1;
            if (!$$8.isEmpty()) {
                this.a($$9, $$4, $$4.fs(), $$0, $$8, $$7 * 3.0f, 1.0f, $$7 == 1.0f, null);
            }
        }
        $$1.a(null, $$4.dt(), $$4.dv(), $$4.dz(), avp.aG, avq.h, 1.0f, 1.0f / ($$1.E_().i() * 0.4f + 1.2f) + $$7 * 0.5f);
        $$4.b(avz.c.b(this));
    }

    @Override
    protected void a(btn $$0, cnp $$1, int $$2, float $$3, float $$4, float $$5, @Nullable btn $$6) {
        $$1.a($$0, $$0.dG(), $$0.dE() + $$5, 0.0f, $$3, $$4);
    }

    public static float a(int $$0) {
        float $$1 = (float)$$0 / 20.0f;
        if (($$1 = ($$1 * $$1 + $$1 * 2.0f) / 3.0f) > 1.0f) {
            $$1 = 1.0f;
        }
        return $$1;
    }

    @Override
    public int a(cuq $$0, btn $$1) {
        return 72000;
    }

    @Override
    public cwo b(cuq $$0) {
        return cwo.e;
    }

    @Override
    public bqs<cuq> a(dcw $$0, cmx $$1, bqq $$2) {
        boolean $$4;
        cuq $$3 = $$1.b($$2);
        boolean bl2 = $$4 = !$$1.g($$3).e();
        if ($$1.fL() || $$4) {
            $$1.c($$2);
            return bqs.b($$3);
        }
        return bqs.d($$3);
    }

    @Override
    public Predicate<cuq> b() {
        return c;
    }

    @Override
    public int c() {
        return 15;
    }
}

