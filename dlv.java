/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class dlv
extends dfn {
    public static final MapCodec<dlv> d = dlv.b(dlv::new);
    public static final dua<dug> e = dts.ah;
    public static final dtt f = dts.w;

    public MapCodec<dlv> a() {
        return d;
    }

    protected dlv(dtb.d $$0) {
        super(true, $$0);
        this.k((dtc)((dtc)((dtc)((dtc)this.E.b()).a(e, dug.a)).a(f, false)).a(c, false));
    }

    protected boolean a(dcw $$0, jd $$1, dtc $$2, boolean $$3, int $$4) {
        if ($$4 >= 8) {
            return false;
        }
        int $$5 = $$1.u();
        int $$6 = $$1.v();
        int $$7 = $$1.w();
        boolean $$8 = true;
        dug $$9 = $$2.c(e);
        switch ($$9) {
            case a: {
                if ($$3) {
                    ++$$7;
                    break;
                }
                --$$7;
                break;
            }
            case b: {
                if ($$3) {
                    --$$5;
                    break;
                }
                ++$$5;
                break;
            }
            case c: {
                if ($$3) {
                    --$$5;
                } else {
                    ++$$5;
                    ++$$6;
                    $$8 = false;
                }
                $$9 = dug.b;
                break;
            }
            case d: {
                if ($$3) {
                    --$$5;
                    ++$$6;
                    $$8 = false;
                } else {
                    ++$$5;
                }
                $$9 = dug.b;
                break;
            }
            case e: {
                if ($$3) {
                    ++$$7;
                } else {
                    --$$7;
                    ++$$6;
                    $$8 = false;
                }
                $$9 = dug.a;
                break;
            }
            case f: {
                if ($$3) {
                    ++$$7;
                    ++$$6;
                    $$8 = false;
                } else {
                    --$$7;
                }
                $$9 = dug.a;
            }
        }
        if (this.a($$0, new jd($$5, $$6, $$7), $$3, $$4, $$9)) {
            return true;
        }
        return $$8 && this.a($$0, new jd($$5, $$6 - 1, $$7), $$3, $$4, $$9);
    }

    protected boolean a(dcw $$0, jd $$1, boolean $$2, int $$3, dug $$4) {
        dtc $$5 = $$0.a_($$1);
        if (!$$5.a(this)) {
            return false;
        }
        dug $$6 = $$5.c(e);
        if ($$4 == dug.b && ($$6 == dug.a || $$6 == dug.e || $$6 == dug.f)) {
            return false;
        }
        if ($$4 == dug.a && ($$6 == dug.b || $$6 == dug.c || $$6 == dug.d)) {
            return false;
        }
        if ($$5.c(f).booleanValue()) {
            if ($$0.C($$1)) {
                return true;
            }
            return this.a($$0, $$1, $$5, $$2, $$3 + 1);
        }
        return false;
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dfy $$3) {
        boolean $$5;
        boolean $$4 = $$0.c(f);
        boolean bl2 = $$5 = $$1.C($$2) || this.a($$1, $$2, $$0, true, 0) || this.a($$1, $$2, $$0, false, 0);
        if ($$5 != $$4) {
            $$1.a($$2, (dtc)$$0.a(f, $$5), 3);
            $$1.a($$2.e(), this);
            if ($$0.c(e).b()) {
                $$1.a($$2.d(), this);
            }
        }
    }

    @Override
    public duf<dug> c() {
        return e;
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

