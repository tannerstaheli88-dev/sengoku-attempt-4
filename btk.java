/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Either
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.util.Either;
import java.util.Optional;
import java.util.UUID;
import javax.annotation.Nullable;

public interface btk {
    public static final String b_ = "leash";
    public static final double q_ = 10.0;
    public static final double r_ = 6.0;

    @Nullable
    public a X_();

    public void a(@Nullable a var1);

    default public boolean N_() {
        return this.X_() != null && this.X_().a != null;
    }

    default public boolean O_() {
        return this.X_() != null;
    }

    default public boolean q() {
        return this.y() && !this.N_();
    }

    default public boolean y() {
        return true;
    }

    default public void h_(int $$0) {
        this.a(new a($$0));
        btk.a((bsr)((Object)this), false, false);
    }

    @Nullable
    default public a c(ub $$0) {
        Either $$1;
        if ($$0.b(b_, 10)) {
            return new a((Either<UUID, jd>)Either.left((Object)$$0.p(b_).a("UUID")));
        }
        if ($$0.b(b_, 11) && ($$1 = (Either)uq.a($$0, b_).map(Either::right).orElse(null)) != null) {
            return new a((Either<UUID, jd>)$$1);
        }
        return null;
    }

    default public void a(ub $$02, @Nullable a $$1) {
        if ($$1 == null) {
            return;
        }
        Either $$2 = $$1.b;
        bsr bsr2 = $$1.a;
        if (bsr2 instanceof cjb) {
            cjb $$3 = (cjb)bsr2;
            $$2 = Either.right((Object)$$3.t());
        } else if ($$1.a != null) {
            $$2 = Either.left((Object)$$1.a.cz());
        }
        if ($$2 == null) {
            return;
        }
        $$02.a(b_, (uy)$$2.map($$0 -> {
            ub $$1 = new ub();
            $$1.a("UUID", (UUID)$$0);
            return $$1;
        }, uq::a));
    }

    private static <E extends bsr> void a(E $$0, a $$1) {
        dcw dcw2;
        if ($$1.b != null && (dcw2 = $$0.dO()) instanceof aqu) {
            aqu $$2 = (aqu)dcw2;
            Optional $$3 = $$1.b.left();
            Optional $$4 = $$1.b.right();
            if ($$3.isPresent()) {
                bsr $$5 = $$2.a((UUID)$$3.get());
                if ($$5 != null) {
                    btk.a($$0, $$5, true);
                    return;
                }
            } else if ($$4.isPresent()) {
                btk.a($$0, (bsr)cjb.b($$2, (jd)$$4.get()), true);
                return;
            }
            if ($$0.ai > 100) {
                $$0.a((dcv)cut.uK);
                ((btk)((Object)$$0)).a(null);
            }
        }
    }

    default public void a(boolean $$0, boolean $$1) {
        btk.a((bsr)((Object)this), $$0, $$1);
    }

    private static <E extends bsr> void a(E $$0, boolean $$1, boolean $$2) {
        a $$3 = ((btk)((Object)$$0)).X_();
        if ($$3 != null && $$3.a != null) {
            dcw dcw2;
            ((btk)((Object)$$0)).a(null);
            if (!$$0.dO().B && $$2) {
                $$0.a((dcv)cut.uK);
            }
            if ($$1 && (dcw2 = $$0.dO()) instanceof aqu) {
                aqu $$4 = (aqu)dcw2;
                $$4.l().b($$0, new afa($$0, null));
            }
        }
    }

    public static <E extends bsr> void b_(E $$0) {
        bsr $$2;
        a $$1 = ((btk)((Object)$$0)).X_();
        if ($$1 != null && $$1.b != null) {
            btk.a($$0, $$1);
        }
        if ($$1 == null || $$1.a == null) {
            return;
        }
        if (!$$0.bE() || !$$1.a.bE()) {
            btk.a($$0, true, true);
        }
        if (($$2 = ((btk)((Object)$$0)).A()) != null && $$2.dO() == $$0.dO()) {
            float $$3 = $$0.f($$2);
            if (!((btk)((Object)$$0)).a($$2, $$3)) {
                return;
            }
            if ((double)$$3 > 10.0) {
                ((btk)((Object)$$0)).z();
            } else if ((double)$$3 > 6.0) {
                ((btk)((Object)$$0)).b($$2, $$3);
                $$0.cr();
            } else {
                ((btk)((Object)$$0)).b($$2);
            }
        }
    }

    default public boolean a(bsr $$0, float $$1) {
        return true;
    }

    default public void z() {
        this.a(true, true);
    }

    default public void b(bsr $$0) {
    }

    default public void b(bsr $$0, float $$1) {
        btk.a((bsr)((Object)this), $$0, $$1);
    }

    private static <E extends bsr> void a(E $$0, bsr $$1, float $$2) {
        double $$3 = ($$1.dt() - $$0.dt()) / (double)$$2;
        double $$4 = ($$1.dv() - $$0.dv()) / (double)$$2;
        double $$5 = ($$1.dz() - $$0.dz()) / (double)$$2;
        $$0.i($$0.dr().b(Math.copySign($$3 * $$3 * 0.4, $$3), Math.copySign($$4 * $$4 * 0.4, $$4), Math.copySign($$5 * $$5 * 0.4, $$5)));
    }

    default public void b(bsr $$0, boolean $$1) {
        btk.a((bsr)((Object)this), $$0, $$1);
    }

    private static <E extends bsr> void a(E $$0, bsr $$1, boolean $$2) {
        dcw dcw2;
        a $$3 = ((btk)((Object)$$0)).X_();
        if ($$3 == null) {
            $$3 = new a($$1);
            ((btk)((Object)$$0)).a($$3);
        } else {
            $$3.a($$1);
        }
        if ($$2 && (dcw2 = $$0.dO()) instanceof aqu) {
            aqu $$4 = (aqu)dcw2;
            $$4.l().b($$0, new afa($$0, $$1));
        }
        if ($$0.bS()) {
            $$0.ad();
        }
    }

    @Nullable
    default public bsr A() {
        return btk.c((bsr)((Object)this));
    }

    @Nullable
    private static <E extends bsr> bsr c(E $$0) {
        bsr bsr2;
        a $$1 = ((btk)((Object)$$0)).X_();
        if ($$1 == null) {
            return null;
        }
        if ($$1.c != 0 && $$0.dO().B && (bsr2 = $$0.dO().a($$1.c)) instanceof bsr) {
            bsr $$2 = bsr2;
            $$1.a($$2);
        }
        return $$1.a;
    }

    public static final class a {
        int c;
        @Nullable
        public bsr a;
        @Nullable
        public Either<UUID, jd> b;

        a(Either<UUID, jd> $$0) {
            this.b = $$0;
        }

        a(bsr $$0) {
            this.a = $$0;
        }

        a(int $$0) {
            this.c = $$0;
        }

        public void a(bsr $$0) {
            this.a = $$0;
            this.b = null;
            this.c = 0;
        }
    }
}

