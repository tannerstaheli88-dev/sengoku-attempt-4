/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.Optional;
import javax.annotation.Nullable;

public class cmr
implements dcj {
    private static final int b = 1200;
    public static final int a = 24000;
    private static final int c = 25;
    private static final int d = 75;
    private static final int e = 25;
    private static final int f = 10;
    private static final int g = 10;
    private final ayw h = ayw.a();
    private final erk i;
    private int j;
    private int k;
    private int l;

    public cmr(erk $$0) {
        this.i = $$0;
        this.j = 1200;
        this.k = $$0.t();
        this.l = $$0.u();
        if (this.k == 0 && this.l == 0) {
            this.k = 24000;
            $$0.d(this.k);
            this.l = 25;
            $$0.e(this.l);
        }
    }

    @Override
    public int a(aqu $$0, boolean $$1, boolean $$2) {
        if (!$$0.ab().b(dcs.L)) {
            return 0;
        }
        if (--this.j > 0) {
            return 0;
        }
        this.j = 1200;
        this.k -= 1200;
        this.i.d(this.k);
        if (this.k > 0) {
            return 0;
        }
        this.k = 24000;
        if (!$$0.ab().b(dcs.e)) {
            return 0;
        }
        int $$3 = this.l;
        this.l = ayo.a(this.l + 25, 25, 75);
        this.i.e(this.l);
        if (this.h.a(100) > $$3) {
            return 0;
        }
        if (this.a($$0)) {
            this.l = 25;
            return 1;
        }
        return 0;
    }

    private boolean a(aqu $$02) {
        aqv $$1 = $$02.j();
        if ($$1 == null) {
            return true;
        }
        if (this.h.a(10) != 0) {
            return false;
        }
        jd $$2 = $$1.do();
        int $$3 = 48;
        ces $$4 = $$02.y();
        Optional<jd> $$5 = $$4.d($$0 -> $$0.a(cew.o), $$0 -> true, $$2, 48, ces.b.c);
        jd $$6 = $$5.orElse($$2);
        jd $$7 = this.a((dcz)$$02, $$6, 48);
        if ($$7 != null && this.a($$02, $$7)) {
            if ($$02.t($$7).a(awd.ah)) {
                return false;
            }
            cmq $$8 = bsx.bl.a($$02, $$7, btr.h);
            if ($$8 != null) {
                for (int $$9 = 0; $$9 < 2; ++$$9) {
                    this.a($$02, $$8, 4);
                }
                this.i.a($$8.cz());
                $$8.u(48000);
                $$8.h($$6);
                $$8.a($$6, 16);
                return true;
            }
        }
        return false;
    }

    private void a(aqu $$0, cmq $$1, int $$2) {
        jd $$3 = this.a((dcz)$$0, $$1.do(), $$2);
        if ($$3 == null) {
            return;
        }
        chq $$4 = bsx.be.a($$0, $$3, btr.h);
        if ($$4 == null) {
            return;
        }
        $$4.b((bsr)$$1, true);
    }

    @Nullable
    private jd a(dcz $$0, jd $$1, int $$2) {
        jd $$3 = null;
        bui $$4 = buk.a(bsx.bl);
        for (int $$5 = 0; $$5 < 10; ++$$5) {
            int $$7;
            int $$8;
            int $$6 = $$1.u() + this.h.a($$2 * 2) - $$2;
            jd $$9 = new jd($$6, $$8 = $$0.a(dyy.a.b, $$6, $$7 = $$1.w() + this.h.a($$2 * 2) - $$2), $$7);
            if (!$$4.isSpawnPositionOk($$0, $$9, bsx.bl)) continue;
            $$3 = $$9;
            break;
        }
        return $$3;
    }

    private boolean a(dcc $$0, jd $$1) {
        for (jd $$2 : jd.c($$1, $$1.b(1, 2, 1))) {
            if ($$0.a_($$2).k($$0, $$2).c()) continue;
            return false;
        }
        return true;
    }
}

