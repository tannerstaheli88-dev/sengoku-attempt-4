/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.Comparator;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Predicate;
import javax.annotation.Nullable;

public class bvj {
    private bvj() {
    }

    public static void a(btn $$0, btn $$1, float $$2, int $$3) {
        bvj.c($$0, $$1);
        bvj.b($$0, $$1, $$2, $$3);
    }

    public static boolean a(buq<?> $$0, btn $$1) {
        Optional<ccu> $$2 = $$0.c(ccs.h);
        return $$2.isPresent() && $$2.get().a($$1);
    }

    public static boolean a(buq<?> $$0, ccs<? extends btn> $$12, bsx<?> $$2) {
        return bvj.a($$0, $$12, (btn $$1) -> $$1.am() == $$2);
    }

    private static boolean a(buq<?> $$0, ccs<? extends btn> $$12, Predicate<btn> $$2) {
        return $$0.c($$12).filter($$2).filter(btn::bE).filter($$1 -> bvj.a($$0, $$1)).isPresent();
    }

    private static void c(btn $$0, btn $$1) {
        bvj.a($$0, $$1);
        bvj.a($$1, $$0);
    }

    public static void a(btn $$0, btn $$1) {
        $$0.dT().a(ccs.n, new bvs($$1, true));
    }

    private static void b(btn $$0, btn $$1, float $$2, int $$3) {
        bvj.a($$0, (bsr)$$1, $$2, $$3);
        bvj.a($$1, (bsr)$$0, $$2, $$3);
    }

    public static void a(btn $$0, bsr $$1, float $$2, int $$3) {
        bvj.a($$0, new bvs($$1, true), $$2, $$3);
    }

    public static void a(btn $$0, jd $$1, float $$2, int $$3) {
        bvj.a($$0, new bvk($$1), $$2, $$3);
    }

    public static void a(btn $$0, bwv $$1, float $$2, int $$3) {
        ccv $$4 = new ccv($$1, $$2, $$3);
        $$0.dT().a(ccs.n, $$1);
        $$0.dT().a(ccs.m, $$4);
    }

    public static void a(btn $$0, cuq $$1, exc $$2) {
        exc $$3 = new exc(0.3f, 0.3f, 0.3f);
        bvj.a($$0, $$1, $$2, $$3, 0.3f);
    }

    public static void a(btn $$0, cuq $$1, exc $$2, exc $$3, float $$4) {
        double $$5 = $$0.dx() - (double)$$4;
        cjh $$6 = new cjh($$0.dO(), $$0.dt(), $$5, $$0.dz(), $$1);
        $$6.b((bsr)$$0);
        exc $$7 = $$2.d($$0.dm());
        $$7 = $$7.d().d($$3.c, $$3.d, $$3.e);
        $$6.i($$7);
        $$6.v();
        $$0.dO().b($$6);
    }

    public static kf a(aqu $$0, kf $$1, int $$22) {
        int $$3 = $$0.b($$1);
        return kf.a($$1, $$22).filter($$2 -> $$0.b((kf)$$2) < $$3).min(Comparator.comparingInt($$0::b)).orElse($$1);
    }

    public static boolean a(btp $$0, btn $$1, int $$2) {
        cvn $$3;
        cul cul2 = $$0.eT().g();
        if (cul2 instanceof cvn && $$0.a($$3 = (cvn)cul2)) {
            int $$4 = $$3.c() - $$2;
            return $$0.a((bsr)$$1, (double)$$4);
        }
        return $$0.i($$1);
    }

    public static boolean a(btn $$0, btn $$1, double $$2) {
        Optional<btn> $$3 = $$0.dT().c(ccs.o);
        if ($$3.isEmpty()) {
            return false;
        }
        double $$4 = $$0.g($$3.get().dm());
        double $$5 = $$0.g($$1.dm());
        return $$5 > $$4 + $$2 * $$2;
    }

    public static boolean b(btn $$0, btn $$1) {
        buq<ccu> $$2 = $$0.dT();
        if (!$$2.a(ccs.h)) {
            return false;
        }
        return $$2.c(ccs.h).get().a($$1);
    }

    public static btn a(btn $$0, Optional<btn> $$1, btn $$2) {
        if ($$1.isEmpty()) {
            return $$2;
        }
        return bvj.a($$0, $$1.get(), $$2);
    }

    public static btn a(btn $$0, btn $$1, btn $$2) {
        exc $$3 = $$1.dm();
        exc $$4 = $$2.dm();
        return $$0.g($$3) < $$0.g($$4) ? $$1 : $$2;
    }

    public static Optional<btn> a(btn $$02, ccs<UUID> $$12) {
        Optional<UUID> $$2 = $$02.dT().c($$12);
        return $$2.map($$1 -> ((aqu)$$02.dO()).a((UUID)$$1)).map($$0 -> {
            btn $$1;
            return $$0 instanceof btn ? ($$1 = (btn)$$0) : null;
        });
    }

    @Nullable
    public static exc a(btw $$0, int $$1, int $$2) {
        exc $$3 = cej.a($$0, $$1, $$2);
        int $$4 = 0;
        while ($$3 != null && !$$0.dO().a_(jd.a($$3)).a(ept.b) && $$4++ < 10) {
            $$3 = cej.a($$0, $$1, $$2);
        }
        return $$3;
    }

    public static boolean a(btn $$0) {
        return $$0.dT().a(ccs.r);
    }
}

