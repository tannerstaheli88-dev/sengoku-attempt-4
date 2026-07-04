/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.Optional;

public interface fth {
    public static final Map<Optional<akq<ejg>>, fth> a = Map.of(Optional.of(ejh.b), ($$0, $$12) -> {
        duz $$2 = $$12.e().a();
        ka.b $$3 = $$12.a();
        jo.b<ddw> $$4 = $$3.b(lu.aF);
        jo.b<ejx> $$5 = $$3.b(lu.aT);
        jo.b<eiv> $$6 = $$3.b(lu.aQ);
        return new fne($$0, $$1 -> $$0.m().a(fth.a($$1)), $$2 instanceof dyt ? ((dyt)$$2).h() : eht.a($$4, $$5, $$6));
    }, Optional.of(ejh.e), ($$0, $$12) -> new fnd($$0, $$12, $$1 -> $$0.m().a(fth.a($$1))));

    public fod createEditScreen(ftc var1, ftk var2);

    private static ftk.a a(eht $$0) {
        return ($$1, $$2) -> {
            dyt $$3 = new dyt($$0);
            return $$2.a((ka)$$1, $$3);
        };
    }

    private static ftk.a a(jm<ddw> $$0) {
        return ($$1, $$2) -> {
            jz<dzd> $$3 = $$1.d(lu.aO);
            jm.c<dzd> $$4 = $$3.g(dzd.c);
            deh $$5 = new deh($$0);
            dzb $$6 = new dzb((dea)$$5, $$4);
            return $$2.a((ka)$$1, $$6);
        };
    }
}

