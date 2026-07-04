/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

public class cuj
extends cul {
    private final awu<cui> a;

    public cuj(cul.a $$0, awu<cui> $$1) {
        super($$0);
        this.a = $$1;
    }

    @Override
    public void a(cuq $$0, cul.b $$1, List<wz> $$2, cwm $$3) {
        super.a($$0, $$1, $$2, $$3);
        Optional $$4 = this.i($$0).flatMap(jm::e);
        if ($$4.isPresent()) {
            xn $$5 = wz.c(ad.a("instrument", ((akq)$$4.get()).a()));
            $$2.add($$5.a(n.h));
        }
    }

    public static cuq a(cul $$0, jm<cui> $$1) {
        cuq $$2 = new cuq($$0);
        $$2.b(kq.P, $$1);
        return $$2;
    }

    public static void a(cuq $$0, awu<cui> $$12, ayw $$2) {
        Optional<jm<cui>> $$3 = lt.ak.a($$12, $$2);
        $$3.ifPresent($$1 -> $$0.b(kq.P, $$1));
    }

    @Override
    public bqs<cuq> a(dcw $$0, cmx $$1, bqq $$2) {
        cuq $$3 = $$1.b($$2);
        Optional<jm<cui>> $$4 = this.i($$3);
        if ($$4.isPresent()) {
            cui $$5 = $$4.get().a();
            $$1.c($$2);
            cuj.a($$0, $$1, $$5);
            $$1.gt().a((cul)this, $$5.b());
            $$1.b(avz.c.b(this));
            return bqs.b($$3);
        }
        return bqs.d($$3);
    }

    @Override
    public int a(cuq $$02, btn $$1) {
        Optional<jm<cui>> $$2 = this.i($$02);
        return $$2.map($$0 -> ((cui)$$0.a()).b()).orElse(0);
    }

    private Optional<jm<cui>> i(cuq $$0) {
        jm<cui> $$1 = $$0.a(kq.P);
        if ($$1 != null) {
            return Optional.of($$1);
        }
        Iterator<jm<cui>> $$2 = lt.ak.c(this.a).iterator();
        if ($$2.hasNext()) {
            return Optional.of($$2.next());
        }
        return Optional.empty();
    }

    @Override
    public cwo b(cuq $$0) {
        return cwo.i;
    }

    private static void a(dcw $$0, cmx $$1, cui $$2) {
        avo $$3 = $$2.a().a();
        float $$4 = $$2.c() / 16.0f;
        $$0.a($$1, $$1, $$3, avq.c, $$4, 1.0f);
        $$0.a(dxz.B, $$1.dm(), dxz.a.a($$1));
    }
}

