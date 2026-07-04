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
import java.util.function.BiConsumer;
import javax.annotation.Nullable;

public class dom
extends dju
implements dna {
    public static final MapCodec<dom> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)dtr.a.fieldOf("block_set_type").forGetter($$0 -> $$0.m), dom.u()).apply((Applicative)$$02, dom::new));
    public static final dtt b = dts.u;
    public static final dua<dub> c = dts.af;
    public static final dtt d = dts.w;
    public static final dtt e = dts.C;
    protected static final int f = 3;
    protected static final exv g = dfy.a(0.0, 0.0, 0.0, 3.0, 16.0, 16.0);
    protected static final exv h = dfy.a(13.0, 0.0, 0.0, 16.0, 16.0, 16.0);
    protected static final exv i = dfy.a(0.0, 0.0, 0.0, 16.0, 16.0, 3.0);
    protected static final exv j = dfy.a(0.0, 0.0, 13.0, 16.0, 16.0, 16.0);
    protected static final exv k = dfy.a(0.0, 0.0, 0.0, 16.0, 3.0, 16.0);
    protected static final exv l = dfy.a(0.0, 13.0, 0.0, 16.0, 16.0, 16.0);
    private final dtr m;

    public MapCodec<? extends dom> a() {
        return a;
    }

    protected dom(dtr $$0, dtb.d $$1) {
        super($$1.a($$0.g()));
        this.m = $$0;
        this.k((dtc)((dtc)((dtc)((dtc)((dtc)((dtc)this.E.b()).a(aE, ji.c)).a(b, false)).a(c, dub.b)).a(d, false)).a(e, false));
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        if (!$$0.c(b).booleanValue()) {
            return $$0.c(c) == dub.a ? l : k;
        }
        switch ($$0.c(aE)) {
            default: {
                return j;
            }
            case d: {
                return i;
            }
            case e: {
                return h;
            }
            case f: 
        }
        return g;
    }

    @Override
    protected boolean a(dtc $$0, ept $$1) {
        switch ($$1) {
            case a: {
                return $$0.c(b);
            }
            case b: {
                return $$0.c(e);
            }
            case c: {
                return $$0.c(b);
            }
        }
        return false;
    }

    @Override
    protected bqr a(dtc $$0, dcw $$1, jd $$2, cmx $$3, ewy $$4) {
        if (!this.m.c()) {
            return bqr.e;
        }
        this.b($$0, $$1, $$2, $$3);
        return bqr.a($$1.B);
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dco $$3, BiConsumer<cuq, jd> $$4) {
        if ($$3.n() && this.m.d() && !$$0.c(d).booleanValue()) {
            this.b($$0, $$1, $$2, null);
        }
        super.a($$0, $$1, $$2, $$3, $$4);
    }

    private void b(dtc $$0, dcw $$1, jd $$2, @Nullable cmx $$3) {
        dtc $$4 = (dtc)$$0.a(b);
        $$1.a($$2, $$4, 2);
        if ($$4.c(e).booleanValue()) {
            $$1.a($$2, epf.c, epf.c.a((dcz)$$1));
        }
        this.a($$3, $$1, $$2, $$4.c(b));
    }

    protected void a(@Nullable cmx $$0, dcw $$1, jd $$2, boolean $$3) {
        $$1.a($$0, $$2, $$3 ? this.m.k() : this.m.j(), avq.e, 1.0f, $$1.E_().i() * 0.1f + 0.9f);
        $$1.a((bsr)$$0, $$3 ? dxz.h : dxz.d, $$2);
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dfy $$3, jd $$4, boolean $$5) {
        if ($$1.B) {
            return;
        }
        boolean $$6 = $$1.C($$2);
        if ($$6 != $$0.c(d)) {
            if ($$0.c(b) != $$6) {
                $$0 = (dtc)$$0.a(b, $$6);
                this.a(null, $$1, $$2, $$6);
            }
            $$1.a($$2, (dtc)$$0.a(d, $$6), 2);
            if ($$0.c(e).booleanValue()) {
                $$1.a($$2, epf.c, epf.c.a((dcz)$$1));
            }
        }
    }

    @Override
    public dtc a(cyd $$0) {
        dtc $$1 = this.o();
        epe $$2 = $$0.q().b_($$0.a());
        ji $$3 = $$0.k();
        $$1 = $$0.c() || !$$3.o().d() ? (dtc)((dtc)$$1.a(aE, $$0.g().g())).a(c, $$3 == ji.b ? dub.b : dub.a) : (dtc)((dtc)$$1.a(aE, $$3)).a(c, $$0.l().d - (double)$$0.a().v() > 0.5 ? dub.a : dub.b);
        if ($$0.q().C($$0.a())) {
            $$1 = (dtc)((dtc)$$1.a(b, true)).a(d, true);
        }
        return (dtc)$$1.a(e, $$2.a() == epf.c);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(aE, b, c, d, e);
    }

    @Override
    protected epe b_(dtc $$0) {
        if ($$0.c(e).booleanValue()) {
            return epf.c.a(false);
        }
        return super.b_($$0);
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$0.c(e).booleanValue()) {
            $$3.a($$4, epf.c, epf.c.a($$3));
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    protected dtr m() {
        return this.m;
    }
}

