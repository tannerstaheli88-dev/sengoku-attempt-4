/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.Optional;
import java.util.function.Predicate;
import javax.annotation.Nullable;

public final class cnr {
    private static final float a = 0.3f;

    public static exa a(bsr $$0, Predicate<bsr> $$1) {
        exc $$2 = $$0.dr();
        dcw $$3 = $$0.dO();
        exc $$4 = $$0.dm();
        return cnr.a($$4, $$0, $$1, $$2, $$3, 0.3f, dcf.a.a);
    }

    public static exa a(bsr $$0, Predicate<bsr> $$1, dcf.a $$2) {
        exc $$3 = $$0.dr();
        dcw $$4 = $$0.dO();
        exc $$5 = $$0.dm();
        return cnr.a($$5, $$0, $$1, $$3, $$4, 0.3f, $$2);
    }

    public static exa a(bsr $$0, Predicate<bsr> $$1, double $$2) {
        exc $$3 = $$0.g(0.0f).a($$2);
        dcw $$4 = $$0.dO();
        exc $$5 = $$0.by();
        return cnr.a($$5, $$0, $$1, $$3, $$4, 0.0f, dcf.a.a);
    }

    private static exa a(exc $$0, bsr $$1, Predicate<bsr> $$2, exc $$3, dcw $$4, float $$5, dcf.a $$6) {
        ewz $$9;
        exc $$7 = $$0.e($$3);
        exa $$8 = $$4.a(new dcf($$0, $$7, $$6, dcf.b.a, $$1));
        if (((exa)$$8).c() != exa.a.a) {
            $$7 = $$8.e();
        }
        if (($$9 = cnr.a($$4, $$1, $$0, $$7, $$1.cK().b($$3).g(1.0), $$2, $$5)) != null) {
            $$8 = $$9;
        }
        return $$8;
    }

    @Nullable
    public static ewz a(bsr $$0, exc $$1, exc $$2, ewx $$3, Predicate<bsr> $$4, double $$5) {
        dcw $$6 = $$0.dO();
        double $$7 = $$5;
        bsr $$8 = null;
        exc $$9 = null;
        for (bsr $$10 : $$6.a($$0, $$3, $$4)) {
            exc $$13;
            double $$14;
            ewx $$11 = $$10.cK().g($$10.bL());
            Optional<exc> $$12 = $$11.b($$1, $$2);
            if ($$11.d($$1)) {
                if (!($$7 >= 0.0)) continue;
                $$8 = $$10;
                $$9 = $$12.orElse($$1);
                $$7 = 0.0;
                continue;
            }
            if (!$$12.isPresent() || !(($$14 = $$1.g($$13 = $$12.get())) < $$7) && $$7 != 0.0) continue;
            if ($$10.cZ() == $$0.cZ()) {
                if ($$7 != 0.0) continue;
                $$8 = $$10;
                $$9 = $$13;
                continue;
            }
            $$8 = $$10;
            $$9 = $$13;
            $$7 = $$14;
        }
        if ($$8 == null) {
            return null;
        }
        return new ewz($$8, $$9);
    }

    @Nullable
    public static ewz a(dcw $$0, bsr $$1, exc $$2, exc $$3, ewx $$4, Predicate<bsr> $$5) {
        return cnr.a($$0, $$1, $$2, $$3, $$4, $$5, 0.3f);
    }

    @Nullable
    public static ewz a(dcw $$0, bsr $$1, exc $$2, exc $$3, ewx $$4, Predicate<bsr> $$5, float $$6) {
        double $$7 = Double.MAX_VALUE;
        bsr $$8 = null;
        for (bsr $$9 : $$0.a($$1, $$4, $$5)) {
            double $$12;
            ewx $$10 = $$9.cK().g($$6);
            Optional<exc> $$11 = $$10.b($$2, $$3);
            if (!$$11.isPresent() || !(($$12 = $$2.g($$11.get())) < $$7)) continue;
            $$8 = $$9;
            $$7 = $$12;
        }
        if ($$8 == null) {
            return null;
        }
        return new ewz($$8);
    }

    public static void a(bsr $$0, float $$1) {
        exc $$2 = $$0.dr();
        if ($$2.g() == 0.0) {
            return;
        }
        double $$3 = $$2.h();
        $$0.t((float)(ayo.d($$2.e, $$2.c) * 57.2957763671875) + 90.0f);
        $$0.u((float)(ayo.d($$3, $$2.d) * 57.2957763671875) - 90.0f);
        while ($$0.dG() - $$0.P < -180.0f) {
            $$0.P -= 360.0f;
        }
        while ($$0.dG() - $$0.P >= 180.0f) {
            $$0.P += 360.0f;
        }
        while ($$0.dE() - $$0.O < -180.0f) {
            $$0.O -= 360.0f;
        }
        while ($$0.dE() - $$0.O >= 180.0f) {
            $$0.O += 360.0f;
        }
        $$0.u(ayo.i($$1, $$0.P, $$0.dG()));
        $$0.t(ayo.i($$1, $$0.O, $$0.dE()));
    }

    public static bqq a(btn $$0, cul $$1) {
        return $$0.eT().a($$1) ? bqq.a : bqq.b;
    }

    public static cnd a(btn $$0, cuq $$1, float $$2, @Nullable cuq $$3) {
        csj $$4 = (csj)($$1.g() instanceof csj ? $$1.g() : cut.ow);
        cnd $$5 = $$4.a($$0.dO(), $$1, $$0, $$3);
        $$5.a($$2);
        return $$5;
    }
}

