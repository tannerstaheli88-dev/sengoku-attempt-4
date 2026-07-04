/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DynamicOps
 *  it.unimi.dsi.fastutil.ints.IntSet
 *  javax.annotation.Nullable
 *  org.joml.Quaternionf
 *  org.joml.Vector3f
 *  org.slf4j.Logger
 */
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Optional;
import java.util.function.IntFunction;
import javax.annotation.Nullable;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.slf4j.Logger;

public abstract class bsq
extends bsr {
    static final Logger p = LogUtils.getLogger();
    public static final int b = -1;
    private static final ajw<Integer> q = aka.a(bsq.class, ajy.b);
    private static final ajw<Integer> r = aka.a(bsq.class, ajy.b);
    private static final ajw<Integer> s = aka.a(bsq.class, ajy.b);
    private static final ajw<Vector3f> t = aka.a(bsq.class, ajy.D);
    private static final ajw<Vector3f> u = aka.a(bsq.class, ajy.D);
    private static final ajw<Quaternionf> v = aka.a(bsq.class, ajy.E);
    private static final ajw<Quaternionf> aD = aka.a(bsq.class, ajy.E);
    private static final ajw<Byte> aE = aka.a(bsq.class, ajy.a);
    private static final ajw<Integer> aF = aka.a(bsq.class, ajy.b);
    private static final ajw<Float> aG = aka.a(bsq.class, ajy.d);
    private static final ajw<Float> aH = aka.a(bsq.class, ajy.d);
    private static final ajw<Float> aI = aka.a(bsq.class, ajy.d);
    private static final ajw<Float> aJ = aka.a(bsq.class, ajy.d);
    private static final ajw<Float> aK = aka.a(bsq.class, ajy.d);
    private static final ajw<Integer> aL = aka.a(bsq.class, ajy.b);
    private static final IntSet aM = IntSet.of((int[])new int[]{t.a(), u.a(), v.a(), aD.a(), aE.a(), aF.a(), aH.a(), aI.a()});
    private static final float aN = 0.0f;
    private static final float aO = 1.0f;
    private static final int aP = -1;
    public static final String c = "teleport_duration";
    public static final String d = "interpolation_duration";
    public static final String e = "start_interpolation";
    public static final String f = "transformation";
    public static final String g = "billboard";
    public static final String h = "brightness";
    public static final String i = "view_range";
    public static final String j = "shadow_radius";
    public static final String k = "shadow_strength";
    public static final String l = "width";
    public static final String m = "height";
    public static final String n = "glow_color_override";
    private long aQ = Integer.MIN_VALUE;
    private int aR;
    private float aS;
    private ewx aT;
    protected boolean o;
    private boolean aU;
    private boolean aV;
    @Nullable
    private k aW;
    @Nullable
    private j aX;

    public bsq(bsx<?> $$0, dcw $$1) {
        super($$0, $$1);
        this.ag = true;
        this.au = true;
        this.aT = this.cK();
    }

    @Override
    public void a(ajw<?> $$0) {
        super.a($$0);
        if (aK.equals($$0) || aJ.equals($$0)) {
            this.F();
        }
        if (q.equals($$0)) {
            this.aU = true;
        }
        if (r.equals($$0)) {
            this.aV = true;
        }
        if (aM.contains($$0.a())) {
            this.o = true;
        }
    }

    private static j a(aka $$0) {
        Vector3f $$1 = $$0.a(t);
        Quaternionf $$2 = $$0.a(v);
        Vector3f $$3 = $$0.a(u);
        Quaternionf $$4 = $$0.a(aD);
        return new j($$1, $$2, $$3, $$4);
    }

    @Override
    public void l() {
        bsr $$0 = this.dc();
        if ($$0 != null && $$0.dJ()) {
            this.ad();
        }
        if (this.dO().B) {
            if (this.aU) {
                this.aU = false;
                int $$1 = this.t();
                this.aQ = this.ai + $$1;
            }
            if (this.aV) {
                this.aV = false;
                this.aR = this.s();
            }
            if (this.o) {
                this.o = false;
                boolean $$2 = this.aR != 0;
                this.aW = $$2 && this.aW != null ? this.a(this.aW, this.aS) : this.H();
                this.a($$2, this.aS);
            }
            if (this.aX != null) {
                if (this.aX.a == 0) {
                    this.aX.a(this);
                    this.bv();
                    this.aX = null;
                } else {
                    this.aX.b(this);
                    --this.aX.a;
                    if (this.aX.a == 0) {
                        this.aX = null;
                    }
                }
            }
        }
    }

    protected abstract void a(boolean var1, float var2);

    @Override
    protected void a(aka.a $$0) {
        $$0.a(s, 0);
        $$0.a(q, 0);
        $$0.a(r, 0);
        $$0.a(t, new Vector3f());
        $$0.a(u, new Vector3f(1.0f, 1.0f, 1.0f));
        $$0.a(aD, new Quaternionf());
        $$0.a(v, new Quaternionf());
        $$0.a(aE, a.a.a());
        $$0.a(aF, -1);
        $$0.a(aG, Float.valueOf(1.0f));
        $$0.a(aH, Float.valueOf(0.0f));
        $$0.a(aI, Float.valueOf(1.0f));
        $$0.a(aJ, Float.valueOf(0.0f));
        $$0.a(aK, Float.valueOf(0.0f));
        $$0.a(aL, -1);
    }

    @Override
    protected void a(ub $$02) {
        if ($$02.e(f)) {
            j.b.decode((DynamicOps)up.a, (Object)$$02.c(f)).resultOrPartial(ad.a("Display entity", arg_0 -> ((Logger)p).error(arg_0))).ifPresent($$0 -> this.a((j)$$0.getFirst()));
        }
        if ($$02.b(d, 99)) {
            int $$1 = $$02.h(d);
            this.b($$1);
        }
        if ($$02.b(e, 99)) {
            int $$2 = $$02.h(e);
            this.c($$2);
        }
        if ($$02.b(c, 99)) {
            int $$3 = $$02.h(c);
            this.d(ayo.a($$3, 0, 59));
        }
        if ($$02.b(g, 8)) {
            a.e.decode((DynamicOps)up.a, (Object)$$02.c(g)).resultOrPartial(ad.a("Display entity", arg_0 -> ((Logger)p).error(arg_0))).ifPresent($$0 -> this.a((a)$$0.getFirst()));
        }
        if ($$02.b(i, 99)) {
            this.b($$02.j(i));
        }
        if ($$02.b(j, 99)) {
            this.c($$02.j(j));
        }
        if ($$02.b(k, 99)) {
            this.v($$02.j(k));
        }
        if ($$02.b(l, 99)) {
            this.w($$02.j(l));
        }
        if ($$02.b(m, 99)) {
            this.x($$02.j(m));
        }
        if ($$02.b(n, 99)) {
            this.m($$02.h(n));
        }
        if ($$02.b(h, 10)) {
            axd.b.decode((DynamicOps)up.a, (Object)$$02.c(h)).resultOrPartial(ad.a("Display entity", arg_0 -> ((Logger)p).error(arg_0))).ifPresent($$0 -> this.a((axd)$$0.getFirst()));
        } else {
            this.a((axd)null);
        }
    }

    private void a(j $$0) {
        this.ao.a(t, $$0.d());
        this.ao.a(v, $$0.e());
        this.ao.a(u, $$0.f());
        this.ao.a(aD, $$0.g());
    }

    @Override
    protected void b(ub $$0) {
        j.b.encodeStart((DynamicOps)up.a, (Object)bsq.a(this.ao)).ifSuccess($$1 -> $$0.a(f, (uy)$$1));
        a.e.encodeStart((DynamicOps)up.a, (Object)this.w()).ifSuccess($$1 -> $$0.a(g, (uy)$$1));
        $$0.a(d, this.s());
        $$0.a(c, this.v());
        $$0.a(i, this.z());
        $$0.a(j, this.A());
        $$0.a(k, this.B());
        $$0.a(l, this.C());
        $$0.a(m, this.E());
        $$0.a(n, this.D());
        axd $$12 = this.x();
        if ($$12 != null) {
            axd.b.encodeStart((DynamicOps)up.a, (Object)$$12).ifSuccess($$1 -> $$0.a(h, (uy)$$1));
        }
    }

    @Override
    public void a(double $$0, double $$1, double $$2, float $$3, float $$4, int $$5) {
        int $$6 = this.v();
        this.aX = new j($$6, $$0, $$1, $$2, $$3, $$4);
    }

    @Override
    public double c_() {
        return this.aX != null ? this.aX.b : this.dt();
    }

    @Override
    public double d_() {
        return this.aX != null ? this.aX.c : this.dv();
    }

    @Override
    public double P_() {
        return this.aX != null ? this.aX.d : this.dz();
    }

    @Override
    public float Q_() {
        return this.aX != null ? (float)this.aX.f : this.dG();
    }

    @Override
    public float e_() {
        return this.aX != null ? (float)this.aX.e : this.dE();
    }

    @Override
    public ewx h_() {
        return this.aT;
    }

    @Override
    public epj j_() {
        return epj.d;
    }

    @Override
    public boolean r_() {
        return true;
    }

    @Nullable
    public k p() {
        return this.aW;
    }

    private void b(int $$0) {
        this.ao.a(r, $$0);
    }

    private int s() {
        return this.ao.a(r);
    }

    private void c(int $$0) {
        this.ao.a(q, $$0, true);
    }

    private int t() {
        return this.ao.a(q);
    }

    private void d(int $$0) {
        this.ao.a(s, $$0);
    }

    private int v() {
        return this.ao.a(s);
    }

    private void a(a $$0) {
        this.ao.a(aE, $$0.a());
    }

    private a w() {
        return a.f.apply(this.ao.a(aE).byteValue());
    }

    private void a(@Nullable axd $$0) {
        this.ao.a(aF, $$0 != null ? $$0.a() : -1);
    }

    @Nullable
    private axd x() {
        int $$0 = this.ao.a(aF);
        return $$0 != -1 ? axd.a($$0) : null;
    }

    private int y() {
        return this.ao.a(aF);
    }

    private void b(float $$0) {
        this.ao.a(aG, Float.valueOf($$0));
    }

    private float z() {
        return this.ao.a(aG).floatValue();
    }

    private void c(float $$0) {
        this.ao.a(aH, Float.valueOf($$0));
    }

    private float A() {
        return this.ao.a(aH).floatValue();
    }

    private void v(float $$0) {
        this.ao.a(aI, Float.valueOf($$0));
    }

    private float B() {
        return this.ao.a(aI).floatValue();
    }

    private void w(float $$0) {
        this.ao.a(aJ, Float.valueOf($$0));
    }

    private float C() {
        return this.ao.a(aJ).floatValue();
    }

    private void x(float $$0) {
        this.ao.a(aK, Float.valueOf($$0));
    }

    private int D() {
        return this.ao.a(aL);
    }

    private void m(int $$0) {
        this.ao.a(aL, $$0);
    }

    public float a(float $$0) {
        float $$4;
        int $$1 = this.aR;
        if ($$1 <= 0) {
            return 1.0f;
        }
        float $$2 = (long)this.ai - this.aQ;
        float $$3 = $$2 + $$0;
        this.aS = $$4 = ayo.a(ayo.g($$3, 0.0f, $$1), 0.0f, 1.0f);
        return $$4;
    }

    private float E() {
        return this.ao.a(aK).floatValue();
    }

    @Override
    public void a_(double $$0, double $$1, double $$2) {
        super.a_($$0, $$1, $$2);
        this.F();
    }

    private void F() {
        float $$0 = this.C();
        float $$1 = this.E();
        if ($$0 == 0.0f || $$1 == 0.0f) {
            this.au = true;
        } else {
            this.au = false;
            float $$2 = $$0 / 2.0f;
            double $$3 = this.dt();
            double $$4 = this.dv();
            double $$5 = this.dz();
            this.aT = new ewx($$3 - (double)$$2, $$4, $$5 - (double)$$2, $$3 + (double)$$2, $$4 + (double)$$1, $$5 + (double)$$2);
        }
    }

    @Override
    public boolean a(double $$0) {
        return $$0 < ayo.k((double)this.z() * 64.0 * bsq.cD());
    }

    @Override
    public int q_() {
        int $$0 = this.D();
        return $$0 != -1 ? $$0 : super.q_();
    }

    private k H() {
        return new k(bsq$e.constant(bsq.a(this.ao)), this.w(), this.y(), bsq$d.constant(this.A()), bsq$d.constant(this.B()), this.D());
    }

    private k a(k $$0, float $$1) {
        j $$2 = $$0.a.get($$1);
        float $$3 = $$0.d.get($$1);
        float $$4 = $$0.e.get($$1);
        return new k(new m($$2, bsq.a(this.ao)), this.w(), this.y(), new h($$3, this.A()), new h($$4, this.B()), this.D());
    }

    public static final class k
    extends Record {
        final e<j> a;
        private final a b;
        private final int c;
        final d d;
        final d e;
        private final int f;

        public k(e<j> $$0, a $$1, int $$2, d $$3, d $$4, int $$5) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
            this.d = $$3;
            this.e = $$4;
            this.f = $$5;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{k.class, "transformation;billboardConstraints;brightnessOverride;shadowRadius;shadowStrength;glowColorOverride", "a", "b", "c", "d", "e", "f"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{k.class, "transformation;billboardConstraints;brightnessOverride;shadowRadius;shadowStrength;glowColorOverride", "a", "b", "c", "d", "e", "f"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{k.class, "transformation;billboardConstraints;brightnessOverride;shadowRadius;shadowStrength;glowColorOverride", "a", "b", "c", "d", "e", "f"}, this, $$0);
        }

        public e<j> a() {
            return this.a;
        }

        public a b() {
            return this.b;
        }

        public int c() {
            return this.c;
        }

        public d d() {
            return this.d;
        }

        public d e() {
            return this.e;
        }

        public int f() {
            return this.f;
        }
    }

    static class j {
        int a;
        final double b;
        final double c;
        final double d;
        final double e;
        final double f;

        j(int $$0, double $$1, double $$2, double $$3, double $$4, double $$5) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
            this.d = $$3;
            this.e = $$4;
            this.f = $$5;
        }

        void a(bsr $$0) {
            $$0.a_(this.b, this.c, this.d);
            $$0.a((float)this.e, (float)this.f);
        }

        void b(bsr $$0) {
            $$0.a(this.a, this.b, this.c, this.d, this.e, this.f);
        }
    }

    public static final class a
    extends Enum<a>
    implements azk {
        public static final /* enum */ a a = new a(0, "fixed");
        public static final /* enum */ a b = new a(1, "vertical");
        public static final /* enum */ a c = new a(2, "horizontal");
        public static final /* enum */ a d = new a(3, "center");
        public static final Codec<a> e;
        public static final IntFunction<a> f;
        private final byte g;
        private final String h;
        private static final /* synthetic */ a[] i;

        public static a[] values() {
            return (a[])i.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(byte $$0, String $$1) {
            this.h = $$1;
            this.g = $$0;
        }

        @Override
        public String c() {
            return this.h;
        }

        byte a() {
            return this.g;
        }

        private static /* synthetic */ a[] b() {
            return new a[]{a, b, c, d};
        }

        static {
            i = bsq$a.b();
            e = azk.a(a::values);
            f = axe.a(a::a, bsq$a.values(), axe.a.a);
        }
    }

    @FunctionalInterface
    public static interface e<T> {
        public static <T> e<T> constant(T $$0) {
            return $$1 -> $$0;
        }

        public T get(float var1);
    }

    @FunctionalInterface
    public static interface d {
        public static d constant(float $$0) {
            return $$1 -> $$0;
        }

        public float get(float var1);
    }

    record m(j a, j b) implements e<j>
    {
        public j a(float $$0) {
            if ((double)$$0 >= 1.0) {
                return this.b;
            }
            return this.a.a(this.b, $$0);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{m.class, "previous;current", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{m.class, "previous;current", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{m.class, "previous;current", "a", "b"}, this, $$0);
        }

        @Override
        public /* synthetic */ Object get(float f2) {
            return this.a(f2);
        }
    }

    record h(float a, float b) implements d
    {
        @Override
        public float get(float $$0) {
            return ayo.i($$0, this.a, this.b);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{h.class, "previous;current", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{h.class, "previous;current", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{h.class, "previous;current", "a", "b"}, this, $$0);
        }
    }

    record c(int a, int b) implements f
    {
        @Override
        public int get(float $$0) {
            return axy.b.a($$0, this.a, this.b);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "previous;current", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "previous;current", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "previous;current", "a", "b"}, this, $$0);
        }
    }

    record i(int a, int b) implements f
    {
        @Override
        public int get(float $$0) {
            return ayo.a($$0, this.a, this.b);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{i.class, "previous;current", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{i.class, "previous;current", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{i.class, "previous;current", "a", "b"}, this, $$0);
        }
    }

    @FunctionalInterface
    public static interface f {
        public static f constant(int $$0) {
            return $$1 -> $$0;
        }

        public int get(float var1);
    }

    public static class l
    extends bsq {
        public static final String p = "text";
        private static final String aD = "line_width";
        private static final String aE = "text_opacity";
        private static final String aF = "background";
        private static final String aG = "shadow";
        private static final String aH = "see_through";
        private static final String aI = "default_background";
        private static final String aJ = "alignment";
        public static final byte q = 1;
        public static final byte r = 2;
        public static final byte s = 4;
        public static final byte t = 8;
        public static final byte u = 16;
        private static final byte aK = -1;
        public static final int v = 0x40000000;
        private static final ajw<wz> aL = aka.a(l.class, ajy.f);
        private static final ajw<Integer> aM = aka.a(l.class, ajy.b);
        private static final ajw<Integer> aN = aka.a(l.class, ajy.b);
        private static final ajw<Byte> aO = aka.a(l.class, ajy.a);
        private static final ajw<Byte> aP = aka.a(l.class, ajy.a);
        private static final IntSet aQ = IntSet.of((int[])new int[]{aL.a(), aM.a(), aN.a(), aO.a(), aP.a()});
        @Nullable
        private b aR;
        @Nullable
        private e aS;

        public l(bsx<?> $$0, dcw $$1) {
            super($$0, $$1);
        }

        @Override
        protected void a(aka.a $$0) {
            super.a($$0);
            $$0.a(aL, wz.i());
            $$0.a(aM, 200);
            $$0.a(aN, 0x40000000);
            $$0.a(aO, (byte)-1);
            $$0.a(aP, (byte)0);
        }

        @Override
        public void a(ajw<?> $$0) {
            super.a($$0);
            if (aQ.contains($$0.a())) {
                this.o = true;
            }
        }

        private wz t() {
            return this.ao.a(aL);
        }

        private void c(wz $$0) {
            this.ao.a(aL, $$0);
        }

        @Override
        private int v() {
            return this.ao.a(aM);
        }

        @Override
        private void b(int $$0) {
            this.ao.a(aM, $$0);
        }

        private byte w() {
            return this.ao.a(aO);
        }

        private void c(byte $$0) {
            this.ao.a(aO, $$0);
        }

        private int x() {
            return this.ao.a(aN);
        }

        @Override
        private void c(int $$0) {
            this.ao.a(aN, $$0);
        }

        private byte y() {
            return this.ao.a(aP);
        }

        private void d(byte $$0) {
            this.ao.a(aP, $$0);
        }

        private static byte a(byte $$0, ub $$1, String $$2, byte $$3) {
            if ($$1.q($$2)) {
                return (byte)($$0 | $$3);
            }
            return $$0;
        }

        @Override
        protected void a(ub $$0) {
            super.a($$0);
            if ($$0.b(aD, 99)) {
                this.b($$0.h(aD));
            }
            if ($$0.b(aE, 99)) {
                this.c($$0.f(aE));
            }
            if ($$0.b(aF, 99)) {
                this.c($$0.h(aF));
            }
            byte $$1 = bsq$l.a((byte)0, $$0, aG, (byte)1);
            $$1 = bsq$l.a($$1, $$0, aH, (byte)2);
            $$1 = bsq$l.a($$1, $$0, aI, (byte)4);
            Optional<a> $$2 = a.d.decode((DynamicOps)up.a, (Object)$$0.c(aJ)).resultOrPartial(ad.a("Display entity", arg_0 -> ((Logger)p).error(arg_0))).map(Pair::getFirst);
            if ($$2.isPresent()) {
                $$1 = switch ($$2.get().ordinal()) {
                    default -> throw new MatchException(null, null);
                    case 0 -> $$1;
                    case 1 -> (byte)($$1 | 8);
                    case 2 -> (byte)($$1 | 0x10);
                };
            }
            this.d($$1);
            if ($$0.b(p, 8)) {
                String $$3 = $$0.l(p);
                try {
                    xn $$4 = wz.a.a($$3, (jo.a)this.dQ());
                    if ($$4 != null) {
                        et $$5 = this.dg().a(2);
                        xn $$6 = xc.a($$5, $$4, (bsr)this, 0);
                        this.c($$6);
                    } else {
                        this.c(wz.i());
                    }
                }
                catch (Exception $$7) {
                    p.warn("Failed to parse display entity text {}", (Object)$$3, (Object)$$7);
                }
            }
        }

        private static void b(byte $$0, ub $$1, String $$2, byte $$3) {
            $$1.a($$2, ($$0 & $$3) != 0);
        }

        @Override
        protected void b(ub $$0) {
            super.b($$0);
            $$0.a(p, wz.a.a(this.t(), (jo.a)this.dQ()));
            $$0.a(aD, this.v());
            $$0.a(aF, this.x());
            $$0.a(aE, this.w());
            byte $$12 = this.y();
            bsq$l.b($$12, $$0, aG, (byte)1);
            bsq$l.b($$12, $$0, aH, (byte)2);
            bsq$l.b($$12, $$0, aI, (byte)4);
            a.d.encodeStart((DynamicOps)up.a, (Object)bsq$l.a($$12)).ifSuccess($$1 -> $$0.a(aJ, (uy)$$1));
        }

        @Override
        protected void a(boolean $$0, float $$1) {
            this.aS = $$0 && this.aS != null ? this.a(this.aS, $$1) : this.z();
            this.aR = null;
        }

        @Nullable
        public e s() {
            return this.aS;
        }

        private e z() {
            return new e(this.t(), this.v(), bsq$f.constant(this.w()), bsq$f.constant(this.x()), this.y());
        }

        private e a(e $$0, float $$1) {
            int $$2 = $$0.d.get($$1);
            int $$3 = $$0.c.get($$1);
            return new e(this.t(), this.v(), new i($$3, this.w()), new bsq$c($$2, this.x()), this.y());
        }

        public b a(d $$0) {
            if (this.aR == null) {
                this.aR = this.aS != null ? $$0.split(this.aS.a(), this.aS.b()) : new b(List.of(), 0);
            }
            return this.aR;
        }

        public static a a(byte $$0) {
            if (($$0 & 8) != 0) {
                return a.b;
            }
            if (($$0 & 0x10) != 0) {
                return a.c;
            }
            return a.a;
        }

        public static final class a
        extends Enum<a>
        implements azk {
            public static final /* enum */ a a = new a("center");
            public static final /* enum */ a b = new a("left");
            public static final /* enum */ a c = new a("right");
            public static final Codec<a> d;
            private final String e;
            private static final /* synthetic */ a[] f;

            public static a[] values() {
                return (a[])f.clone();
            }

            public static a valueOf(String $$0) {
                return Enum.valueOf(a.class, $$0);
            }

            private a(String $$0) {
                this.e = $$0;
            }

            @Override
            public String c() {
                return this.e;
            }

            private static /* synthetic */ a[] a() {
                return new a[]{a, b, c};
            }

            static {
                f = bsq$l$a.a();
                d = azk.a(a::values);
            }
        }

        public static final class e
        extends Record {
            private final wz a;
            private final int b;
            final f c;
            final f d;
            private final byte e;

            public e(wz $$0, int $$1, f $$2, f $$3, byte $$4) {
                this.a = $$0;
                this.b = $$1;
                this.c = $$2;
                this.d = $$3;
                this.e = $$4;
            }

            @Override
            public final String toString() {
                return ObjectMethods.bootstrap("toString", new MethodHandle[]{e.class, "text;lineWidth;textOpacity;backgroundColor;flags", "a", "b", "c", "d", "e"}, this);
            }

            @Override
            public final int hashCode() {
                return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{e.class, "text;lineWidth;textOpacity;backgroundColor;flags", "a", "b", "c", "d", "e"}, this);
            }

            @Override
            public final boolean equals(Object $$0) {
                return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{e.class, "text;lineWidth;textOpacity;backgroundColor;flags", "a", "b", "c", "d", "e"}, this, $$0);
            }

            public wz a() {
                return this.a;
            }

            public int b() {
                return this.b;
            }

            public f c() {
                return this.c;
            }

            public f d() {
                return this.d;
            }

            public byte e() {
                return this.e;
            }
        }

        public record b(List<c> a, int b) {
            @Override
            public final String toString() {
                return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "lines;width", "a", "b"}, this);
            }

            @Override
            public final int hashCode() {
                return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "lines;width", "a", "b"}, this);
            }

            @Override
            public final boolean equals(Object $$0) {
                return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "lines;width", "a", "b"}, this, $$0);
            }
        }

        @FunctionalInterface
        public static interface d {
            public b split(wz var1, int var2);
        }

        public record c(aya a, int b) {
            @Override
            public final String toString() {
                return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "contents;width", "a", "b"}, this);
            }

            @Override
            public final int hashCode() {
                return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "contents;width", "a", "b"}, this);
            }

            @Override
            public final boolean equals(Object $$0) {
                return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "contents;width", "a", "b"}, this, $$0);
            }
        }
    }

    public static class b
    extends bsq {
        public static final String p = "block_state";
        private static final ajw<dtc> q = aka.a(b.class, ajy.i);
        @Nullable
        private a r;

        public b(bsx<?> $$0, dcw $$1) {
            super($$0, $$1);
        }

        @Override
        protected void a(aka.a $$0) {
            super.a($$0);
            $$0.a(q, dga.a.o());
        }

        @Override
        public void a(ajw<?> $$0) {
            super.a($$0);
            if ($$0.equals(q)) {
                this.o = true;
            }
        }

        private dtc t() {
            return this.ao.a(q);
        }

        private void c(dtc $$0) {
            this.ao.a(q, $$0);
        }

        @Override
        protected void a(ub $$0) {
            super.a($$0);
            this.c(uq.a(this.dO().a(lu.f), $$0.p(p)));
        }

        @Override
        protected void b(ub $$0) {
            super.b($$0);
            $$0.a(p, uq.a(this.t()));
        }

        @Nullable
        public a s() {
            return this.r;
        }

        @Override
        protected void a(boolean $$0, float $$1) {
            this.r = new a(this.t());
        }

        public record a(dtc a) {
            @Override
            public final String toString() {
                return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "blockState", "a"}, this);
            }

            @Override
            public final int hashCode() {
                return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "blockState", "a"}, this);
            }

            @Override
            public final boolean equals(Object $$0) {
                return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "blockState", "a"}, this, $$0);
            }
        }
    }

    public static class g
    extends bsq {
        private static final String p = "item";
        private static final String q = "item_display";
        private static final ajw<cuq> r = aka.a(g.class, ajy.h);
        private static final ajw<Byte> s = aka.a(g.class, ajy.a);
        private final bug t = bug.a(this::t, this::a);
        @Nullable
        private a u;

        public g(bsx<?> $$0, dcw $$1) {
            super($$0, $$1);
        }

        @Override
        protected void a(aka.a $$0) {
            super.a($$0);
            $$0.a(r, cuq.l);
            $$0.a(s, cun.a.a());
        }

        @Override
        public void a(ajw<?> $$0) {
            super.a($$0);
            if (r.equals($$0) || s.equals($$0)) {
                this.o = true;
            }
        }

        private cuq t() {
            return this.ao.a(r);
        }

        private void a(cuq $$0) {
            this.ao.a(r, $$0);
        }

        private void a(cun $$0) {
            this.ao.a(s, $$0.a());
        }

        private cun v() {
            return cun.k.apply(this.ao.a(s).byteValue());
        }

        @Override
        protected void a(ub $$02) {
            super.a($$02);
            if ($$02.e(p)) {
                this.a(cuq.a((jo.a)this.dQ(), (uy)$$02.p(p)).orElse(cuq.l));
            } else {
                this.a(cuq.l);
            }
            if ($$02.b(q, 8)) {
                cun.j.decode((DynamicOps)up.a, (Object)$$02.c(q)).resultOrPartial(ad.a("Display entity", arg_0 -> ((Logger)p).error(arg_0))).ifPresent($$0 -> this.a((cun)$$0.getFirst()));
            }
        }

        @Override
        protected void b(ub $$0) {
            super.b($$0);
            if (!this.t().e()) {
                $$0.a(p, this.t().a(this.dQ()));
            }
            cun.j.encodeStart((DynamicOps)up.a, (Object)this.v()).ifSuccess($$1 -> $$0.a(q, (uy)$$1));
        }

        @Override
        public bug a_(int $$0) {
            if ($$0 == 0) {
                return this.t;
            }
            return bug.a;
        }

        @Nullable
        public a s() {
            return this.u;
        }

        @Override
        protected void a(boolean $$0, float $$1) {
            cuq $$2 = this.t();
            $$2.a(this);
            this.u = new a($$2, this.v());
        }

        public record a(cuq a, cun b) {
            @Override
            public final String toString() {
                return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "itemStack;itemTransform", "a", "b"}, this);
            }

            @Override
            public final int hashCode() {
                return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "itemStack;itemTransform", "a", "b"}, this);
            }

            @Override
            public final boolean equals(Object $$0) {
                return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "itemStack;itemTransform", "a", "b"}, this, $$0);
            }
        }
    }
}

