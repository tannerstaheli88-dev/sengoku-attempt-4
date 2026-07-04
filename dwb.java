/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumSet;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class dwb {
    private static boolean a(duy $$0) {
        return $$0.j().a(dvz.l) && $$0.v();
    }

    static CompletableFuture<duy> a(dwe $$0, dwc $$1, azi<aqn> $$2, duy $$3) {
        return CompletableFuture.completedFuture($$3);
    }

    static CompletableFuture<duy> b(dwe $$0, dwc $$1, azi<aqn> $$2, duy $$3) {
        aqu $$4 = $$0.a();
        if ($$4.o().bb().y().c()) {
            $$0.b().a($$4.H_(), $$4.l().h(), $$4.a(), $$3, $$0.c());
        }
        $$4.a($$3);
        return CompletableFuture.completedFuture($$3);
    }

    static CompletableFuture<duy> c(dwe $$0, dwc $$1, azi<aqn> $$2, duy $$3) {
        $$0.a().a($$3);
        return CompletableFuture.completedFuture($$3);
    }

    static CompletableFuture<duy> d(dwe $$0, dwc $$1, azi<aqn> $$2, duy $$3) {
        aqu $$4 = $$0.a();
        arb $$5 = new arb($$4, $$2, $$1, $$3);
        $$0.b().a((dds)$$5, $$4.a().a($$5), $$3);
        return CompletableFuture.completedFuture($$3);
    }

    static CompletableFuture<duy> e(dwe $$0, dwc $$1, azi<aqn> $$2, duy $$3) {
        aqu $$4 = $$0.a();
        arb $$5 = new arb($$4, $$2, $$1, $$3);
        return $$0.b().a($$4.l().i(), eaa.a($$5), $$4.a().a($$5), $$3);
    }

    static CompletableFuture<duy> f(dwe $$02, dwc $$1, azi<aqn> $$2, duy $$3) {
        aqu $$4 = $$02.a();
        arb $$5 = new arb($$4, $$2, $$1, $$3);
        return $$02.b().a(eaa.a($$5), $$4.l().i(), $$4.a().a($$5), $$3).thenApply($$0 -> {
            dvs $$1;
            dym $$2;
            if ($$0 instanceof dvs && ($$2 = ($$1 = (dvs)$$0).x()) != null) {
                dym.a($$1);
                if ($$2.b()) {
                    $$2.b($$1);
                }
            }
            return $$0;
        });
    }

    static CompletableFuture<duy> g(dwe $$0, dwc $$1, azi<aqn> $$2, duy $$3) {
        aqu $$4 = $$0.a();
        arb $$5 = new arb($$4, $$2, $$1, $$3);
        $$0.b().a($$5, $$4.a().a($$5), $$4.l().i(), $$3);
        return CompletableFuture.completedFuture($$3);
    }

    static CompletableFuture<duy> h(dwe $$0, dwc $$1, azi<aqn> $$2, duy $$3) {
        aqu $$4 = $$0.a();
        arb $$5 = new arb($$4, $$2, $$1, $$3);
        if ($$3 instanceof dvs) {
            dvs $$6 = (dvs)$$3;
            eaa.a((dds)$$5, $$6);
        }
        $$0.b().a($$5, $$4.C(), $$4.l().i(), $$4.F_(), $$4.a().a($$5), $$3, dyu.a.a);
        return CompletableFuture.completedFuture($$3);
    }

    static CompletableFuture<duy> i(dwe $$0, dwc $$1, azi<aqn> $$2, duy $$3) {
        aqu $$4 = $$0.a();
        dyy.a($$3, EnumSet.of(dyy.a.e, dyy.a.f, dyy.a.d, dyy.a.b));
        arb $$5 = new arb($$4, $$2, $$1, $$3);
        $$0.b().a((dds)$$5, $$3, $$4.a().a($$5));
        eaa.a($$5, $$3);
        return CompletableFuture.completedFuture($$3);
    }

    static CompletableFuture<duy> j(dwe $$0, dwc $$1, azi<aqn> $$2, duy $$3) {
        aqx $$4 = $$0.d();
        $$3.A();
        ((dvs)$$3).a($$4);
        boolean $$5 = dwb.a($$3);
        return $$4.a($$3, $$5);
    }

    static CompletableFuture<duy> k(dwe $$0, dwc $$1, azi<aqn> $$2, duy $$3) {
        boolean $$4 = dwb.a($$3);
        return $$0.d().b($$3, $$4);
    }

    static CompletableFuture<duy> l(dwe $$0, dwc $$1, azi<aqn> $$2, duy $$3) {
        if (!$$3.y()) {
            $$0.b().a(new arb($$0.a(), $$2, $$1, $$3));
        }
        return CompletableFuture.completedFuture($$3);
    }

    static CompletableFuture<duy> m(dwe $$0, dwc $$1, azi<aqn> $$2, duy $$32) {
        dcd $$4 = $$32.f();
        aqn $$5 = $$2.a($$4.e, $$4.f);
        return CompletableFuture.supplyAsync(() -> {
            dvi $$6;
            dvs $$3 = (dvs)$$32;
            aqu $$4 = $$0.a();
            if ($$3 instanceof dvh) {
                dvi $$5 = ((dvh)$$3).C();
            } else {
                $$6 = new dvi($$4, $$3, $$2 -> dwb.a($$4, $$3.E()));
                $$5.a(new dvh($$6, false));
            }
            $$6.b($$5::s);
            $$6.E();
            $$6.c(true);
            $$6.J();
            $$6.a($$4);
            return $$6;
        }, $$3 -> $$0.e().a(aqe.a($$3, $$4.a(), $$5::i)));
    }

    private static void a(aqu $$0, List<ub> $$1) {
        if (!$$1.isEmpty()) {
            $$0.b(bsx.a($$1, (dcw)$$0));
        }
    }
}

