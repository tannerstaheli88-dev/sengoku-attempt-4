/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import javax.annotation.Nullable;

public interface cts {
    public bsy m();

    default public jm<avo> n() {
        return avp.as;
    }

    default public bqs<cuq> a(cul $$0, dcw $$1, cmx $$2, bqq $$3) {
        cuq $$4 = $$2.b($$3);
        bsy $$5 = $$2.h($$4);
        if (!$$2.d($$5)) {
            return bqs.c($$4);
        }
        cuq $$6 = $$2.a($$5);
        if (dae.a($$6, dad.E) && !$$2.f() || cuq.a($$4, $$6)) {
            return bqs.d($$4);
        }
        if (!$$1.x_()) {
            $$2.b(avz.c.b($$0));
        }
        cuq $$7 = $$6.e() ? $$4 : $$6.f();
        cuq $$8 = $$2.f() ? $$4.s() : $$4.f();
        $$2.a($$5, $$8);
        return bqs.a($$7, $$1.x_());
    }

    @Nullable
    public static cts c_(cuq $$0) {
        cso $$2;
        cul cul2 = $$0.g();
        if (cul2 instanceof cts) {
            cts $$1 = (cts)((Object)cul2);
            return $$1;
        }
        cpi cpi2 = $$0.g();
        if (cpi2 instanceof cso && (cpi2 = ($$2 = (cso)cpi2).d()) instanceof cts) {
            cts $$3 = (cts)((Object)cpi2);
            return $$3;
        }
        return null;
    }
}

