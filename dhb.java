/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.MapCodec
 *  it.unimi.dsi.fastutil.floats.Float2FloatFunction
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.MapCodec;
import it.unimi.dsi.fastutil.floats.Float2FloatFunction;
import java.util.List;
import java.util.Optional;
import java.util.function.BiPredicate;
import java.util.function.Supplier;
import javax.annotation.Nullable;

public class dhb
extends des<dqo>
implements dna {
    public static final MapCodec<dhb> b = dhb.b($$0 -> new dhb((dtb.d)$$0, () -> dqj.b));
    public static final dtw c = dju.aE;
    public static final dua<dtu> d = dts.bc;
    public static final dtt e = dts.C;
    public static final int f = 1;
    protected static final int g = 1;
    protected static final int h = 14;
    protected static final exv i = dfy.a(1.0, 0.0, 0.0, 15.0, 14.0, 15.0);
    protected static final exv j = dfy.a(1.0, 0.0, 1.0, 15.0, 14.0, 16.0);
    protected static final exv k = dfy.a(0.0, 0.0, 1.0, 15.0, 14.0, 15.0);
    protected static final exv l = dfy.a(1.0, 0.0, 1.0, 16.0, 14.0, 15.0);
    protected static final exv m = dfy.a(1.0, 0.0, 1.0, 15.0, 14.0, 15.0);
    private static final dif.b<dqo, Optional<bqk>> n = new dif.b<dqo, Optional<bqk>>(){

        @Override
        public Optional<bqk> a(dqo $$0, dqo $$1) {
            return Optional.of(new bqj($$0, $$1));
        }

        @Override
        public Optional<bqk> a(dqo $$0) {
            return Optional.of($$0);
        }

        public Optional<bqk> a() {
            return Optional.empty();
        }

        @Override
        public /* synthetic */ Object b() {
            return this.a();
        }
    };
    private static final dif.b<dqo, Optional<bqv>> o = new dif.b<dqo, Optional<bqv>>(){

        @Override
        public Optional<bqv> a(final dqo $$0, final dqo $$1) {
            final bqj $$2 = new bqj($$0, $$1);
            return Optional.of(new bqv(){

                @Override
                @Nullable
                public cpu createMenu(int $$02, cmw $$12, cmx $$22) {
                    if ($$0.d($$22) && $$1.d($$22)) {
                        $$0.e_($$12.l);
                        $$1.e_($$12.l);
                        return cqc.b($$02, $$12, $$2);
                    }
                    return null;
                }

                @Override
                public wz S_() {
                    if ($$0.ai()) {
                        return $$0.S_();
                    }
                    if ($$1.ai()) {
                        return $$1.S_();
                    }
                    return wz.c("container.chestDouble");
                }
            });
        }

        @Override
        public Optional<bqv> a(dqo $$0) {
            return Optional.of($$0);
        }

        public Optional<bqv> a() {
            return Optional.empty();
        }

        @Override
        public /* synthetic */ Object b() {
            return this.a();
        }
    };

    @Override
    public MapCodec<? extends dhb> a() {
        return b;
    }

    protected dhb(dtb.d $$0, Supplier<dqj<? extends dqo>> $$1) {
        super($$0, $$1);
        this.k((dtc)((dtc)((dtc)((dtc)this.E.b()).a(c, ji.c)).a(d, dtu.a)).a(e, false));
    }

    public static dif.a g(dtc $$0) {
        dtu $$1 = $$0.c(d);
        if ($$1 == dtu.a) {
            return dif.a.a;
        }
        if ($$1 == dtu.c) {
            return dif.a.b;
        }
        return dif.a.c;
    }

    @Override
    protected dmf a_(dtc $$0) {
        return dmf.b;
    }

    @Override
    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        if ($$0.c(e).booleanValue()) {
            $$3.a($$4, epf.c, epf.c.a($$3));
        }
        if ($$2.a(this) && $$1.o().d()) {
            dtu $$6 = $$2.c(d);
            if ($$0.c(d) == dtu.a && $$6 != dtu.a && $$0.c(c) == $$2.c(c) && dhb.h($$2) == $$1.g()) {
                return (dtc)$$0.a(d, $$6.a());
            }
        } else if (dhb.h($$0) == $$1) {
            return (dtc)$$0.a(d, dtu.a);
        }
        return super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        if ($$0.c(d) == dtu.a) {
            return m;
        }
        switch (dhb.h($$0)) {
            default: {
                return i;
            }
            case d: {
                return j;
            }
            case e: {
                return k;
            }
            case f: 
        }
        return l;
    }

    public static ji h(dtc $$0) {
        ji $$1 = $$0.c(c);
        return $$0.c(d) == dtu.b ? $$1.h() : $$1.i();
    }

    @Override
    public dtc a(cyd $$0) {
        ji $$6;
        dtu $$1 = dtu.a;
        ji $$2 = $$0.g().g();
        epe $$3 = $$0.q().b_($$0.a());
        boolean $$4 = $$0.h();
        ji $$5 = $$0.k();
        if ($$5.o().d() && $$4 && ($$6 = this.a($$0, $$5.g())) != null && $$6.o() != $$5.o()) {
            $$2 = $$6;
            dtu dtu2 = $$1 = $$2.i() == $$5.g() ? dtu.c : dtu.b;
        }
        if ($$1 == dtu.a && !$$4) {
            if ($$2 == this.a($$0, $$2.h())) {
                $$1 = dtu.b;
            } else if ($$2 == this.a($$0, $$2.i())) {
                $$1 = dtu.c;
            }
        }
        return (dtc)((dtc)((dtc)this.o().a(c, $$2)).a(d, $$1)).a(e, $$3.a() == epf.c);
    }

    @Override
    protected epe b_(dtc $$0) {
        if ($$0.c(e).booleanValue()) {
            return epf.c.a(false);
        }
        return super.b_($$0);
    }

    @Nullable
    private ji a(cyd $$0, ji $$1) {
        dtc $$2 = $$0.q().a_($$0.a().a($$1));
        return $$2.a(this) && $$2.c(d) == dtu.a ? $$2.c(c) : null;
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
        bqn.a($$0, $$3, $$1, $$2);
        super.a($$0, $$1, $$2, $$3, $$4);
    }

    @Override
    protected bqr a(dtc $$0, dcw $$1, jd $$2, cmx $$3, ewy $$4) {
        if ($$1.B) {
            return bqr.a;
        }
        bqv $$5 = this.b($$0, $$1, $$2);
        if ($$5 != null) {
            $$3.a($$5);
            $$3.b(this.c());
            clo.a($$3, true);
        }
        return bqr.c;
    }

    protected avw<akr> c() {
        return avz.i.b(avz.ao);
    }

    public dqj<? extends dqo> d() {
        return (dqj)this.a.get();
    }

    @Nullable
    public static bqk a(dhb $$0, dtc $$1, dcw $$2, jd $$3, boolean $$4) {
        return $$0.a($$1, $$2, $$3, $$4).apply(n).orElse(null);
    }

    @Override
    public dif.c<? extends dqo> a(dtc $$02, dcw $$12, jd $$2, boolean $$3) {
        BiPredicate<dcx, jd> $$5;
        if ($$3) {
            BiPredicate<dcx, jd> $$4 = ($$0, $$1) -> false;
        } else {
            $$5 = dhb::a;
        }
        return dif.a((dqj)this.a.get(), dhb::g, dhb::h, c, $$02, $$12, $$2, $$5);
    }

    @Override
    @Nullable
    protected bqv b(dtc $$0, dcw $$1, jd $$2) {
        return this.a($$0, $$1, $$2, false).apply(o).orElse(null);
    }

    public static dif.b<dqo, Float2FloatFunction> a(final drl $$0) {
        return new dif.b<dqo, Float2FloatFunction>(){

            @Override
            public Float2FloatFunction a(dqo $$02, dqo $$1) {
                return $$2 -> Math.max($$02.a($$2), $$1.a($$2));
            }

            @Override
            public Float2FloatFunction a(dqo $$02) {
                return $$02::a;
            }

            public Float2FloatFunction a() {
                return $$0::a;
            }

            @Override
            public /* synthetic */ Object b() {
                return this.a();
            }
        };
    }

    @Override
    public dqh a(jd $$0, dtc $$1) {
        return new dqo($$0, $$1);
    }

    @Override
    @Nullable
    public <T extends dqh> dqi<T> a(dcw $$0, dtc $$1, dqj<T> $$2) {
        return $$0.B ? dhb.a($$2, this.d(), dqo::a) : null;
    }

    public static boolean a(dcx $$0, jd $$1) {
        return dhb.a((dcc)$$0, $$1) || dhb.b($$0, $$1);
    }

    private static boolean a(dcc $$0, jd $$1) {
        jd $$2 = $$1.d();
        return $$0.a_($$2).g($$0, $$2);
    }

    private static boolean b(dcx $$0, jd $$1) {
        List<cfh> $$2 = $$0.a(cfh.class, new ewx($$1.u(), $$1.v() + 1, $$1.w(), $$1.u() + 1, $$1.v() + 2, $$1.w() + 1));
        if (!$$2.isEmpty()) {
            for (cfh $$3 : $$2) {
                if (!$$3.x()) continue;
                return true;
            }
        }
        return false;
    }

    @Override
    protected boolean c_(dtc $$0) {
        return true;
    }

    @Override
    protected int a(dtc $$0, dcw $$1, jd $$2) {
        return cpu.b(dhb.a(this, $$0, $$1, $$2, false));
    }

    @Override
    protected dtc a(dtc $$0, dmm $$1) {
        return (dtc)$$0.a(c, $$1.a($$0.c(c)));
    }

    @Override
    protected dtc a(dtc $$0, dkv $$1) {
        return $$0.a($$1.a($$0.c(c)));
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(c, d, e);
    }

    @Override
    protected boolean a(dtc $$0, ept $$1) {
        return false;
    }

    @Override
    protected void a(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
        dqh $$4 = $$1.c_($$2);
        if ($$4 instanceof dqo) {
            ((dqo)$$4).l();
        }
    }
}

