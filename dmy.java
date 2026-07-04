/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.google.common.collect.Maps;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import javax.annotation.Nullable;

public class dmy
extends dfk {
    public static final MapCodec<dmy> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)cti.q.optionalFieldOf("color").forGetter($$0 -> Optional.ofNullable($$0.m)), dmy.u()).apply((Applicative)$$02, ($$0, $$1) -> new dmy($$0.orElse(null), (dtb.d)$$1)));
    private static final wz d = wz.c("container.shulkerBox.unknownContents");
    private static final float e = 1.0f;
    private static final exv f = dfy.a(0.0, 15.0, 0.0, 16.0, 16.0, 16.0);
    private static final exv g = dfy.a(0.0, 0.0, 0.0, 16.0, 1.0, 16.0);
    private static final exv h = dfy.a(0.0, 0.0, 0.0, 1.0, 16.0, 16.0);
    private static final exv i = dfy.a(15.0, 0.0, 0.0, 16.0, 16.0, 16.0);
    private static final exv j = dfy.a(0.0, 0.0, 0.0, 16.0, 16.0, 1.0);
    private static final exv k = dfy.a(0.0, 0.0, 15.0, 16.0, 16.0, 16.0);
    private static final Map<ji, exv> l = ad.a(Maps.newEnumMap(ji.class), (? super T $$0) -> {
        $$0.put(ji.c, j);
        $$0.put(ji.f, i);
        $$0.put(ji.d, k);
        $$0.put(ji.e, h);
        $$0.put(ji.b, f);
        $$0.put(ji.a, g);
    });
    public static final dua<ji> b = dib.a;
    public static final akr c = akr.b("contents");
    @Nullable
    private final cti m;

    public MapCodec<dmy> a() {
        return a;
    }

    public dmy(@Nullable cti $$0, dtb.d $$1) {
        super($$1);
        this.m = $$0;
        this.k((dtc)((dtc)this.E.b()).a(b, ji.b));
    }

    @Override
    public dqh a(jd $$0, dtc $$1) {
        return new drr(this.m, $$0, $$1);
    }

    @Override
    @Nullable
    public <T extends dqh> dqi<T> a(dcw $$0, dtc $$1, dqj<T> $$2) {
        return dmy.a($$2, dqj.x, drr::a);
    }

    @Override
    protected dmf a_(dtc $$0) {
        return dmf.b;
    }

    @Override
    protected bqr a(dtc $$0, dcw $$1, jd $$2, cmx $$3, ewy $$4) {
        if ($$1.B) {
            return bqr.a;
        }
        if ($$3.R_()) {
            return bqr.c;
        }
        dqh $$5 = $$1.c_($$2);
        if ($$5 instanceof drr) {
            drr $$6 = (drr)$$5;
            if (dmy.a($$0, $$1, $$2, $$6)) {
                $$3.a($$6);
                $$3.a(avz.aq);
                clo.a($$3, true);
            }
            return bqr.c;
        }
        return bqr.e;
    }

    private static boolean a(dtc $$0, dcw $$1, jd $$2, drr $$3) {
        if ($$3.l() != drr.a.a) {
            return true;
        }
        ewx $$4 = ckj.a(1.0f, $$0.c(b), 0.0f, 0.5f).a($$2).h(1.0E-6);
        return $$1.b($$4);
    }

    @Override
    public dtc a(cyd $$0) {
        return (dtc)this.o().a(b, $$0.k());
    }

    @Override
    protected void a(dtd.a<dfy, dtc> $$0) {
        $$0.a(new duf[]{b});
    }

    @Override
    public dtc a(dcw $$0, jd $$1, dtc $$2, cmx $$3) {
        dqh $$4 = $$0.c_($$1);
        if ($$4 instanceof drr) {
            drr $$5 = (drr)$$4;
            if (!$$0.B && $$3.f() && !$$5.c()) {
                cuq $$6 = dmy.b(this.b());
                $$6.b($$4.s());
                cjh $$7 = new cjh($$0, (double)$$1.u() + 0.5, (double)$$1.v() + 0.5, (double)$$1.w() + 0.5, $$6);
                $$7.v();
                $$0.b($$7);
            } else {
                $$5.e_($$3);
            }
        }
        return super.a($$0, $$1, $$2, $$3);
    }

    @Override
    protected List<cuq> a(dtc $$0, eru.a $$12) {
        dqh $$2 = $$12.b(eun.h);
        if ($$2 instanceof drr) {
            drr $$3 = (drr)$$2;
            $$12 = $$12.a(c, (Consumer<cuq> $$1) -> {
                for (int $$2 = 0; $$2 < $$3.b(); ++$$2) {
                    $$1.accept($$3.a($$2));
                }
            });
        }
        return super.a($$0, $$12);
    }

    @Override
    protected void a(dtc $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
        if ($$0.a($$3.b())) {
            return;
        }
        dqh $$5 = $$1.c_($$2);
        super.a($$0, $$1, $$2, $$3, $$4);
        if ($$5 instanceof drr) {
            $$1.c($$2, $$0.b());
        }
    }

    @Override
    public void a(cuq $$0, cul.b $$1, List<wz> $$2, cwm $$3) {
        super.a($$0, $$1, $$2, $$3);
        if ($$0.b(kq.af)) {
            $$2.add(d);
        }
        int $$4 = 0;
        int $$5 = 0;
        for (cuq $$6 : $$0.a(kq.ab, cxo.a).d()) {
            ++$$5;
            if ($$4 > 4) continue;
            ++$$4;
            $$2.add(wz.a("container.shulkerBox.itemCount", $$6.w(), $$6.H()));
        }
        if ($$5 - $$4 > 0) {
            $$2.add(wz.a("container.shulkerBox.more", $$5 - $$4).a(n.u));
        }
    }

    @Override
    protected exv b_(dtc $$0, dcc $$1, jd $$2) {
        drr $$4;
        dqh $$3 = $$1.c_($$2);
        if ($$3 instanceof drr && !($$4 = (drr)$$3).v()) {
            return l.get($$0.c(b).g());
        }
        return exs.b();
    }

    @Override
    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        dqh $$4 = $$1.c_($$2);
        if ($$4 instanceof drr) {
            return exs.a(((drr)$$4).a($$0));
        }
        return exs.b();
    }

    @Override
    protected boolean a_(dtc $$0, dcc $$1, jd $$2) {
        return false;
    }

    @Override
    protected boolean c_(dtc $$0) {
        return true;
    }

    @Override
    protected int a(dtc $$0, dcw $$1, jd $$2) {
        return cpu.a($$1.c_($$2));
    }

    @Override
    public cuq a(dcz $$0, jd $$1, dtc $$22) {
        cuq $$3 = super.a($$0, $$1, $$22);
        $$0.a($$1, dqj.x).ifPresent($$2 -> $$2.a($$3, (jo.a)$$0.H_()));
        return $$3;
    }

    @Nullable
    public static cti b(cul $$0) {
        return dmy.a(dfy.a($$0));
    }

    @Nullable
    public static cti a(dfy $$0) {
        if ($$0 instanceof dmy) {
            return ((dmy)$$0).b();
        }
        return null;
    }

    public static dfy a(@Nullable cti $$0) {
        if ($$0 == null) {
            return dga.kP;
        }
        return switch ($$0) {
            default -> throw new MatchException(null, null);
            case cti.a -> dga.kQ;
            case cti.b -> dga.kR;
            case cti.c -> dga.kS;
            case cti.d -> dga.kT;
            case cti.e -> dga.kU;
            case cti.f -> dga.kV;
            case cti.g -> dga.kW;
            case cti.h -> dga.kX;
            case cti.i -> dga.kY;
            case cti.j -> dga.kZ;
            case cti.l -> dga.lb;
            case cti.m -> dga.lc;
            case cti.n -> dga.ld;
            case cti.o -> dga.le;
            case cti.p -> dga.lf;
            case cti.k -> dga.la;
        };
    }

    @Nullable
    public cti b() {
        return this.m;
    }

    public static cuq b(@Nullable cti $$0) {
        return new cuq(dmy.a($$0));
    }

    @Override
    protected dtc a(dtc $$0, dmm $$1) {
        return (dtc)$$0.a(b, $$1.a($$0.c(b)));
    }

    @Override
    protected dtc a(dtc $$0, dkv $$1) {
        return $$0.a($$1.a($$0.c(b)));
    }
}

