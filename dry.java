/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class dry
extends drz {
    private static final Logger a = LogUtils.getLogger();
    private static final int b = 200;
    private static final int c = 40;
    private static final int d = 2400;
    private static final int e = 1;
    private static final int f = 10;
    private long g;
    private int h;
    @Nullable
    private jd i;
    private boolean j;

    public dry(jd $$0, dtc $$1) {
        super(dqj.v, $$0, $$1);
    }

    @Override
    protected void b(ub $$0, jo.a $$1) {
        super.b($$0, $$1);
        $$0.a("Age", this.g);
        if (this.i != null) {
            $$0.a("exit_portal", uq.a(this.i));
        }
        if (this.j) {
            $$0.a("ExactTeleport", true);
        }
    }

    @Override
    protected void a(ub $$02, jo.a $$1) {
        super.a($$02, $$1);
        this.g = $$02.i("Age");
        uq.a($$02, "exit_portal").filter(dcw::l).ifPresent($$0 -> {
            this.i = $$0;
        });
        this.j = $$02.q("ExactTeleport");
    }

    public static void a(dcw $$0, jd $$1, dtc $$2, dry $$3) {
        ++$$3.g;
        if ($$3.c()) {
            --$$3.h;
        }
    }

    public static void b(dcw $$0, jd $$1, dtc $$2, dry $$3) {
        boolean $$4 = $$3.b();
        boolean $$5 = $$3.c();
        ++$$3.g;
        if ($$5) {
            --$$3.h;
        } else if ($$3.g % 2400L == 0L) {
            dry.c($$0, $$1, $$2, $$3);
        }
        if ($$4 != $$3.b() || $$5 != $$3.c()) {
            dry.a($$0, $$1, $$2);
        }
    }

    public boolean b() {
        return this.g < 200L;
    }

    public boolean c() {
        return this.h > 0;
    }

    public float a(float $$0) {
        return ayo.a(((float)this.g + $$0) / 200.0f, 0.0f, 1.0f);
    }

    public float b(float $$0) {
        return 1.0f - ayo.a(((float)this.h - $$0) / 40.0f, 0.0f, 1.0f);
    }

    public acb d() {
        return acb.a(this);
    }

    @Override
    public ub a(jo.a $$0) {
        return this.e($$0);
    }

    public static void c(dcw $$0, jd $$1, dtc $$2, dry $$3) {
        if (!$$0.B) {
            $$3.h = 40;
            $$0.a($$1, $$2.b(), 1, 0);
            dry.a($$0, $$1, $$2);
        }
    }

    @Override
    public boolean a_(int $$0, int $$1) {
        if ($$0 == 1) {
            this.h = 40;
            return true;
        }
        return super.a_($$0, $$1);
    }

    @Nullable
    public exc a(aqu $$0, jd $$1) {
        if (this.i == null && $$0.af() == dcw.j) {
            jd $$2 = dry.b($$0, $$1);
            $$2 = $$2.b(10);
            a.debug("Creating portal at {}", (Object)$$2);
            dry.a($$0, $$2, eeh.a($$1, false));
            this.a($$2, this.j);
        }
        if (this.i != null) {
            jd $$3 = this.j ? this.i : dry.a((dcw)$$0, this.i);
            return $$3.c();
        }
        return null;
    }

    private static jd a(dcw $$0, jd $$1) {
        jd $$2 = dry.a((dcc)$$0, $$1.b(0, 2, 0), 5, false);
        a.debug("Best exit position for portal at {} is {}", (Object)$$1, (Object)$$2);
        return $$2.d();
    }

    private static jd b(aqu $$02, jd $$1) {
        exc $$22 = dry.c($$02, $$1);
        dvi $$3 = dry.a((dcw)$$02, $$22);
        jd $$4 = dry.a($$3);
        if ($$4 == null) {
            jd $$5 = jd.a($$22.c + 0.5, 75.0, $$22.e + 0.5);
            a.debug("Failed to find a suitable block to teleport to, spawning an island on {}", (Object)$$5);
            $$02.H_().c(lu.aI).flatMap($$0 -> $$0.b(rq.f)).ifPresent($$2 -> ((ebq)$$2.a()).a($$02, $$02.l().g(), ayw.a($$5.a()), $$5));
            $$4 = $$5;
        } else {
            a.debug("Found suitable block to teleport to: {}", (Object)$$4);
        }
        return dry.a((dcc)$$02, $$4, 16, true);
    }

    private static exc c(aqu $$0, jd $$1) {
        exc $$2 = new exc($$1.u(), 0.0, $$1.w()).d();
        int $$3 = 1024;
        exc $$4 = $$2.a(1024.0);
        int $$5 = 16;
        while (!dry.a($$0, $$4) && $$5-- > 0) {
            a.debug("Skipping backwards past nonempty chunk at {}", (Object)$$4);
            $$4 = $$4.e($$2.a(-16.0));
        }
        $$5 = 16;
        while (dry.a($$0, $$4) && $$5-- > 0) {
            a.debug("Skipping forward past empty chunk at {}", (Object)$$4);
            $$4 = $$4.e($$2.a(16.0));
        }
        a.debug("Found chunk at {}", (Object)$$4);
        return $$4;
    }

    private static boolean a(aqu $$0, exc $$1) {
        return dry.a((dcw)$$0, $$1).a() == -1;
    }

    private static jd a(dcc $$0, jd $$1, int $$2, boolean $$3) {
        kh $$4 = null;
        for (int $$5 = -$$2; $$5 <= $$2; ++$$5) {
            block1: for (int $$6 = -$$2; $$6 <= $$2; ++$$6) {
                if ($$5 == 0 && $$6 == 0 && !$$3) continue;
                for (int $$7 = $$0.am() - 1; $$7 > ($$4 == null ? $$0.I_() : $$4.v()); --$$7) {
                    jd $$8 = new jd($$1.u() + $$5, $$7, $$1.w() + $$6);
                    dtc $$9 = $$0.a_($$8);
                    if (!$$9.r($$0, $$8) || !$$3 && $$9.a(dga.F)) continue;
                    $$4 = $$8;
                    continue block1;
                }
            }
        }
        return $$4 == null ? $$1 : $$4;
    }

    private static dvi a(dcw $$0, exc $$1) {
        return $$0.d(ayo.a($$1.c / 16.0), ayo.a($$1.e / 16.0));
    }

    @Nullable
    private static jd a(dvi $$0) {
        dcd $$1 = $$0.f();
        jd $$2 = new jd($$1.d(), 30, $$1.e());
        int $$3 = $$0.b() + 16 - 1;
        jd $$4 = new jd($$1.f(), $$3, $$1.g());
        jd $$5 = null;
        double $$6 = 0.0;
        for (jd $$7 : jd.c($$2, $$4)) {
            dtc $$8 = $$0.a_($$7);
            jd $$9 = $$7.d();
            jd $$10 = $$7.b(2);
            if (!$$8.a(dga.fz) || $$0.a_($$9).r($$0, $$9) || $$0.a_($$10).r($$0, $$10)) continue;
            double $$11 = $$7.c(0.0, 0.0, 0.0);
            if ($$5 != null && !($$11 < $$6)) continue;
            $$5 = $$7;
            $$6 = $$11;
        }
        return $$5;
    }

    private static void a(aqu $$0, jd $$1, eeh $$2) {
        ece.M.a($$2, $$0, $$0.l().g(), ayw.a(), $$1);
    }

    @Override
    public boolean a(ji $$0) {
        return dfy.a(this.n(), this.n, this.aD_(), $$0, this.aD_().a($$0));
    }

    public int f() {
        int $$0 = 0;
        for (ji $$1 : ji.values()) {
            $$0 += this.a($$1) ? 1 : 0;
        }
        return $$0;
    }

    public void a(jd $$0, boolean $$1) {
        this.j = $$1;
        this.i = $$0;
        this.e();
    }

    public /* synthetic */ zg az_() {
        return this.d();
    }
}

