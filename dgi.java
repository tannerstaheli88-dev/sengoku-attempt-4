/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.function.BiConsumer;
import javax.annotation.Nullable;

public class dgi
extends dis {
    public static final MapCodec<dgi> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)dtr.a.fieldOf("block_set_type").forGetter($$0 -> $$0.N), (App)Codec.intRange((int)1, (int)1024).fieldOf("ticks_to_stay_pressed").forGetter($$0 -> $$0.O), dgi.u()).apply((Applicative)$$02, dgi::new));
    public static final dtt b = dts.w;
    private static final int L = 1;
    private static final int M = 2;
    protected static final int c = 2;
    protected static final int d = 3;
    protected static final exv e = dfy.a(6.0, 14.0, 5.0, 10.0, 16.0, 11.0);
    protected static final exv f = dfy.a(5.0, 14.0, 6.0, 11.0, 16.0, 10.0);
    protected static final exv g = dfy.a(6.0, 0.0, 5.0, 10.0, 2.0, 11.0);
    protected static final exv h = dfy.a(5.0, 0.0, 6.0, 11.0, 2.0, 10.0);
    protected static final exv i = dfy.a(5.0, 6.0, 14.0, 11.0, 10.0, 16.0);
    protected static final exv j = dfy.a(5.0, 6.0, 0.0, 11.0, 10.0, 2.0);
    protected static final exv k = dfy.a(14.0, 6.0, 5.0, 16.0, 10.0, 11.0);
    protected static final exv l = dfy.a(0.0, 6.0, 5.0, 2.0, 10.0, 11.0);
    protected static final exv m = dfy.a(6.0, 15.0, 5.0, 10.0, 16.0, 11.0);
    protected static final exv n = dfy.a(5.0, 15.0, 6.0, 11.0, 16.0, 10.0);
    protected static final exv o = dfy.a(6.0, 0.0, 5.0, 10.0, 1.0, 11.0);
    protected static final exv F = dfy.a(5.0, 0.0, 6.0, 11.0, 1.0, 10.0);
    protected static final exv G = dfy.a(5.0, 6.0, 15.0, 11.0, 10.0, 16.0);
    protected static final exv H = dfy.a(5.0, 6.0, 0.0, 11.0, 10.0, 1.0);
    protected static final exv I = dfy.a(15.0, 6.0, 5.0, 16.0, 10.0, 11.0);
    protected static final exv J = dfy.a(0.0, 6.0, 5.0, 1.0, 10.0, 11.0);
    private final dtr N;
    private final int O;

    public MapCodec<dgi> a() {
        return a;
    }

    protected dgi(dtr $$0, int $$1, dtb.d $$2) {
        super($$2.a($$0.g()));
        this.N = $$0;
        this.k((dtc)((dtc)((dtc)((dtc)this.E.b()).a(aE, ji.c)).a(b, false)).a(K, dtn.b));
        this.O = $$1;
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        ji $$4 = $$0.c(aE);
        boolean $$5 = $$0.c(b);
        switch ((dtn)$$0.c(K)) {
            case a: {
                if ($$4.o() == ji.a.a) {
                    return $$5 ? o : g;
                }
                return $$5 ? F : h;
            }
            case b: {
                return switch ($$4) {
                    default -> throw new MatchException(null, null);
                    case ji.f -> {
                        if ($$5) {
                            yield J;
                        }
                        yield l;
                    }
                    case ji.e -> {
                        if ($$5) {
                            yield I;
                        }
                        yield k;
                    }
                    case ji.d -> {
                        if ($$5) {
                            yield H;
                        }
                        yield j;
                    }
                    case ji.c, ji.b, ji.a -> $$5 ? G : i;
                };
            }
        }
        if ($$4.o() == ji.a.a) {
            return $$5 ? m : e;
        }
        return $$5 ? n : f;
    }

    @Override
    protected bqr a(dtc $$0, dcw $$1, jd $$2, cmx $$3, ewy $$4) {
        if ($$0.c(b).booleanValue()) {
            return bqr.c;
        }
        this.a($$0, $$1, $$2, $$3);
        return bqr.a($$1.B);
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dco $$3, BiConsumer<cuq, jd> $$4) {
        if ($$3.n() && !$$0.c(b).booleanValue()) {
            this.a($$0, $$1, $$2, (cmx)null);
        }
        super.a($$0, $$1, $$2, $$3, $$4);
    }

    public void a(dtc $$0, dcw $$1, jd $$2, @Nullable cmx $$3) {
        $$1.a($$2, (dtc)$$0.a(b, true), 3);
        this.e($$0, $$1, $$2);
        $$1.a($$2, (dfy)this, this.O);
        this.a($$3, (dcx)$$1, $$2, true);
        $$1.a((bsr)$$3, dxz.a, $$2);
    }

    protected void a(@Nullable cmx $$0, dcx $$1, jd $$2, boolean $$3) {
        $$1.a($$3 ? $$0 : null, $$2, this.a($$3), avq.e);
    }

    protected avo a(boolean $$0) {
        return $$0 ? this.N.o() : this.N.n();
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
        if ($$4 || $$0.a($$3.b())) {
            return;
        }
        if ($$0.c(b).booleanValue()) {
            this.e($$0, $$1, $$2);
        }
        super.a($$0, $$1, $$2, $$3, $$4);
    }

    @Override
    protected int a(dtc $$0, dcc $$1, jd $$2, ji $$3) {
        return $$0.c(b) != false ? 15 : 0;
    }

    @Override
    protected int b(dtc $$0, dcc $$1, jd $$2, ji $$3) {
        if ($$0.c(b).booleanValue() && dgi.m($$0) == $$3) {
            return 15;
        }
        return 0;
    }

    @Override
    protected boolean e_(dtc $$0) {
        return true;
    }

    @Override
    protected void a(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        if (!$$0.c(b).booleanValue()) {
            return;
        }
        this.d($$0, $$1, $$2);
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, bsr $$3) {
        if ($$1.B || !this.N.e() || $$0.c(b).booleanValue()) {
            return;
        }
        this.d($$0, $$1, $$2);
    }

    protected void d(dtc $$0, dcw $$1, jd $$2) {
        boolean $$5;
        cnd $$3 = this.N.e() ? (cnd)$$1.a(cnd.class, $$0.j($$1, $$2).a().a($$2)).stream().findFirst().orElse(null) : null;
        boolean $$4 = $$3 != null;
        if ($$4 != ($$5 = $$0.c(b).booleanValue())) {
            $$1.a($$2, (dtc)$$0.a(b, $$4), 3);
            this.e($$0, $$1, $$2);
            this.a(null, (dcx)$$1, $$2, $$4);
            $$1.a((bsr)$$3, $$4 ? dxz.a : dxz.e, $$2);
        }
        if ($$4) {
            $$1.a(new jd($$2), (dfy)this, this.O);
        }
    }

    private void e(dtc $$0, dcw $$1, jd $$2) {
        $$1.a($$2, this);
        $$1.a($$2.a(dgi.m($$0).g()), this);
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(aE, b, K);
    }
}

