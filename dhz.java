/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;
import java.util.List;
import java.util.function.Predicate;

public class dhz
extends dfn {
    public static final MapCodec<dhz> d = dhz.b(dhz::new);
    public static final dua<dug> e = dts.ah;
    public static final dtt f = dts.w;
    private static final int g = 20;

    public MapCodec<dhz> a() {
        return d;
    }

    public dhz(dtb.d $$0) {
        super(true, $$0);
        this.k((dtc)((dtc)((dtc)((dtc)this.E.b()).a(f, false)).a(e, dug.a)).a(c, false));
    }

    @Override
    protected boolean e_(dtc $$0) {
        return true;
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, bsr $$3) {
        if ($$1.B) {
            return;
        }
        if ($$0.c(f).booleanValue()) {
            return;
        }
        this.a($$1, $$2, $$0);
    }

    @Override
    protected void a(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        if (!$$0.c(f).booleanValue()) {
            return;
        }
        this.a((dcw)$$1, $$2, $$0);
    }

    @Override
    protected int a(dtc $$0, dcc $$1, jd $$2, ji $$3) {
        return $$0.c(f) != false ? 15 : 0;
    }

    @Override
    protected int b(dtc $$0, dcc $$1, jd $$2, ji $$3) {
        if (!$$0.c(f).booleanValue()) {
            return 0;
        }
        return $$3 == ji.b ? 15 : 0;
    }

    private void a(dcw $$02, jd $$1, dtc $$2) {
        if (!this.a($$2, (dcz)$$02, $$1)) {
            return;
        }
        boolean $$3 = $$2.c(f);
        boolean $$4 = false;
        List<cot> $$5 = this.a($$02, $$1, cot.class, (bsr $$0) -> true);
        if (!$$5.isEmpty()) {
            $$4 = true;
        }
        if ($$4 && !$$3) {
            dtc $$6 = (dtc)$$2.a(f, true);
            $$02.a($$1, $$6, 3);
            this.b($$02, $$1, $$6, true);
            $$02.a($$1, this);
            $$02.a($$1.e(), this);
            $$02.b($$1, $$2, $$6);
        }
        if (!$$4 && $$3) {
            dtc $$7 = (dtc)$$2.a(f, false);
            $$02.a($$1, $$7, 3);
            this.b($$02, $$1, $$7, false);
            $$02.a($$1, this);
            $$02.a($$1.e(), this);
            $$02.b($$1, $$2, $$7);
        }
        if ($$4) {
            $$02.a($$1, (dfy)this, 20);
        }
        $$02.c($$1, this);
    }

    protected void b(dcw $$0, jd $$1, dtc $$2, boolean $$3) {
        dlz $$4 = new dlz($$0, $$1, $$2);
        List<jd> $$5 = $$4.a();
        for (jd $$6 : $$5) {
            dtc $$7 = $$0.a_($$6);
            $$0.a($$7, $$6, $$7.b(), $$1, false);
        }
    }

    @Override
    protected void b(dtc $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
        if ($$3.a($$0.b())) {
            return;
        }
        dtc $$5 = this.a($$0, $$1, $$2, $$4);
        this.a($$1, $$2, $$5);
    }

    @Override
    public duf<dug> c() {
        return e;
    }

    @Override
    protected boolean c_(dtc $$0) {
        return true;
    }

    @Override
    protected int a(dtc $$02, dcw $$1, jd $$2) {
        if ($$02.c(f).booleanValue()) {
            List<cpb> $$3 = this.a($$1, $$2, cpb.class, (bsr $$0) -> true);
            if (!$$3.isEmpty()) {
                return $$3.get(0).B().k();
            }
            List<cot> $$4 = this.a($$1, $$2, cot.class, bsw.d);
            if (!$$4.isEmpty()) {
                return cpu.b((bqk)((Object)$$4.get(0)));
            }
        }
        return 0;
    }

    private <T extends cot> List<T> a(dcw $$0, jd $$1, Class<T> $$2, Predicate<bsr> $$3) {
        return $$0.a($$2, this.a($$1), $$3);
    }

    private ewx a(jd $$0) {
        double $$1 = 0.2;
        return new ewx((double)$$0.u() + 0.2, $$0.v(), (double)$$0.w() + 0.2, (double)($$0.u() + 1) - 0.2, (double)($$0.v() + 1) - 0.2, (double)($$0.w() + 1) - 0.2);
    }

    @Override
    protected dtc a(dtc $$0, dmm $$1) {
        switch ($$1) {
            case c: {
                switch ($$0.c(e)) {
                    case c: {
                        return (dtc)$$0.a(e, dug.d);
                    }
                    case d: {
                        return (dtc)$$0.a(e, dug.c);
                    }
                    case e: {
                        return (dtc)$$0.a(e, dug.f);
                    }
                    case f: {
                        return (dtc)$$0.a(e, dug.e);
                    }
                    case g: {
                        return (dtc)$$0.a(e, dug.i);
                    }
                    case h: {
                        return (dtc)$$0.a(e, dug.j);
                    }
                    case i: {
                        return (dtc)$$0.a(e, dug.g);
                    }
                    case j: {
                        return (dtc)$$0.a(e, dug.h);
                    }
                }
            }
            case d: {
                switch ($$0.c(e)) {
                    case a: {
                        return (dtc)$$0.a(e, dug.b);
                    }
                    case b: {
                        return (dtc)$$0.a(e, dug.a);
                    }
                    case c: {
                        return (dtc)$$0.a(e, dug.e);
                    }
                    case d: {
                        return (dtc)$$0.a(e, dug.f);
                    }
                    case e: {
                        return (dtc)$$0.a(e, dug.d);
                    }
                    case f: {
                        return (dtc)$$0.a(e, dug.c);
                    }
                    case g: {
                        return (dtc)$$0.a(e, dug.j);
                    }
                    case h: {
                        return (dtc)$$0.a(e, dug.g);
                    }
                    case i: {
                        return (dtc)$$0.a(e, dug.h);
                    }
                    case j: {
                        return (dtc)$$0.a(e, dug.i);
                    }
                }
            }
            case b: {
                switch ($$0.c(e)) {
                    case a: {
                        return (dtc)$$0.a(e, dug.b);
                    }
                    case b: {
                        return (dtc)$$0.a(e, dug.a);
                    }
                    case c: {
                        return (dtc)$$0.a(e, dug.f);
                    }
                    case d: {
                        return (dtc)$$0.a(e, dug.e);
                    }
                    case e: {
                        return (dtc)$$0.a(e, dug.c);
                    }
                    case f: {
                        return (dtc)$$0.a(e, dug.d);
                    }
                    case g: {
                        return (dtc)$$0.a(e, dug.h);
                    }
                    case h: {
                        return (dtc)$$0.a(e, dug.i);
                    }
                    case i: {
                        return (dtc)$$0.a(e, dug.j);
                    }
                    case j: {
                        return (dtc)$$0.a(e, dug.g);
                    }
                }
            }
        }
        return $$0;
    }

    @Override
    protected dtc a(dtc $$0, dkv $$1) {
        dug $$2 = $$0.c(e);
        switch ($$1) {
            case b: {
                switch ($$2) {
                    case e: {
                        return (dtc)$$0.a(e, dug.f);
                    }
                    case f: {
                        return (dtc)$$0.a(e, dug.e);
                    }
                    case g: {
                        return (dtc)$$0.a(e, dug.j);
                    }
                    case h: {
                        return (dtc)$$0.a(e, dug.i);
                    }
                    case i: {
                        return (dtc)$$0.a(e, dug.h);
                    }
                    case j: {
                        return (dtc)$$0.a(e, dug.g);
                    }
                }
                break;
            }
            case c: {
                switch ($$2) {
                    case c: {
                        return (dtc)$$0.a(e, dug.d);
                    }
                    case d: {
                        return (dtc)$$0.a(e, dug.c);
                    }
                    case g: {
                        return (dtc)$$0.a(e, dug.h);
                    }
                    case h: {
                        return (dtc)$$0.a(e, dug.g);
                    }
                    case i: {
                        return (dtc)$$0.a(e, dug.j);
                    }
                    case j: {
                        return (dtc)$$0.a(e, dug.i);
                    }
                }
                break;
            }
        }
        return super.a($$0, $$1);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(e, f, c);
    }
}

