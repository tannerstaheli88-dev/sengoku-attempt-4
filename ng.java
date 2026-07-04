/*
 * Decompiled with CFR 0.152.
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.function.BiConsumer;

public final class ng
extends Record
implements mx {
    private final jo.a a;

    public ng(jo.a $$0) {
        this.a = $$0;
    }

    @Override
    public void generate(BiConsumer<akq<erw>, erw.a> $$0) {
        jo.b<ddw> $$1 = this.a.b(lu.aF);
        $$0.accept(ern.aC, erw.b().a(erv.a().a(evv.a(1.0f)).a((esh.a<?>)((esj.a)esk.a(ern.aD).a(10)).b(-2)).a((esh.a<?>)((esh.a)((esj.a)esk.a(ern.aE).a(5)).b(2)).a(evf.a(err.b.a, bv.a.a().a(cb.a(true))))).a((esh.a<?>)((esj.a)esk.a(ern.aF).a(85)).b(-1))));
        $$0.accept(ern.aF, ng.a());
        $$0.accept(ern.aD, erw.b().a(erv.a().a((esh.a<?>)ese.a(dga.fm).a(17)).a((esh.a<?>)((esj.a)ese.a(cut.pB).a(10)).a(etx.a(ewc.a(0.0f, 0.9f)))).a((esh.a<?>)ese.a(cut.qD).a(10)).a((esh.a<?>)ese.a(cut.rz).a(10)).a((esh.a<?>)((esj.a)ese.a(cut.sk).a(10)).a(euc.a(cwv.a))).a((esh.a<?>)ese.a(cut.ps).a(5)).a((esh.a<?>)((esj.a)ese.a(cut.qV).a(2)).a(etx.a(ewc.a(0.0f, 0.9f)))).a((esh.a<?>)ese.a(cut.ot).a(10)).a((esh.a<?>)ese.a(cut.pq).a(5)).a((esh.a<?>)((esj.a)ese.a(cut.rf).a(1)).a(etw.a(evv.a(10.0f)))).a((esh.a<?>)ese.a(dga.fH).a(10)).a((esh.a<?>)ese.a(cut.se).a(10)).a((esh.a<?>)((esj.a)ese.a(dga.mZ).a(eva.a(df.a.a().a(jq.a($$1.b(ded.x), $$1.b(ded.y), $$1.b(ded.z)))))).a(10))));
        $$0.accept(ern.aE, erw.b().a(erv.a().a(ese.a(cut.uL)).a(ese.a(cut.nL)).a((esh.a<?>)((esj.a)ese.a(cut.ov).a(etx.a(ewc.a(0.0f, 0.25f)))).a(esv.a(this.a, evv.a(30.0f)))).a((esh.a<?>)((esj.a)ese.a(cut.qV).a(etx.a(ewc.a(0.0f, 0.25f)))).a(esv.a(this.a, evv.a(30.0f)))).a((esh.a<?>)ese.a(cut.qP).a(esv.a(this.a, evv.a(30.0f)))).a(ese.a(cut.vU))));
    }

    public static erw.a a() {
        return erw.b().a(erv.a().a((esh.a<?>)ese.a(cut.qZ).a(60)).a((esh.a<?>)ese.a(cut.ra).a(25)).a((esh.a<?>)ese.a(cut.rb).a(2)).a((esh.a<?>)ese.a(cut.rc).a(13)));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ng.class, "registries", "a"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ng.class, "registries", "a"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ng.class, "registries", "a"}, this, $$0);
    }

    public jo.a b() {
        return this.a;
    }
}

