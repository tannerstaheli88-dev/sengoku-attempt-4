/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.IntStream;

public abstract class mu
implements mx {
    protected static final evc.a a = evj.a(cs.a.a().a(cut.rV));
    protected final jo.a b;
    protected final Set<cul> c;
    protected final cpl d;
    protected final Map<akq<erw>, erw.a> e;
    protected static final float[] f = new float[]{0.05f, 0.0625f, 0.083333336f, 0.1f};
    private static final float[] g = new float[]{0.02f, 0.022222223f, 0.025f, 0.033333335f, 0.1f};

    protected evc.a a() {
        jo.b<dac> $$0 = this.b.b(lu.aL);
        return evj.a(cs.a.a().a(cu.b, cn.a(List.of(new bq($$0.b(dah.v), dh.d.b(1))))));
    }

    protected evc.a b() {
        return this.a().invert();
    }

    private evc.a e() {
        return a.or(this.a());
    }

    private evc.a f() {
        return this.e().invert();
    }

    protected mu(Set<cul> $$0, cpl $$1, jo.a $$2) {
        this($$0, $$1, new HashMap<akq<erw>, erw.a>(), $$2);
    }

    protected mu(Set<cul> $$0, cpl $$1, Map<akq<erw>, erw.a> $$2, jo.a $$3) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
        this.b = $$3;
    }

    protected <T extends etb<T>> T a(dcv $$0, etb<T> $$1) {
        if (!this.c.contains($$0.r())) {
            return $$1.b(esp.c());
        }
        return $$1.c();
    }

    protected <T extends euu<T>> T a(dcv $$0, euu<T> $$1) {
        if (!this.c.contains($$0.r())) {
            return $$1.b(euy.c());
        }
        return $$1.d();
    }

    public erw.a a(dcv $$0) {
        return erw.b().a(this.a($$0, erv.a().a(evv.a(1.0f)).a(ese.a($$0))));
    }

    private static erw.a a(dfy $$0, evc.a $$1, esh.a<?> $$2) {
        return erw.b().a(erv.a().a(evv.a(1.0f)).a(((esj.a)ese.a($$0).a($$1)).a($$2)));
    }

    protected erw.a a(dfy $$0, esh.a<?> $$1) {
        return mu.a($$0, this.a(), $$1);
    }

    protected erw.a b(dfy $$0, esh.a<?> $$1) {
        return mu.a($$0, a, $$1);
    }

    protected erw.a c(dfy $$0, esh.a<?> $$1) {
        return mu.a($$0, this.e(), $$1);
    }

    protected erw.a a(dfy $$0, dcv $$1) {
        return this.a($$0, (esh.a)this.a((dcv)$$0, ese.a($$1)));
    }

    protected erw.a a(dcv $$0, evy $$1) {
        return erw.b().a(erv.a().a(evv.a(1.0f)).a((esh.a)this.a($$0, (etb)ese.a($$0).a(etw.a($$1)))));
    }

    protected erw.a a(dfy $$0, dcv $$1, evy $$2) {
        return this.a($$0, (esh.a)this.a((dcv)$$0, (etb)ese.a($$1).a(etw.a($$2))));
    }

    private erw.a c(dcv $$0) {
        return erw.b().a(erv.a().a(this.a()).a(evv.a(1.0f)).a(ese.a($$0)));
    }

    private erw.a d(dcv $$0) {
        return erw.b().a(this.a((dcv)dga.fR, erv.a().a(evv.a(1.0f)).a(ese.a(dga.fR)))).a(this.a($$0, erv.a().a(evv.a(1.0f)).a(ese.a($$0))));
    }

    protected erw.a a(dfy $$0) {
        return erw.b().a(erv.a().a(evv.a(1.0f)).a((esh.a)this.a((dcv)$$0, (etb)ese.a($$0).a((etf.a)etw.a(evv.a(2.0f)).a(evb.a($$0).a(eb.a.a().a(dnc.b, duk.c)))))));
    }

    protected <T extends Comparable<T> & azk> erw.a a(dfy $$0, duf<T> $$1, T $$2) {
        return erw.b().a(this.a((dcv)$$0, erv.a().a(evv.a(1.0f)).a((esh.a<?>)ese.a($$0).a(evb.a($$0).a(eb.a.a().a($$1, $$2))))));
    }

    protected erw.a b(dfy $$0) {
        return erw.b().a(this.a((dcv)$$0, erv.a().a(evv.a(1.0f)).a((esh.a<?>)ese.a($$0).a(esr.a(esr.b.a).a(kq.g)))));
    }

    protected erw.a c(dfy $$0) {
        return erw.b().a(this.a((dcv)$$0, erv.a().a(evv.a(1.0f)).a((esh.a<?>)ese.a($$0).a(esr.a(esr.b.a).a(kq.g).a(kq.ab).a(kq.ae).a(kq.af)))));
    }

    protected erw.a d(dfy $$0) {
        jo.b<dac> $$1 = this.b.b(lu.aL);
        return this.a($$0, (esh.a)this.a((dcv)$$0, (etb)((esj.a)ese.a(cut.oG).a(etw.a(ewc.a(2.0f, 5.0f)))).a(eso.a($$1.b(dah.x)))));
    }

    protected erw.a e(dfy $$0) {
        jo.b<dac> $$1 = this.b.b(lu.aL);
        return this.a($$0, (esh.a)this.a((dcv)$$0, (etb)((esj.a)ese.a(cut.oB).a(etw.a(ewc.a(4.0f, 9.0f)))).a(eso.a($$1.b(dah.x)))));
    }

    protected erw.a f(dfy $$0) {
        jo.b<dac> $$1 = this.b.b(lu.aL);
        return this.a($$0, (esh.a)this.a((dcv)$$0, (etb)((esj.a)ese.a(cut.lH).a(etw.a(ewc.a(4.0f, 5.0f)))).a(eso.b($$1.b(dah.x)))));
    }

    protected erw.a g(dfy $$0) {
        return erw.b().a(this.a((dcv)$$0, erv.a().a(evv.a(1.0f)).a((esh.a<?>)ese.a($$0).a(esr.a(esr.b.a).a(kq.g).a(kq.h).a(kq.p).a(kq.Y)))));
    }

    protected erw.a h(dfy $$0) {
        return erw.b().a(erv.a().a(this.a()).a(evv.a(1.0f)).a((esh.a<?>)((esj.a)ese.a($$0).a(esr.a(esr.b.a).a(kq.ad))).a(esq.a($$0).a(dfs.c))));
    }

    protected erw.a i(dfy $$0) {
        return erw.b().a(erv.a().a(evv.a(1.0f)).a(((esh.a)((esj.a)((esj.a)ese.a($$0).a(this.a())).a(esr.a(esr.b.a).a(kq.ad))).a(esq.a($$0).a(dfs.c))).a(ese.a($$0))));
    }

    protected erw.a j(dfy $$0) {
        return erw.b().a(erv.a().a(ese.a(cut.wv)).a(evb.a($$0).a(eb.a.a().a(dgu.u_, true))));
    }

    protected erw.a a(dfy $$0, cul $$1) {
        jo.b<dac> $$2 = this.b.b(lu.aL);
        return this.a($$0, (esh.a)this.a((dcv)$$0, (etb)ese.a($$1).a(eso.a($$2.b(dah.x)))));
    }

    protected erw.a b(dfy $$0, dcv $$1) {
        return this.a($$0, (esh.a)this.a((dcv)$$0, (etb)((esj.a)ese.a($$1).a(etw.a(ewc.a(-6.0f, 2.0f)))).a(etc.a(erq.b(0)))));
    }

    protected erw.a k(dfy $$0) {
        jo.b<dac> $$1 = this.b.b(lu.aL);
        return this.b($$0, (esh.a)this.a((dcv)$$0, (etb)((esj.a)ese.a(cut.pv).a(evh.a(0.125f))).a(eso.a($$1.b(dah.x), 2))));
    }

    public erw.a b(dfy $$0, cul $$12) {
        return erw.b().a(this.a((dcv)$$0, erv.a().a(evv.a(1.0f)).a((esh.a)ese.a($$12).a(dnv.c.a(), (E $$1) -> etw.a(evu.a(3, (float)($$1 + 1) / 15.0f)).a(evb.a($$0).a(eb.a.a().a(dnv.c, $$1.intValue())))))));
    }

    public erw.a c(dfy $$0, cul $$1) {
        return erw.b().a(this.a((dcv)$$0, erv.a().a(evv.a(1.0f)).a((esh.a<?>)ese.a($$1).a(etw.a(evu.a(3, 0.53333336f))))));
    }

    protected static erw.a b(dcv $$0) {
        return erw.b().a(erv.a().a(evv.a(1.0f)).a(a).a(ese.a($$0)));
    }

    protected erw.a a(dfy $$0, evc.a $$12) {
        return erw.b().a(erv.a().a((esh.a)this.a((dcv)$$0, (etb)((esj.a)((esj.a)ese.a($$0).a($$12)).a(ji.values(), (E $$1) -> etw.a((evy)evv.a(1.0f), true).a(evb.a($$0).a(eb.a.a().a(dky.b($$1), true))))).a(etw.a((evy)evv.a(-1.0f), true)))));
    }

    protected erw.a a(dfy $$0, dfy $$1, float ... $$2) {
        jo.b<dac> $$3 = this.b.b(lu.aL);
        return this.c($$0, (esh.a<?>)((esj.a)this.a((dcv)$$0, ese.a($$1))).a(eur.a($$3.b(dah.x), $$2))).a(erv.a().a(evv.a(1.0f)).a(this.f()).a((esh.a<?>)((esj.a)this.a((dcv)$$0, (etb)ese.a(cut.pq).a(etw.a(ewc.a(1.0f, 2.0f))))).a(eur.a($$3.b(dah.x), g))));
    }

    protected erw.a b(dfy $$0, dfy $$1, float ... $$2) {
        jo.b<dac> $$3 = this.b.b(lu.aL);
        return this.a($$0, $$1, $$2).a(erv.a().a(evv.a(1.0f)).a(this.f()).a((esh.a<?>)((esj.a)this.a((dcv)$$0, ese.a(cut.ou))).a(eur.a($$3.b(dah.x), 0.005f, 0.0055555557f, 0.00625f, 0.008333334f, 0.025f))));
    }

    protected erw.a l(dfy $$0) {
        jo.b<dac> $$1 = this.b.b(lu.aL);
        return this.c($$0, (esh.a<?>)((esj.a)this.a((dcv)dga.aL, (etb)ese.a(cut.pq).a(etw.a(ewc.a(1.0f, 2.0f))))).a(eur.a($$1.b(dah.x), g)));
    }

    protected erw.a a(dfy $$0, cul $$1, cul $$2, evc.a $$3) {
        jo.b<dac> $$4 = this.b.b(lu.aL);
        return this.a((dcv)$$0, erw.b().a(erv.a().a(((esj.a)ese.a($$1).a($$3)).a(ese.a($$2)))).a(erv.a().a($$3).a((esh.a<?>)ese.a($$2).a(eso.a($$4.b(dah.x), 0.5714286f, 3)))));
    }

    protected erw.a m(dfy $$0) {
        return erw.b().a(erv.a().a(a).a((esh.a<?>)ese.a($$0).a(etw.a(evv.a(2.0f)))));
    }

    protected erw.a a(dfy $$0, dfy $$1) {
        ery.a $$2 = ((esj.a)((esh.a)ese.a($$1).a(etw.a(evv.a(2.0f)))).a(a)).a((esh.a<?>)((esj.a)this.a((dcv)$$0, ese.a(cut.pv))).a(evh.a(0.125f)));
        return erw.b().a(erv.a().a($$2).a(evb.a($$0).a(eb.a.a().a(dig.b, dty.b))).a(eva.a(df.a.a().a(aw.a.a().a($$0).a(eb.a.a().a(dig.b, dty.a))), new jd(0, 1, 0)))).a(erv.a().a($$2).a(evb.a($$0).a(eb.a.a().a(dig.b, dty.a))).a(eva.a(df.a.a().a(aw.a.a().a($$0).a(eb.a.a().a(dig.b, dty.b))), new jd(0, -1, 0))));
    }

    protected erw.a n(dfy $$0) {
        return erw.b().a(erv.a().a(evv.a(1.0f)).a((esh.a)this.a((dcv)$$0, (etb)ese.a($$0).a(List.of(Integer.valueOf(2), Integer.valueOf(3), Integer.valueOf(4)), (E $$1) -> etw.a(evv.a($$1.intValue())).a(evb.a($$0).a(eb.a.a().a(dgn.f, $$1.intValue())))))));
    }

    protected erw.a o(dfy $$0) {
        return erw.b().a(erv.a().a(evv.a(1.0f)).a((esh.a)this.a((dcv)$$0, (etb)ese.a($$0).a(IntStream.rangeClosed(1, 4).boxed().toList(), (E $$1) -> etw.a(evv.a($$1.intValue())).a(evb.a($$0).a(eb.a.a().a(dll.e, $$1.intValue())))))));
    }

    protected static erw.a p(dfy $$0) {
        return erw.b().a(erv.a().a(evv.a(1.0f)).a(ese.a($$0)));
    }

    public static erw.a c() {
        return erw.b();
    }

    protected abstract void d();

    @Override
    public void generate(BiConsumer<akq<erw>, erw.a> $$0) {
        this.d();
        HashSet<akq<erw>> $$1 = new HashSet<akq<erw>>();
        for (dfy $$2 : lt.e) {
            akq<erw> $$3;
            if (!$$2.a(this.d) || ($$3 = $$2.v()) == ern.a || !$$1.add($$3)) continue;
            erw.a $$4 = this.e.remove($$3);
            if ($$4 == null) {
                throw new IllegalStateException(String.format(Locale.ROOT, "Missing loottable '%s' for '%s'", $$3.a(), lt.e.b($$2)));
            }
            $$0.accept($$3, $$4);
        }
        if (!this.e.isEmpty()) {
            throw new IllegalStateException("Created block loot tables for non-blocks: " + String.valueOf(this.e.keySet()));
        }
    }

    protected void b(dfy $$0, dfy $$1) {
        jo.b<dac> $$2 = this.b.b(lu.aL);
        erw.a $$3 = this.c($$0, (esh.a<?>)ese.a($$0).a(eur.a($$2.b(dah.x), 0.33f, 0.55f, 0.77f, 1.0f)));
        this.a($$0, $$3);
        this.a($$1, $$3);
    }

    protected erw.a q(dfy $$0) {
        return this.a($$0, die.f, dty.b);
    }

    protected void r(dfy $$02) {
        this.a($$02, (dfy $$0) -> this.d((dcv)((djb)$$0).b()));
    }

    protected void c(dfy $$0, dfy $$1) {
        this.a($$0, this.c((dcv)$$1));
    }

    protected void c(dfy $$0, dcv $$1) {
        this.a($$0, this.a($$1));
    }

    protected void s(dfy $$0) {
        this.c($$0, $$0);
    }

    protected void t(dfy $$0) {
        this.c($$0, (dcv)$$0);
    }

    protected void a(dfy $$0, Function<dfy, erw.a> $$1) {
        this.a($$0, $$1.apply($$0));
    }

    protected void a(dfy $$0, erw.a $$1) {
        this.e.put($$0.v(), $$1);
    }
}

