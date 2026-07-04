/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.serialization.MapCodec;

public class dly
extends dfn {
    public static final MapCodec<dly> d = dly.b(dly::new);
    public static final dua<dug> e = dts.ag;

    public MapCodec<dly> a() {
        return d;
    }

    protected dly(dtb.d $$0) {
        super(false, $$0);
        this.k((dtc)((dtc)((dtc)this.E.b()).a(e, dug.a)).a(c, false));
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dfy $$3) {
        if ($$3.o().m() && new dlz($$1, $$2, $$0).b() == 3) {
            this.a($$1, $$2, $$0, false);
        }
    }

    @Override
    public duf<dug> c() {
        return e;
    }

    @Override
    protected dtc a(dtc $$0, dmm $$1) {
        dug $$2 = $$0.c(e);
        return (dtc)$$0.a(e, switch ($$1) {
            case dmm.c -> {
                switch ($$2) {
                    default: {
                        throw new MatchException(null, null);
                    }
                    case a: {
                        yield dug.a;
                    }
                    case b: {
                        yield dug.b;
                    }
                    case c: {
                        yield dug.d;
                    }
                    case d: {
                        yield dug.c;
                    }
                    case e: {
                        yield dug.f;
                    }
                    case f: {
                        yield dug.e;
                    }
                    case g: {
                        yield dug.i;
                    }
                    case h: {
                        yield dug.j;
                    }
                    case i: {
                        yield dug.g;
                    }
                    case j: 
                }
                yield dug.h;
            }
            case dmm.d -> {
                switch ($$2) {
                    default: {
                        throw new MatchException(null, null);
                    }
                    case a: {
                        yield dug.b;
                    }
                    case b: {
                        yield dug.a;
                    }
                    case c: {
                        yield dug.e;
                    }
                    case d: {
                        yield dug.f;
                    }
                    case e: {
                        yield dug.d;
                    }
                    case f: {
                        yield dug.c;
                    }
                    case g: {
                        yield dug.j;
                    }
                    case h: {
                        yield dug.g;
                    }
                    case i: {
                        yield dug.h;
                    }
                    case j: 
                }
                yield dug.i;
            }
            case dmm.b -> {
                switch ($$2) {
                    default: {
                        throw new MatchException(null, null);
                    }
                    case a: {
                        yield dug.b;
                    }
                    case b: {
                        yield dug.a;
                    }
                    case c: {
                        yield dug.f;
                    }
                    case d: {
                        yield dug.e;
                    }
                    case e: {
                        yield dug.c;
                    }
                    case f: {
                        yield dug.d;
                    }
                    case g: {
                        yield dug.h;
                    }
                    case h: {
                        yield dug.i;
                    }
                    case i: {
                        yield dug.j;
                    }
                    case j: 
                }
                yield dug.g;
            }
            default -> $$2;
        });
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
        $$0.a(e, c);
    }
}

