/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Reference2ObjectArrayMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.ToIntFunction;
import java.util.stream.Stream;
import javax.annotation.Nullable;

public abstract class dtb
implements cpi {
    protected static final ji[] aF = new ji[]{ji.e, ji.f, ji.c, ji.d, ji.a, ji.b};
    protected final boolean aG;
    protected final float aH;
    protected final boolean aI;
    protected final dnm aJ;
    protected final float aK;
    protected final float aL;
    protected final float aM;
    protected final boolean aN;
    protected final cpl aO;
    protected final d aP;
    @Nullable
    protected akq<erw> aQ;

    public dtb(d $$0) {
        this.aG = $$0.c;
        this.aQ = $$0.m;
        this.aH = $$0.f;
        this.aI = $$0.i;
        this.aJ = $$0.d;
        this.aK = $$0.j;
        this.aL = $$0.k;
        this.aM = $$0.l;
        this.aN = $$0.D;
        this.aO = $$0.E;
        this.aP = $$0;
    }

    public d t() {
        return this.aP;
    }

    protected abstract MapCodec<? extends dfy> a();

    protected static <B extends dfy> RecordCodecBuilder<B, d> u() {
        return d.a.fieldOf("properties").forGetter(dtb::t);
    }

    public static <B extends dfy> MapCodec<B> b(Function<d, B> $$0) {
        return RecordCodecBuilder.mapCodec($$1 -> $$1.group(dtb.u()).apply((Applicative)$$1, $$0));
    }

    protected void a(dtc $$0, dcx $$1, jd $$2, int $$3, int $$4) {
    }

    protected boolean a(dtc $$0, ept $$1) {
        switch ($$1) {
            case a: {
                return !$$0.r(dcl.a, jd.c);
            }
            case b: {
                return $$0.u().a(awk.a);
            }
            case c: {
                return !$$0.r(dcl.a, jd.c);
            }
        }
        return false;
    }

    protected dtc a(dtc $$0, ji $$1, dtc $$2, dcx $$3, jd $$4, jd $$5) {
        return $$0;
    }

    protected boolean a(dtc $$0, dtc $$1, ji $$2) {
        return false;
    }

    protected void a(dtc $$0, dcw $$1, jd $$2, dfy $$3, jd $$4, boolean $$5) {
        agf.a($$1, $$2);
    }

    protected void b(dtc $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
    }

    protected void a(dtc $$0, dcw $$1, jd $$2, dtc $$3, boolean $$4) {
        if ($$0.t() && !$$0.a($$3.b())) {
            $$1.o($$2);
        }
    }

    protected void a(dtc $$0, dcw $$1, jd $$22, dco $$3, BiConsumer<cuq, jd> $$4) {
        if ($$0.i() || $$3.j() == dco.a.d) {
            return;
        }
        dfy $$5 = $$0.b();
        boolean $$6 = $$3.f() instanceof cmx;
        if ($$5.a($$3) && $$1 instanceof aqu) {
            aqu $$7 = (aqu)$$1;
            dqh $$8 = $$0.t() ? $$1.c_($$22) : null;
            eru.a $$9 = new eru.a($$7).a(eun.f, exc.b($$22)).a(eun.i, cuq.l).b(eun.h, $$8).b(eun.a, $$3.g());
            if ($$3.j() == dco.a.c) {
                $$9.a(eun.j, Float.valueOf($$3.a()));
            }
            $$0.a($$7, $$22, cuq.l, $$6);
            $$0.a($$9).forEach($$2 -> $$4.accept((cuq)$$2, $$22));
        }
        $$1.a($$22, dga.a.o(), 3);
        $$5.a($$1, $$22, $$3);
    }

    protected bqr a(dtc $$0, dcw $$1, jd $$2, cmx $$3, ewy $$4) {
        return bqr.e;
    }

    protected bqt a(cuq $$0, dtc $$1, dcw $$2, jd $$3, cmx $$4, bqq $$5, ewy $$6) {
        return bqt.d;
    }

    protected boolean a(dtc $$0, dcw $$1, jd $$2, int $$3, int $$4) {
        return false;
    }

    protected dmf a_(dtc $$0) {
        return dmf.c;
    }

    protected boolean f_(dtc $$0) {
        return false;
    }

    protected boolean e_(dtc $$0) {
        return false;
    }

    protected epe b_(dtc $$0) {
        return epf.a.g();
    }

    protected boolean c_(dtc $$0) {
        return false;
    }

    protected float av_() {
        return 0.25f;
    }

    protected float ax_() {
        return 0.2f;
    }

    @Override
    public cpl i() {
        return this.aO;
    }

    protected dtc a(dtc $$0, dmm $$1) {
        return $$0;
    }

    protected dtc a(dtc $$0, dkv $$1) {
        return $$0;
    }

    protected boolean a(dtc $$0, cyd $$1) {
        return $$0.r() && ($$1.n().e() || !$$1.n().a(this.r()));
    }

    protected boolean a(dtc $$0, epd $$1) {
        return $$0.r() || !$$0.e();
    }

    protected List<cuq> a(dtc $$0, eru.a $$1) {
        akq<erw> $$2 = this.v();
        if ($$2 == ern.a) {
            return Collections.emptyList();
        }
        eru $$3 = $$1.a(eun.g, $$0).a(eum.r);
        aqu $$4 = $$3.a();
        erw $$5 = $$4.o().be().b($$2);
        return $$5.a($$3);
    }

    protected long a(dtc $$0, jd $$1) {
        return ayo.a($$1);
    }

    protected exv f(dtc $$0, dcc $$1, jd $$2) {
        return $$0.j($$1, $$2);
    }

    protected exv b_(dtc $$0, dcc $$1, jd $$2) {
        return this.b($$0, $$1, $$2, exh.a());
    }

    protected exv a(dtc $$0, dcc $$1, jd $$2) {
        return exs.a();
    }

    protected int g(dtc $$0, dcc $$1, jd $$2) {
        if ($$0.i($$1, $$2)) {
            return $$1.Q();
        }
        return $$0.a($$1, $$2) ? 0 : 1;
    }

    @Nullable
    protected bqv b(dtc $$0, dcw $$1, jd $$2) {
        return null;
    }

    protected boolean a(dtc $$0, dcz $$1, jd $$2) {
        return true;
    }

    protected float d(dtc $$0, dcc $$1, jd $$2) {
        return $$0.r($$1, $$2) ? 0.2f : 1.0f;
    }

    protected int a(dtc $$0, dcw $$1, jd $$2) {
        return 0;
    }

    protected exv a(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return exs.b();
    }

    protected exv b(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return this.aG ? $$0.j($$1, $$2) : exs.a();
    }

    protected boolean c(dtc $$0, dcc $$1, jd $$2) {
        return dfy.a($$0.k($$1, $$2));
    }

    protected boolean h(dtc $$0, dcc $$1, jd $$2) {
        return dfy.a($$0.c($$1, $$2));
    }

    protected exv c(dtc $$0, dcc $$1, jd $$2, exh $$3) {
        return this.b($$0, $$1, $$2, $$3);
    }

    protected void b(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
    }

    protected void a(dtc $$0, aqu $$1, jd $$2, ayw $$3) {
    }

    protected float a(dtc $$0, cmx $$1, dcc $$2, jd $$3) {
        float $$4 = $$0.h($$2, $$3);
        if ($$4 == -1.0f) {
            return 0.0f;
        }
        int $$5 = $$1.d($$0) ? 30 : 100;
        return $$1.c($$0) / $$4 / (float)$$5;
    }

    protected void a(dtc $$0, aqu $$1, jd $$2, cuq $$3, boolean $$4) {
    }

    protected void a_(dtc $$0, dcw $$1, jd $$2, cmx $$3) {
    }

    protected int a(dtc $$0, dcc $$1, jd $$2, ji $$3) {
        return 0;
    }

    protected void a(dtc $$0, dcw $$1, jd $$2, bsr $$3) {
    }

    protected int b(dtc $$0, dcc $$1, jd $$2, ji $$3) {
        return 0;
    }

    public final akq<erw> v() {
        if (this.aQ == null) {
            akr $$0 = lt.e.b(this.q());
            this.aQ = akq.a(lu.bc, $$0.f("blocks/"));
        }
        return this.aQ;
    }

    protected void a(dcw $$0, dtc $$1, ewy $$2, cnp $$3) {
    }

    protected boolean a_(dtc $$0, dcc $$1, jd $$2) {
        return !dfy.a($$0.j($$1, $$2)) && $$0.u().c();
    }

    protected boolean d_(dtc $$0) {
        return this.aI;
    }

    protected dnm g_(dtc $$0) {
        return this.aJ;
    }

    public abstract cul r();

    protected abstract dfy q();

    public epi w() {
        return this.aP.b.apply(this.q().o());
    }

    public float x() {
        return this.aP.g;
    }

    public static class d {
        public static final Codec<d> a = Codec.unit(() -> dtb$d.a());
        Function<dtc, epi> b = $$0 -> epi.a;
        boolean c = true;
        dnm d = dnm.f;
        ToIntFunction<dtc> e = $$0 -> 0;
        float f;
        float g;
        boolean h;
        boolean i;
        float j = 0.6f;
        float k = 1.0f;
        float l = 1.0f;
        akq<erw> m;
        boolean n = true;
        boolean o;
        boolean p;
        @Deprecated
        boolean q;
        @Deprecated
        boolean r;
        boolean s;
        epj t = epj.a;
        boolean u = true;
        dud v = dud.a;
        boolean w;
        e<bsx<?>> x = ($$0, $$1, $$2, $$3) -> $$0.d($$1, $$2, ji.b) && $$0.h() < 14;
        f y = ($$0, $$1, $$2) -> $$0.r($$1, $$2);
        f z;
        f A = this.z = ($$0, $$1, $$2) -> $$0.d() && $$0.r($$1, $$2);
        f B = ($$0, $$1, $$2) -> false;
        f C = ($$0, $$1, $$2) -> false;
        boolean D;
        cpl E = cpn.f;
        @Nullable
        b F;

        private d() {
        }

        public static d a() {
            return new d();
        }

        public static d a(dtb $$0) {
            d $$1 = dtb$d.b($$0);
            d $$2 = $$0.aP;
            $$1.l = $$2.l;
            $$1.y = $$2.y;
            $$1.x = $$2.x;
            $$1.B = $$2.B;
            $$1.z = $$2.z;
            $$1.A = $$2.A;
            $$1.m = $$2.m;
            return $$1;
        }

        @Deprecated
        public static d b(dtb $$0) {
            d $$1 = new d();
            d $$2 = $$0.aP;
            $$1.g = $$2.g;
            $$1.f = $$2.f;
            $$1.c = $$2.c;
            $$1.i = $$2.i;
            $$1.e = $$2.e;
            $$1.b = $$2.b;
            $$1.d = $$2.d;
            $$1.j = $$2.j;
            $$1.k = $$2.k;
            $$1.D = $$2.D;
            $$1.n = $$2.n;
            $$1.o = $$2.o;
            $$1.p = $$2.p;
            $$1.q = $$2.q;
            $$1.r = $$2.r;
            $$1.s = $$2.s;
            $$1.t = $$2.t;
            $$1.h = $$2.h;
            $$1.F = $$2.F;
            $$1.u = $$2.u;
            $$1.E = $$2.E;
            $$1.C = $$2.C;
            $$1.v = $$2.v;
            $$1.w = $$2.w;
            return $$1;
        }

        public d a(cti $$0) {
            this.b = $$1 -> $$0.e();
            return this;
        }

        public d a(epi $$0) {
            this.b = $$1 -> $$0;
            return this;
        }

        public d a(Function<dtc, epi> $$0) {
            this.b = $$0;
            return this;
        }

        public d b() {
            this.c = false;
            this.n = false;
            return this;
        }

        public d c() {
            this.n = false;
            return this;
        }

        public d a(float $$0) {
            this.j = $$0;
            return this;
        }

        public d b(float $$0) {
            this.k = $$0;
            return this;
        }

        public d c(float $$0) {
            this.l = $$0;
            return this;
        }

        public d a(dnm $$0) {
            this.d = $$0;
            return this;
        }

        public d a(ToIntFunction<dtc> $$0) {
            this.e = $$0;
            return this;
        }

        public d a(float $$0, float $$1) {
            return this.e($$0).f($$1);
        }

        public d d() {
            return this.d(0.0f);
        }

        public d d(float $$0) {
            this.a($$0, $$0);
            return this;
        }

        public d e() {
            this.i = true;
            return this;
        }

        public d f() {
            this.D = true;
            return this;
        }

        public d g() {
            this.m = ern.a;
            return this;
        }

        public d a(dfy $$0) {
            this.m = $$0.v();
            return this;
        }

        public d h() {
            this.p = true;
            return this;
        }

        public d i() {
            this.q = true;
            return this;
        }

        public d j() {
            this.s = true;
            return this;
        }

        @Deprecated
        public d k() {
            this.r = true;
            return this;
        }

        public d a(epj $$0) {
            this.t = $$0;
            return this;
        }

        public d l() {
            this.o = true;
            return this;
        }

        public d a(e<bsx<?>> $$0) {
            this.x = $$0;
            return this;
        }

        public d a(f $$0) {
            this.y = $$0;
            return this;
        }

        public d b(f $$0) {
            this.z = $$0;
            return this;
        }

        public d c(f $$0) {
            this.A = $$0;
            return this;
        }

        public d d(f $$0) {
            this.B = $$0;
            return this;
        }

        public d e(f $$0) {
            this.C = $$0;
            return this;
        }

        public d m() {
            this.h = true;
            return this;
        }

        public d e(float $$0) {
            this.g = $$0;
            return this;
        }

        public d f(float $$0) {
            this.f = Math.max(0.0f, $$0);
            return this;
        }

        public d a(c $$02) {
            this.F = switch ($$02.ordinal()) {
                default -> throw new MatchException(null, null);
                case 0 -> null;
                case 2 -> ($$0, $$1, $$2) -> {
                    dfy $$3 = $$0.b();
                    long $$4 = ayo.b($$2.u(), 0, $$2.w());
                    double $$5 = ((double)((float)($$4 >> 4 & 0xFL) / 15.0f) - 1.0) * (double)$$3.ax_();
                    float $$6 = $$3.av_();
                    double $$7 = ayo.a(((double)((float)($$4 & 0xFL) / 15.0f) - 0.5) * 0.5, (double)(-$$6), (double)$$6);
                    double $$8 = ayo.a(((double)((float)($$4 >> 8 & 0xFL) / 15.0f) - 0.5) * 0.5, (double)(-$$6), (double)$$6);
                    return new exc($$7, $$5, $$8);
                };
                case 1 -> ($$0, $$1, $$2) -> {
                    dfy $$3 = $$0.b();
                    long $$4 = ayo.b($$2.u(), 0, $$2.w());
                    float $$5 = $$3.av_();
                    double $$6 = ayo.a(((double)((float)($$4 & 0xFL) / 15.0f) - 0.5) * 0.5, (double)(-$$5), (double)$$5);
                    double $$7 = ayo.a(((double)((float)($$4 >> 8 & 0xFL) / 15.0f) - 0.5) * 0.5, (double)(-$$5), (double)$$5);
                    return new exc($$6, 0.0, $$7);
                };
            };
            return this;
        }

        public d n() {
            this.u = false;
            return this;
        }

        public d a(cpj ... $$0) {
            this.E = cpn.d.a($$0);
            return this;
        }

        public d a(dud $$0) {
            this.v = $$0;
            return this;
        }

        public d o() {
            this.w = true;
            return this;
        }
    }

    public static interface e<A> {
        public boolean test(dtc var1, dcc var2, jd var3, A var4);
    }

    public static interface b {
        public exc evaluate(dtc var1, dcc var2, jd var3);
    }

    public static interface f {
        public boolean test(dtc var1, dcc var2, jd var3);
    }

    public static abstract class dtb$a
    extends dte<dfy, dtc> {
        private final int b;
        private final boolean g;
        private final boolean h;
        private final boolean i;
        @Deprecated
        private final boolean j;
        @Deprecated
        private boolean k;
        private final epj l;
        private final epi m;
        private final float n;
        private final boolean o;
        private final boolean p;
        private final f q;
        private final f r;
        private final f s;
        private final f t;
        private final f u;
        @Nullable
        private final b v;
        private final boolean w;
        private final dud x;
        private final boolean y;
        @Nullable
        protected a a;
        private epe z = epf.a.g();
        private boolean A;

        protected dtb$a(dfy $$0, Reference2ObjectArrayMap<duf<?>, Comparable<?>> $$1, MapCodec<dtc> $$2) {
            super($$0, $$1, $$2);
            d $$3 = $$0.aP;
            this.b = $$3.e.applyAsInt(this.x());
            this.g = $$0.f_(this.x());
            this.h = $$3.o;
            this.i = $$3.p;
            this.j = $$3.q;
            this.l = $$3.t;
            this.m = $$3.b.apply(this.x());
            this.n = $$3.g;
            this.o = $$3.h;
            this.p = $$3.n;
            this.q = $$3.y;
            this.r = $$3.z;
            this.s = $$3.A;
            this.t = $$3.B;
            this.u = $$3.C;
            this.v = $$3.F;
            this.w = $$3.u;
            this.x = $$3.v;
            this.y = $$3.w;
        }

        private boolean D() {
            if (((dfy)this.e).aP.s) {
                return true;
            }
            if (((dfy)this.e).aP.r) {
                return false;
            }
            if (this.a == null) {
                return false;
            }
            exv $$0 = this.a.b;
            if ($$0.c()) {
                return false;
            }
            ewx $$1 = $$0.a();
            if ($$1.a() >= 0.7291666666666666) {
                return true;
            }
            return $$1.c() >= 1.0;
        }

        public void a() {
            this.z = ((dfy)this.e).b_(this.x());
            this.A = ((dfy)this.e).d_(this.x());
            if (!this.b().p()) {
                this.a = new a(this.x());
            }
            this.k = this.D();
        }

        public dfy b() {
            return (dfy)this.e;
        }

        public jm<dfy> c() {
            return ((dfy)this.e).s();
        }

        @Deprecated
        public boolean d() {
            dfy $$0 = this.b();
            return $$0 != dga.bs && $$0 != dga.mY && this.e();
        }

        @Deprecated
        public boolean e() {
            return this.k;
        }

        public boolean a(dcc $$0, jd $$1, bsx<?> $$2) {
            return this.b().aP.x.test(this.x(), $$0, $$1, $$2);
        }

        public boolean a(dcc $$0, jd $$1) {
            if (this.a != null) {
                return this.a.g;
            }
            return this.b().a_(this.x(), $$0, $$1);
        }

        public int b(dcc $$0, jd $$1) {
            if (this.a != null) {
                return this.a.h;
            }
            return this.b().g(this.x(), $$0, $$1);
        }

        public exv a(dcc $$0, jd $$1, ji $$2) {
            if (this.a != null && this.a.i != null) {
                return this.a.i[$$2.ordinal()];
            }
            return exs.a(this.c($$0, $$1), $$2);
        }

        public exv c(dcc $$0, jd $$1) {
            return this.b().f(this.x(), $$0, $$1);
        }

        public boolean f() {
            return this.a == null || this.a.c;
        }

        public boolean g() {
            return this.g;
        }

        public int h() {
            return this.b;
        }

        public boolean i() {
            return this.h;
        }

        public boolean j() {
            return this.i;
        }

        @Deprecated
        public boolean k() {
            return this.j;
        }

        public epi d(dcc $$0, jd $$1) {
            return this.m;
        }

        public dtc a(dmm $$0) {
            return this.b().a(this.x(), $$0);
        }

        public dtc a(dkv $$0) {
            return this.b().a(this.x(), $$0);
        }

        public dmf l() {
            return this.b().a_(this.x());
        }

        public boolean e(dcc $$0, jd $$1) {
            return this.u.test(this.x(), $$0, $$1);
        }

        public float f(dcc $$0, jd $$1) {
            return this.b().d(this.x(), $$0, $$1);
        }

        public boolean g(dcc $$0, jd $$1) {
            return this.q.test(this.x(), $$0, $$1);
        }

        public boolean m() {
            return this.b().e_(this.x());
        }

        public int b(dcc $$0, jd $$1, ji $$2) {
            return this.b().a(this.x(), $$0, $$1, $$2);
        }

        public boolean n() {
            return this.b().c_(this.x());
        }

        public int a(dcw $$0, jd $$1) {
            return this.b().a(this.x(), $$0, $$1);
        }

        public float h(dcc $$0, jd $$1) {
            return this.n;
        }

        public float a(cmx $$0, dcc $$1, jd $$2) {
            return this.b().a(this.x(), $$0, $$1, $$2);
        }

        public int c(dcc $$0, jd $$1, ji $$2) {
            return this.b().b(this.x(), $$0, $$1, $$2);
        }

        public epj o() {
            return this.l;
        }

        public boolean i(dcc $$0, jd $$1) {
            if (this.a != null) {
                return this.a.a;
            }
            dtc $$2 = this.x();
            if ($$2.p()) {
                return dfy.a($$2.c($$0, $$1));
            }
            return false;
        }

        public boolean p() {
            return this.p;
        }

        public boolean a(dtc $$0, ji $$1) {
            return this.b().a(this.x(), $$0, $$1);
        }

        public exv j(dcc $$0, jd $$1) {
            return this.a($$0, $$1, exh.a());
        }

        public exv a(dcc $$0, jd $$1, exh $$2) {
            return this.b().a(this.x(), $$0, $$1, $$2);
        }

        public exv k(dcc $$0, jd $$1) {
            if (this.a != null) {
                return this.a.b;
            }
            return this.b($$0, $$1, exh.a());
        }

        public exv b(dcc $$0, jd $$1, exh $$2) {
            return this.b().b(this.x(), $$0, $$1, $$2);
        }

        public exv l(dcc $$0, jd $$1) {
            return this.b().b_(this.x(), $$0, $$1);
        }

        public exv c(dcc $$0, jd $$1, exh $$2) {
            return this.b().c(this.x(), $$0, $$1, $$2);
        }

        public exv m(dcc $$0, jd $$1) {
            return this.b().a(this.x(), $$0, $$1);
        }

        public final boolean a(dcc $$0, jd $$1, bsr $$2) {
            return this.a($$0, $$1, $$2, ji.b);
        }

        public final boolean a(dcc $$0, jd $$1, bsr $$2, ji $$3) {
            return dfy.a(this.b($$0, $$1, exh.a($$2)), $$3);
        }

        public exc n(dcc $$0, jd $$1) {
            b $$2 = this.v;
            if ($$2 != null) {
                return $$2.evaluate(this.x(), $$0, $$1);
            }
            return exc.b;
        }

        public boolean q() {
            return this.v != null;
        }

        public boolean a(dcw $$0, jd $$1, int $$2, int $$3) {
            return this.b().a(this.x(), $$0, $$1, $$2, $$3);
        }

        public void a(dcw $$0, jd $$1, dfy $$2, jd $$3, boolean $$4) {
            this.b().a(this.x(), $$0, $$1, $$2, $$3, $$4);
        }

        public final void a(dcx $$0, jd $$1, int $$2) {
            this.a($$0, $$1, $$2, 512);
        }

        public final void a(dcx $$0, jd $$1, int $$2, int $$3) {
            jd.a $$4 = new jd.a();
            for (ji $$5 : aF) {
                $$4.a((kh)$$1, $$5);
                $$0.a($$5.g(), this.x(), $$4, $$1, $$2, $$3);
            }
        }

        public final void b(dcx $$0, jd $$1, int $$2) {
            this.b($$0, $$1, $$2, 512);
        }

        public void b(dcx $$0, jd $$1, int $$2, int $$3) {
            this.b().a(this.x(), $$0, $$1, $$2, $$3);
        }

        public void a(dcw $$0, jd $$1, dtc $$2, boolean $$3) {
            this.b().b(this.x(), $$0, $$1, $$2, $$3);
        }

        public void b(dcw $$0, jd $$1, dtc $$2, boolean $$3) {
            this.b().a(this.x(), $$0, $$1, $$2, $$3);
        }

        public void a(dcw $$0, jd $$1, dco $$2, BiConsumer<cuq, jd> $$3) {
            this.b().a(this.x(), $$0, $$1, $$2, $$3);
        }

        public void a(aqu $$0, jd $$1, ayw $$2) {
            this.b().a(this.x(), $$0, $$1, $$2);
        }

        public void b(aqu $$0, jd $$1, ayw $$2) {
            this.b().b(this.x(), $$0, $$1, $$2);
        }

        public void a(dcw $$0, jd $$1, bsr $$2) {
            this.b().a(this.x(), $$0, $$1, $$2);
        }

        public void a(aqu $$0, jd $$1, cuq $$2, boolean $$3) {
            this.b().a(this.x(), $$0, $$1, $$2, $$3);
        }

        public List<cuq> a(eru.a $$0) {
            return this.b().a(this.x(), $$0);
        }

        public bqt a(cuq $$0, dcw $$1, cmx $$2, bqq $$3, ewy $$4) {
            return this.b().a($$0, this.x(), $$1, $$4.a(), $$2, $$3, $$4);
        }

        public bqr a(dcw $$0, cmx $$1, ewy $$2) {
            return this.b().a(this.x(), $$0, $$2.a(), $$1, $$2);
        }

        public void a(dcw $$0, jd $$1, cmx $$2) {
            this.b().a_(this.x(), $$0, $$1, $$2);
        }

        public boolean o(dcc $$0, jd $$1) {
            return this.r.test(this.x(), $$0, $$1);
        }

        public boolean p(dcc $$0, jd $$1) {
            return this.s.test(this.x(), $$0, $$1);
        }

        public dtc a(ji $$0, dtc $$1, dcx $$2, jd $$3, jd $$4) {
            return this.b().a(this.x(), $$0, $$1, $$2, $$3, $$4);
        }

        public boolean a(ept $$0) {
            return this.b().a(this.x(), $$0);
        }

        public boolean a(cyd $$0) {
            return this.b().a(this.x(), $$0);
        }

        public boolean a(epd $$0) {
            return this.b().a(this.x(), $$0);
        }

        public boolean r() {
            return this.y;
        }

        public boolean a(dcz $$0, jd $$1) {
            return this.b().a(this.x(), $$0, $$1);
        }

        public boolean q(dcc $$0, jd $$1) {
            return this.t.test(this.x(), $$0, $$1);
        }

        @Nullable
        public bqv b(dcw $$0, jd $$1) {
            return this.b().b(this.x(), $$0, $$1);
        }

        @Override
        public boolean a(awu<dfy> $$0) {
            return this.b().s().a($$0);
        }

        @Override
        public boolean a(awu<dfy> $$0, Predicate<dtb$a> $$1) {
            return this.a($$0) && $$1.test(this);
        }

        @Override
        public boolean a(jq<dfy> $$0) {
            return $$0.a(this.b().s());
        }

        @Override
        public boolean a(jm<dfy> $$0) {
            return this.a($$0.a());
        }

        public Stream<awu<dfy>> s() {
            return this.b().s().c();
        }

        public boolean t() {
            return this.b() instanceof diq;
        }

        @Nullable
        public <T extends dqh> dqi<T> a(dcw $$0, dqj<T> $$1) {
            if (this.b() instanceof diq) {
                return ((diq)((Object)this.b())).a($$0, this.x(), $$1);
            }
            return null;
        }

        public boolean a(dfy $$0) {
            return this.b() == $$0;
        }

        @Override
        public boolean a(akq<dfy> $$0) {
            return this.b().s().a($$0);
        }

        public epe u() {
            return this.z;
        }

        public boolean v() {
            return this.A;
        }

        public long a(jd $$0) {
            return this.b().a(this.x(), $$0);
        }

        public dnm w() {
            return this.b().g_(this.x());
        }

        public void a(dcw $$0, dtc $$1, ewy $$2, cnp $$3) {
            this.b().a($$0, $$1, $$2, $$3);
        }

        public boolean d(dcc $$0, jd $$1, ji $$2) {
            return this.a($$0, $$1, $$2, doa.a);
        }

        public boolean a(dcc $$0, jd $$1, ji $$2, doa $$3) {
            if (this.a != null) {
                return this.a.a($$2, $$3);
            }
            return $$3.a(this.x(), $$0, $$1, $$2);
        }

        public boolean r(dcc $$0, jd $$1) {
            if (this.a != null) {
                return this.a.d;
            }
            return this.b().c(this.x(), $$0, $$1);
        }

        protected abstract dtc x();

        public boolean y() {
            return this.o;
        }

        public boolean z() {
            return this.w;
        }

        public dud A() {
            return this.x;
        }

        static final class a {
            private static final ji[] e = ji.values();
            private static final int f = doa.values().length;
            protected final boolean a;
            final boolean g;
            final int h;
            @Nullable
            final exv[] i;
            protected final exv b;
            protected final boolean c;
            private final boolean[] j;
            protected final boolean d;

            a(dtc $$02) {
                dfy $$1 = $$02.b();
                this.a = $$02.i(dcl.a, jd.c);
                this.g = $$1.a_($$02, dcl.a, jd.c);
                this.h = $$1.g($$02, dcl.a, jd.c);
                if (!$$02.p()) {
                    this.i = null;
                } else {
                    this.i = new exv[e.length];
                    exv $$2 = $$1.f($$02, dcl.a, jd.c);
                    ji[] jiArray = e;
                    int n2 = jiArray.length;
                    for (int i2 = 0; i2 < n2; ++i2) {
                        ji $$3 = jiArray[i2];
                        this.i[$$3.ordinal()] = exs.a($$2, $$3);
                    }
                }
                this.b = $$1.b($$02, (dcc)dcl.a, jd.c, exh.a());
                if (!this.b.c() && $$02.q()) {
                    throw new IllegalStateException(String.format(Locale.ROOT, "%s has a collision shape and an offset type, but is not marked as dynamicShape in its properties.", lt.e.b($$1)));
                }
                this.c = Arrays.stream(ji.a.values()).anyMatch($$0 -> this.b.b((ji.a)$$0) < 0.0 || this.b.c((ji.a)$$0) > 1.0);
                this.j = new boolean[e.length * f];
                for (ji $$4 : e) {
                    for (doa $$5 : doa.values()) {
                        this.j[dtb$a$a.b((ji)$$4, (doa)$$5)] = $$5.a($$02, dcl.a, jd.c, $$4);
                    }
                }
                this.d = dfy.a($$02.k(dcl.a, jd.c));
            }

            public boolean a(ji $$0, doa $$1) {
                return this.j[dtb$a$a.b($$0, $$1)];
            }

            private static int b(ji $$0, doa $$1) {
                return $$0.ordinal() * f + $$1.ordinal();
            }
        }
    }

    public static final class c
    extends Enum<c> {
        public static final /* enum */ c a = new c();
        public static final /* enum */ c b = new c();
        public static final /* enum */ c c = new c();
        private static final /* synthetic */ c[] d;

        public static c[] values() {
            return (c[])d.clone();
        }

        public static c valueOf(String $$0) {
            return Enum.valueOf(c.class, $$0);
        }

        private static /* synthetic */ c[] a() {
            return new c[]{a, b, c};
        }

        static {
            d = dtb$c.a();
        }
    }
}

