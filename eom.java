/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 */
import com.google.common.annotations.VisibleForTesting;

public final class eom
extends eov<eon.a, eon> {
    private final jd.a g = new jd.a();

    public eom(dvl $$0) {
        this($$0, new eon($$0));
    }

    @VisibleForTesting
    public eom(dvl $$0, eon $$1) {
        super($$0, $$1);
    }

    @Override
    protected void a(long $$0) {
        int $$4;
        long $$1 = kf.e($$0);
        if (!((eon)this.f).b($$1)) {
            return;
        }
        dtc $$2 = this.c(this.g.f($$0));
        int $$3 = this.a($$0, $$2);
        if ($$3 < ($$4 = ((eon)this.f).e($$0))) {
            ((eon)this.f).a($$0, 0);
            this.b($$0, eov.a.a($$4));
        } else {
            this.b($$0, c);
        }
        if ($$3 > 0) {
            this.c($$0, eov.a.a($$3, eom.a($$2)));
        }
    }

    @Override
    protected void a(long $$0, long $$1, int $$2) {
        dtc $$3 = null;
        for (ji $$4 : d) {
            int $$6;
            int $$7;
            long $$5;
            if (!eov.a.a($$1, $$4) || !((eon)this.f).b(kf.e($$5 = jd.a($$0, $$4))) || ($$7 = $$2 - 1) <= ($$6 = ((eon)this.f).e($$5))) continue;
            this.g.f($$5);
            dtc $$8 = this.c(this.g);
            int $$9 = $$2 - this.a($$8, this.g);
            if ($$9 <= $$6) continue;
            if ($$3 == null) {
                dtc dtc2 = $$3 = eov.a.b($$1) ? dga.a.o() : this.c(this.g.f($$0));
            }
            if (this.a($$0, $$3, $$5, $$8, $$4)) continue;
            ((eon)this.f).a($$5, $$9);
            if ($$9 <= 1) continue;
            this.c($$5, eov.a.a($$9, eom.a($$8), $$4.g()));
        }
    }

    @Override
    protected void a(long $$0, long $$1) {
        int $$2 = eov.a.a($$1);
        for (ji $$3 : d) {
            int $$5;
            long $$4;
            if (!eov.a.a($$1, $$3) || !((eon)this.f).b(kf.e($$4 = jd.a($$0, $$3))) || ($$5 = ((eon)this.f).e($$4)) == 0) continue;
            if ($$5 <= $$2 - 1) {
                dtc $$6 = this.c(this.g.f($$4));
                int $$7 = this.a($$4, $$6);
                ((eon)this.f).a($$4, 0);
                if ($$7 < $$5) {
                    this.b($$4, eov.a.a($$5, $$3.g()));
                }
                if ($$7 <= 0) continue;
                this.c($$4, eov.a.a($$7, eom.a($$6)));
                continue;
            }
            this.c($$4, eov.a.b($$5, false, $$3.g()));
        }
    }

    private int a(long $$0, dtc $$1) {
        int $$2 = $$1.h();
        if ($$2 > 0 && ((eon)this.f).j(kf.e($$0))) {
            return $$2;
        }
        return 0;
    }

    @Override
    public void b(dcd $$02) {
        this.a($$02, true);
        dvk $$12 = this.e.c($$02.e, $$02.f);
        if ($$12 != null) {
            $$12.a((jd $$0, dtc $$1) -> {
                int $$2 = $$1.h();
                this.c($$0.a(), eov.a.a($$2, eom.a($$1)));
            });
        }
    }
}

