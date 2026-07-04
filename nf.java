/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.function.BiConsumer;

public record nf(jo.a a) implements mx
{
    @Override
    public void generate(BiConsumer<akq<erw>, erw.a> $$0) {
        jo.b<cxa> $$1 = this.a.a(lu.aX).orElseThrow();
        jo.b<cwy> $$2 = this.a.a(lu.aW).orElseThrow();
        jo.b<dac> $$3 = this.a.b(lu.aL);
        cwx $$4 = new cwx((jm<cwy>)$$2.a(cwz.e).orElseThrow(), (jm<cxa>)$$1.a(cxb.q).orElseThrow());
        cwx $$5 = new cwx((jm<cwy>)$$2.a(cwz.e).orElseThrow(), (jm<cxa>)$$1.a(cxb.r).orElseThrow());
        $$0.accept(ern.aj, erw.b().a(erv.a().a(evv.a(1.0f)).a((esh.a<?>)esk.a(nf.a(cut.pC, cut.pD, $$5, $$3).b()).a(4)).a((esh.a<?>)esk.a(nf.a(cut.pG, cut.pH, $$4, $$3).b()).a(2)).a((esh.a<?>)esk.a(nf.a(cut.pK, cut.pL, $$4, $$3).b()).a(1))));
        $$0.accept(ern.al, erw.b().a(erv.a().a(evv.a(1.0f)).a(esk.a(ern.aj))).a(erv.a().a(evv.a(1.0f)).a((esh.a<?>)ese.a(cut.pb).a(4)).a((esh.a<?>)ese.a(cut.pb).a(new ets.a().a($$3.b(dah.n), evv.a(1.0f)))).a((esh.a<?>)ese.a(cut.pb).a(new ets.a().a($$3.b(dah.q), evv.a(1.0f)))).a(ese.a(cut.pg))));
        $$0.accept(ern.ak, erw.b().a(erv.a().a(evv.a(1.0f)).a(esk.a(ern.aj))).a(erv.a().a(evv.a(1.0f)).a((esh.a<?>)ese.a(cut.ov).a(2)).a((esh.a<?>)ese.a(cut.ov).a(new ets.a().a($$3.b(dah.y), evv.a(1.0f)))).a((esh.a<?>)ese.a(cut.ov).a(new ets.a().a($$3.b(dah.z), evv.a(1.0f))))));
    }

    public static erw.a a(cul $$0, cul $$1, cwx $$2, jo.b<dac> $$3) {
        return erw.b().a(erv.a().a(evv.a(1.0f)).a(evh.a(0.5f)).a((esh.a<?>)((esj.a)ese.a($$0).a(etn.a(kq.K, $$2))).a(new ets.a().a($$3.b(dah.a), evv.a(4.0f)).a($$3.b(dah.e), evv.a(4.0f)).a($$3.b(dah.b), evv.a(4.0f))))).a(erv.a().a(evv.a(1.0f)).a(evh.a(0.5f)).a((esh.a<?>)((esj.a)ese.a($$1).a(etn.a(kq.K, $$2))).a(new ets.a().a($$3.b(dah.a), evv.a(4.0f)).a($$3.b(dah.e), evv.a(4.0f)).a($$3.b(dah.b), evv.a(4.0f)))));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{nf.class, "registries", "a"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{nf.class, "registries", "a"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{nf.class, "registries", "a"}, this, $$0);
    }
}

