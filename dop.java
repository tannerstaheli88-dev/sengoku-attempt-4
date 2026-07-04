/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Map;

public class dop
extends dfy {
    public static final MapCodec<dop> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)lt.e.r().fieldOf("hook").forGetter($$0 -> $$0.m), dop.u()).apply((Applicative)$$02, dop::new));
    public static final dtt b = dts.w;
    public static final dtt c = dts.a;
    public static final dtt d = dts.d;
    public static final dtt e = dlm.b;
    public static final dtt f = dlm.c;
    public static final dtt g = dlm.d;
    public static final dtt h = dlm.e;
    private static final Map<ji, dtt> k = dhu.f;
    protected static final exv i = dfy.a(0.0, 1.0, 0.0, 16.0, 2.5, 16.0);
    protected static final exv j = dfy.a(0.0, 0.0, 0.0, 16.0, 8.0, 16.0);
    private static final int l = 10;
    private final dfy m;

    public MapCodec<dop> a() {
        return a;
    }

    public dop(dfy $$0, dtb.d $$1) {
        super($$1);
        this.k((dtc)((dtc)((dtc)((dtc)((dtc)((dtc)((dtc)((dtc)this.E.b()).a(b, false)).a(c, false)).a(d, false)).a(e, false)).a(f, false)).a(g, false)).a(h, false));
        this.m = $$0;
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return $$0.c(c) != false ? i : j;
    }

    @Override
    public dtc a(cyd $$0) {
        dcw $$1 = $$0.q();
        jd $$2 = $$0.a();
        return (dtc)((dtc)((dtc)((dtc)this.o().a(e, this.a($$1.a_($$2.f()), ji.c))).a(f, this.a($$1.a_($$2.i()), ji.f))).a(g, this.a($$1.a_($$2.g()), ji.d))).a(h, this.a($$1.a_($$2.h()), ji.e));
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$1.o().d()) {
            return (dtc)$$0.a(k.get($$1), this.a($$2, $$1));
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    protected void b(dtc $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
        if ($$3.a($$0.b())) {
            return;
        }
        this.a($$1, $$2, $$0);
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
        if ($$4 || $$0.a($$3.b())) {
            return;
        }
        this.a($$1, $$2, (dtc)$$0.a(b, true));
    }

    @Override
    public dtc a(dcw $$0, jd $$1, dtc $$2, cmx $$3) {
        if (!$$0.B && !$$3.eT().e() && $$3.eT().a(cut.rV)) {
            $$0.a($$1, (dtc)$$2.a(d, true), 4);
            $$0.a((bsr)$$3, dxz.M, $$1);
        }
        return super.a($$0, $$1, $$2, $$3);
    }

    private void a(dcw $$0, jd $$1, dtc $$2) {
        block0: for (ji $$3 : new ji[]{ji.d, ji.e}) {
            for (int $$4 = 1; $$4 < 42; ++$$4) {
                jd $$5 = $$1.a($$3, $$4);
                dtc $$6 = $$0.a_($$5);
                if ($$6.a(this.m)) {
                    if ($$6.c(doq.b) != $$3.g()) continue block0;
                    doq.a($$0, $$5, $$6, false, true, $$4, $$2);
                    continue block0;
                }
                if (!$$6.a(this)) continue block0;
            }
        }
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, bsr $$3) {
        if ($$1.B) {
            return;
        }
        if ($$0.c(b).booleanValue()) {
            return;
        }
        this.a($$1, $$2);
    }

    @Override
    protected void a(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        if (!$$1.a_($$2).c(b).booleanValue()) {
            return;
        }
        this.a($$1, $$2);
    }

    private void a(dcw $$0, jd $$1) {
        dtc $$2 = $$0.a_($$1);
        boolean $$3 = $$2.c(b);
        boolean $$4 = false;
        List<bsr> $$5 = $$0.a_(null, $$2.j($$0, $$1).a().a($$1));
        if (!$$5.isEmpty()) {
            for (bsr $$6 : $$5) {
                if ($$6.r_()) continue;
                $$4 = true;
                break;
            }
        }
        if ($$4 != $$3) {
            $$2 = (dtc)$$2.a(b, $$4);
            $$0.a($$1, $$2, 3);
            this.a($$0, $$1, $$2);
        }
        if ($$4) {
            $$0.a(new jd($$1), (dfy)this, 10);
        }
    }

    public boolean a(dtc $$0, ji $$1) {
        if ($$0.a(this.m)) {
            return $$0.c(doq.b) == $$1.g();
        }
        return $$0.a(this);
    }

    @Override
    protected dtc a(dtc $$0, dmm $$1) {
        switch ($$1) {
            case c: {
                return (dtc)((dtc)((dtc)((dtc)$$0.a(e, $$0.c(g))).a(f, $$0.c(h))).a(g, $$0.c(e))).a(h, $$0.c(f));
            }
            case d: {
                return (dtc)((dtc)((dtc)((dtc)$$0.a(e, $$0.c(f))).a(f, $$0.c(g))).a(g, $$0.c(h))).a(h, $$0.c(e));
            }
            case b: {
                return (dtc)((dtc)((dtc)((dtc)$$0.a(e, $$0.c(h))).a(f, $$0.c(e))).a(g, $$0.c(f))).a(h, $$0.c(g));
            }
        }
        return $$0;
    }

    @Override
    protected dtc a(dtc $$0, dkv $$1) {
        switch ($$1) {
            case b: {
                return (dtc)((dtc)$$0.a(e, $$0.c(g))).a(g, $$0.c(e));
            }
            case c: {
                return (dtc)((dtc)$$0.a(f, $$0.c(h))).a(h, $$0.c(f));
            }
        }
        return super.a($$0, $$1);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(b, c, d, e, f, h, g);
    }
}

