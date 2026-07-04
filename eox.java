/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  org.jetbrains.annotations.VisibleForTesting
 */
import java.util.Objects;
import javax.annotation.Nullable;
import org.jetbrains.annotations.VisibleForTesting;

public final class eox
extends eov<eoy.a, eoy> {
    private static final long g = eov.a.a(15);
    private static final long h = eov.a.a(15, ji.b);
    private static final long i = eov.a.a(15, false, ji.b);
    private final jd.a j = new jd.a();
    private final eoo k;

    public eox(dvl $$0) {
        this($$0, new eoy($$0));
    }

    @VisibleForTesting
    protected eox(dvl $$0, eoy $$1) {
        super($$0, $$1);
        this.k = new eoo($$0.q());
    }

    private static boolean a(int $$0) {
        return $$0 == 15;
    }

    private int a(int $$0, int $$1, int $$2) {
        eoo $$3 = this.b(kf.a($$0), kf.a($$1));
        if ($$3 == null) {
            return $$2;
        }
        return $$3.a(kf.b($$0), kf.b($$1));
    }

    @Nullable
    private eoo b(int $$0, int $$1) {
        dvk $$2 = this.e.c($$0, $$1);
        return $$2 != null ? $$2.B() : null;
    }

    @Override
    protected void a(long $$0) {
        boolean $$6;
        int $$5;
        int $$1 = jd.a($$0);
        int $$2 = jd.b($$0);
        int $$3 = jd.c($$0);
        long $$4 = kf.e($$0);
        int n2 = $$5 = ((eoy)this.f).j($$4) ? this.a($$1, $$3, Integer.MAX_VALUE) : Integer.MAX_VALUE;
        if ($$5 != Integer.MAX_VALUE) {
            this.b($$1, $$3, $$5);
        }
        if (!((eoy)this.f).b($$4)) {
            return;
        }
        boolean bl2 = $$6 = $$2 >= $$5;
        if ($$6) {
            this.b($$0, h);
            this.c($$0, i);
        } else {
            int $$7 = ((eoy)this.f).e($$0);
            if ($$7 > 0) {
                ((eoy)this.f).a($$0, 0);
                this.b($$0, eov.a.a($$7));
            } else {
                this.b($$0, c);
            }
        }
    }

    private void b(int $$0, int $$1, int $$2) {
        int $$3 = kf.c(((eoy)this.f).c());
        this.a($$0, $$1, $$2, $$3);
        this.b($$0, $$1, $$2, $$3);
    }

    private void a(int $$0, int $$1, int $$2, int $$3) {
        if ($$2 <= $$3) {
            return;
        }
        int $$4 = kf.a($$0);
        int $$5 = kf.a($$1);
        int $$6 = $$2 - 1;
        int $$7 = kf.a($$6);
        while (((eoy)this.f).a($$7)) {
            if (((eoy)this.f).b(kf.b($$4, $$7, $$5))) {
                int $$8 = kf.c($$7);
                int $$9 = $$8 + 15;
                for (int $$10 = Math.min($$9, $$6); $$10 >= $$8; --$$10) {
                    long $$11 = jd.a($$0, $$10, $$1);
                    if (!eox.a(((eoy)this.f).e($$11))) {
                        return;
                    }
                    ((eoy)this.f).a($$11, 0);
                    this.b($$11, $$10 == $$2 - 1 ? g : h);
                }
            }
            --$$7;
        }
    }

    private void b(int $$0, int $$1, int $$2, int $$3) {
        int $$4 = kf.a($$0);
        int $$5 = kf.a($$1);
        int $$6 = Math.max(Math.max(this.a($$0 - 1, $$1, Integer.MIN_VALUE), this.a($$0 + 1, $$1, Integer.MIN_VALUE)), Math.max(this.a($$0, $$1 - 1, Integer.MIN_VALUE), this.a($$0, $$1 + 1, Integer.MIN_VALUE)));
        int $$7 = Math.max($$2, $$3);
        long $$8 = kf.b($$4, kf.a($$7), $$5);
        while (!((eoy)this.f).l($$8)) {
            if (((eoy)this.f).b($$8)) {
                int $$9 = kf.c(kf.c($$8));
                int $$10 = $$9 + 15;
                for (int $$11 = Math.max($$9, $$7); $$11 <= $$10; ++$$11) {
                    long $$12 = jd.a($$0, $$11, $$1);
                    if (eox.a(((eoy)this.f).e($$12))) {
                        return;
                    }
                    ((eoy)this.f).a($$12, 15);
                    if ($$11 >= $$6 && $$11 != $$2) continue;
                    this.c($$12, i);
                }
            }
            $$8 = kf.a($$8, ji.b);
        }
    }

    @Override
    protected void a(long $$0, long $$1, int $$2) {
        dtc $$3 = null;
        int $$4 = this.d($$0);
        for (ji $$5 : d) {
            int $$7;
            int $$8;
            long $$6;
            if (!eov.a.a($$1, $$5) || !((eoy)this.f).b(kf.e($$6 = jd.a($$0, $$5))) || ($$8 = $$2 - 1) <= ($$7 = ((eoy)this.f).e($$6))) continue;
            this.j.f($$6);
            dtc $$9 = this.c(this.j);
            int $$10 = $$2 - this.a($$9, this.j);
            if ($$10 <= $$7) continue;
            if ($$3 == null) {
                dtc dtc2 = $$3 = eov.a.b($$1) ? dga.a.o() : this.c(this.j.f($$0));
            }
            if (this.a($$0, $$3, $$6, $$9, $$5)) continue;
            ((eoy)this.f).a($$6, $$10);
            if ($$10 > 1) {
                this.c($$6, eov.a.a($$10, eox.a($$9), $$5.g()));
            }
            this.a($$6, $$5, $$10, true, $$4);
        }
    }

    @Override
    protected void a(long $$0, long $$1) {
        int $$2 = this.d($$0);
        int $$3 = eov.a.a($$1);
        for (ji $$4 : d) {
            int $$6;
            long $$5;
            if (!eov.a.a($$1, $$4) || !((eoy)this.f).b(kf.e($$5 = jd.a($$0, $$4))) || ($$6 = ((eoy)this.f).e($$5)) == 0) continue;
            if ($$6 <= $$3 - 1) {
                ((eoy)this.f).a($$5, 0);
                this.b($$5, eov.a.a($$6, $$4.g()));
                this.a($$5, $$4, $$6, false, $$2);
                continue;
            }
            this.c($$5, eov.a.b($$6, false, $$4.g()));
        }
    }

    private int d(long $$0) {
        int $$1 = jd.b($$0);
        int $$2 = kf.b($$1);
        if ($$2 != 0) {
            return 0;
        }
        int $$3 = jd.a($$0);
        int $$4 = jd.c($$0);
        int $$5 = kf.b($$3);
        int $$6 = kf.b($$4);
        if ($$5 == 0 || $$5 == 15 || $$6 == 0 || $$6 == 15) {
            int $$7 = kf.a($$3);
            int $$8 = kf.a($$1);
            int $$9 = kf.a($$4);
            int $$10 = 0;
            while (!((eoy)this.f).b(kf.b($$7, $$8 - $$10 - 1, $$9)) && ((eoy)this.f).a($$8 - $$10 - 1)) {
                ++$$10;
            }
            return $$10;
        }
        return 0;
    }

    private void a(long $$0, ji $$1, int $$2, boolean $$3, int $$4) {
        if ($$4 == 0) {
            return;
        }
        int $$5 = jd.a($$0);
        int $$6 = jd.c($$0);
        if (!eox.a($$1, kf.b($$5), kf.b($$6))) {
            return;
        }
        int $$7 = jd.b($$0);
        int $$8 = kf.a($$5);
        int $$9 = kf.a($$6);
        int $$10 = kf.a($$7) - 1;
        int $$11 = $$10 - $$4 + 1;
        while ($$10 >= $$11) {
            if (!((eoy)this.f).b(kf.b($$8, $$10, $$9))) {
                --$$10;
                continue;
            }
            int $$12 = kf.c($$10);
            for (int $$13 = 15; $$13 >= 0; --$$13) {
                long $$14 = jd.a($$5, $$12 + $$13, $$6);
                if ($$3) {
                    ((eoy)this.f).a($$14, $$2);
                    if ($$2 <= 1) continue;
                    this.c($$14, eov.a.a($$2, true, $$1.g()));
                    continue;
                }
                ((eoy)this.f).a($$14, 0);
                this.b($$14, eov.a.a($$2, $$1.g()));
            }
            --$$10;
        }
    }

    private static boolean a(ji $$0, int $$1, int $$2) {
        return switch ($$0) {
            case ji.c -> {
                if ($$2 == 15) {
                    yield true;
                }
                yield false;
            }
            case ji.d -> {
                if ($$2 == 0) {
                    yield true;
                }
                yield false;
            }
            case ji.e -> {
                if ($$1 == 15) {
                    yield true;
                }
                yield false;
            }
            case ji.f -> {
                if ($$1 == 0) {
                    yield true;
                }
                yield false;
            }
            default -> false;
        };
    }

    @Override
    public void a(dcd $$0, boolean $$1) {
        super.a($$0, $$1);
        if ($$1) {
            eoo $$2 = Objects.requireNonNullElse(this.b($$0.e, $$0.f), this.k);
            int $$3 = $$2.a() - 1;
            int $$4 = kf.a($$3) + 1;
            long $$5 = kf.b($$0.e, $$0.f);
            int $$6 = ((eoy)this.f).m($$5);
            int $$7 = Math.max(((eoy)this.f).c(), $$4);
            for (int $$8 = $$6 - 1; $$8 >= $$7; --$$8) {
                dvd $$9 = ((eoy)this.f).c(kf.b($$0.e, $$8, $$0.f));
                if ($$9 == null || !$$9.d()) continue;
                $$9.a(15);
            }
        }
    }

    @Override
    public void b(dcd $$0) {
        long $$1 = kf.b($$0.e, $$0.f);
        ((eoy)this.f).b($$1, true);
        eoo $$2 = Objects.requireNonNullElse(this.b($$0.e, $$0.f), this.k);
        eoo $$3 = Objects.requireNonNullElse(this.b($$0.e, $$0.f - 1), this.k);
        eoo $$4 = Objects.requireNonNullElse(this.b($$0.e, $$0.f + 1), this.k);
        eoo $$5 = Objects.requireNonNullElse(this.b($$0.e - 1, $$0.f), this.k);
        eoo $$6 = Objects.requireNonNullElse(this.b($$0.e + 1, $$0.f), this.k);
        int $$7 = ((eoy)this.f).m($$1);
        int $$8 = ((eoy)this.f).c();
        int $$9 = kf.c($$0.e);
        int $$10 = kf.c($$0.f);
        for (int $$11 = $$7 - 1; $$11 >= $$8; --$$11) {
            long $$12 = kf.b($$0.e, $$11, $$0.f);
            dvd $$13 = ((eoy)this.f).c($$12);
            if ($$13 == null) continue;
            int $$14 = kf.c($$11);
            int $$15 = $$14 + 15;
            boolean $$16 = false;
            for (int $$17 = 0; $$17 < 16; ++$$17) {
                for (int $$18 = 0; $$18 < 16; ++$$18) {
                    int $$19 = $$2.a($$18, $$17);
                    if ($$19 > $$15) continue;
                    int $$20 = $$17 == 0 ? $$3.a($$18, 15) : $$2.a($$18, $$17 - 1);
                    int $$21 = $$17 == 15 ? $$4.a($$18, 0) : $$2.a($$18, $$17 + 1);
                    int $$22 = $$18 == 0 ? $$5.a(15, $$17) : $$2.a($$18 - 1, $$17);
                    int $$23 = $$18 == 15 ? $$6.a(0, $$17) : $$2.a($$18 + 1, $$17);
                    int $$24 = Math.max(Math.max($$20, $$21), Math.max($$22, $$23));
                    for (int $$25 = $$15; $$25 >= Math.max($$14, $$19); --$$25) {
                        $$13.a($$18, kf.b($$25), $$17, 15);
                        if ($$25 != $$19 && $$25 >= $$24) continue;
                        long $$26 = jd.a($$9 + $$18, $$25, $$10 + $$17);
                        this.c($$26, eov.a.a($$25 == $$19, $$25 < $$20, $$25 < $$21, $$25 < $$22, $$25 < $$23));
                    }
                    if ($$19 >= $$14) continue;
                    $$16 = true;
                }
            }
            if (!$$16) break;
        }
    }
}

