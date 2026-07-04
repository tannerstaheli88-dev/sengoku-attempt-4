/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import javax.annotation.Nullable;

public class dhd
extends dfy {
    public static final MapCodec<dhd> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)lt.e.r().fieldOf("plant").forGetter($$0 -> $$0.e), dhd.u()).apply((Applicative)$$02, dhd::new));
    public static final int b = 5;
    public static final duc c = dts.au;
    protected static final exv d = dfy.a(1.0, 0.0, 1.0, 15.0, 15.0, 15.0);
    private final dfy e;

    public MapCodec<dhd> a() {
        return a;
    }

    protected dhd(dfy $$0, dtb.d $$1) {
        super($$1);
        this.e = $$0;
        this.k((dtc)((dtc)this.E.b()).a(c, 0));
    }

    @Override
    protected void a(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        if (!$$0.a((dcz)$$1, $$2)) {
            $$1.b($$2, true);
        }
    }

    @Override
    protected boolean d_(dtc $$0) {
        return $$0.c(c) < 5;
    }

    @Override
    public exv b_(dtc $$0, dcc $$1, jd $$2) {
        return d;
    }

    @Override
    protected void b(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        jd $$4 = $$2.d();
        if (!$$1.u($$4) || $$4.v() >= $$1.am()) {
            return;
        }
        int $$5 = $$0.c(c);
        if ($$5 >= 5) {
            return;
        }
        boolean $$6 = false;
        boolean $$7 = false;
        dtc $$8 = $$1.a_($$2.e());
        if ($$8.a(dga.fz)) {
            $$6 = true;
        } else if ($$8.a(this.e)) {
            int $$9 = 1;
            for (int $$10 = 0; $$10 < 4; ++$$10) {
                dtc $$11 = $$1.a_($$2.c($$9 + 1));
                if ($$11.a(this.e)) {
                    ++$$9;
                    continue;
                }
                if (!$$11.a(dga.fz)) break;
                $$7 = true;
                break;
            }
            if ($$9 < 2 || $$9 <= $$3.a($$7 ? 5 : 4)) {
                $$6 = true;
            }
        } else if ($$8.i()) {
            $$6 = true;
        }
        if ($$6 && dhd.b($$1, $$4, null) && $$1.u($$2.b(2))) {
            $$1.a($$2, dhe.a((dcc)$$1, $$2, this.e.o()), 2);
            this.a((dcw)$$1, $$4, $$5);
        } else if ($$5 < 4) {
            int $$12 = $$3.a(4);
            if ($$7) {
                ++$$12;
            }
            boolean $$13 = false;
            for (int $$14 = 0; $$14 < $$12; ++$$14) {
                ji $$15 = ji.c.a.a($$3);
                jd $$16 = $$2.a($$15);
                if (!$$1.u($$16) || !$$1.u($$16.e()) || !dhd.b($$1, $$16, $$15.g())) continue;
                this.a((dcw)$$1, $$16, $$5 + 1);
                $$13 = true;
            }
            if ($$13) {
                $$1.a($$2, dhe.a((dcc)$$1, $$2, this.e.o()), 2);
            } else {
                this.a($$1, $$2);
            }
        } else {
            this.a($$1, $$2);
        }
    }

    private void a(dcw $$0, jd $$1, int $$2) {
        $$0.a($$1, (dtc)this.o().a(c, $$2), 2);
        $$0.c(1033, $$1, 0);
    }

    private void a(dcw $$0, jd $$1) {
        $$0.a($$1, (dtc)this.o().a(c, 5), 2);
        $$0.c(1034, $$1, 0);
    }

    private static boolean b(dcz $$0, jd $$1, @Nullable ji $$2) {
        for (ji $$3 : ji.c.a) {
            if ($$3 == $$2 || $$0.u($$1.a($$3))) continue;
            return false;
        }
        return true;
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$1 != ji.b && !$$0.a($$3, $$4)) {
            $$3.a($$4, this, 1);
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    protected boolean a(dtc $$0, dcz $$1, jd $$2) {
        dtc $$3 = $$1.a_($$2.e());
        if ($$3.a(this.e) || $$3.a(dga.fz)) {
            return true;
        }
        if (!$$3.i()) {
            return false;
        }
        boolean $$4 = false;
        for (ji $$5 : ji.c.a) {
            dtc $$6 = $$1.a_($$2.a($$5));
            if ($$6.a(this.e)) {
                if ($$4) {
                    return false;
                }
                $$4 = true;
                continue;
            }
            if ($$6.i()) continue;
            return false;
        }
        return $$4;
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{c});
    }

    public static void a(dcx $$0, jd $$1, ayw $$2, int $$3) {
        $$0.a($$1, dhe.a((dcc)$$0, $$1, dga.ku.o()), 2);
        dhd.a($$0, $$1, $$2, $$1, $$3, 0);
    }

    private static void a(dcx $$0, jd $$1, ayw $$2, jd $$3, int $$4, int $$5) {
        dfy $$6 = dga.ku;
        int $$7 = $$2.a(4) + 1;
        if ($$5 == 0) {
            ++$$7;
        }
        for (int $$8 = 0; $$8 < $$7; ++$$8) {
            jd $$9 = $$1.b($$8 + 1);
            if (!dhd.b($$0, $$9, null)) {
                return;
            }
            $$0.a($$9, dhe.a((dcc)$$0, $$9, $$6.o()), 2);
            $$0.a($$9.e(), dhe.a((dcc)$$0, $$9.e(), $$6.o()), 2);
        }
        boolean $$10 = false;
        if ($$5 < 4) {
            int $$11 = $$2.a(4);
            if ($$5 == 0) {
                ++$$11;
            }
            for (int $$12 = 0; $$12 < $$11; ++$$12) {
                ji $$13 = ji.c.a.a($$2);
                jd $$14 = $$1.b($$7).a($$13);
                if (Math.abs($$14.u() - $$3.u()) >= $$4 || Math.abs($$14.w() - $$3.w()) >= $$4 || !$$0.u($$14) || !$$0.u($$14.e()) || !dhd.b($$0, $$14, $$13.g())) continue;
                $$10 = true;
                $$0.a($$14, dhe.a((dcc)$$0, $$14, $$6.o()), 2);
                $$0.a($$14.a($$13.g()), dhe.a((dcc)$$0, $$14.a($$13.g()), $$6.o()), 2);
                dhd.a($$0, $$14, $$2, $$3, $$4, $$5 + 1);
            }
        }
        if (!$$10) {
            $$0.a($$1.b($$7), (dtc)dga.kv.o().a(c, 5), 2);
        }
    }

    @Override
    protected void a(dcw $$0, dtc $$1, ewy $$2, cnp $$3) {
        jd $$4 = $$2.a();
        if (!$$0.B && $$3.a($$0, $$4) && $$3.b($$0)) {
            $$0.a($$4, true, $$3);
        }
    }
}

