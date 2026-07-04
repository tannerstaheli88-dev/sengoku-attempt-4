/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  javax.annotation.Nullable
 */
import com.mojang.serialization.Codec;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.function.IntFunction;
import javax.annotation.Nullable;

public class cge
extends cfd
implements buo<b> {
    public static final String b = "BucketVariantTag";
    private static final ajw<Integer> d = aka.a(cge.class, ajy.b);
    public static final List<d> c = List.of(new d(cge$b.h, cti.b, cti.h), new d(cge$b.g, cti.h, cti.h), new d(cge$b.g, cti.h, cti.l), new d(cge$b.l, cti.a, cti.h), new d(cge$b.b, cti.l, cti.h), new d(cge$b.a, cti.b, cti.a), new d(cge$b.f, cti.g, cti.d), new d(cge$b.j, cti.k, cti.e), new d(cge$b.l, cti.a, cti.o), new d(cge$b.f, cti.a, cti.e), new d(cge$b.i, cti.a, cti.h), new d(cge$b.l, cti.a, cti.b), new d(cge$b.d, cti.j, cti.g), new d(cge$b.e, cti.f, cti.d), new d(cge$b.k, cti.o, cti.a), new d(cge$b.c, cti.h, cti.o), new d(cge$b.j, cti.o, cti.a), new d(cge$b.g, cti.a, cti.e), new d(cge$b.a, cti.o, cti.a), new d(cge$b.b, cti.h, cti.a), new d(cge$b.d, cti.j, cti.e), new d(cge$b.g, cti.e, cti.e));
    private boolean e = true;

    public cge(bsx<? extends cge> $$0, dcw $$1) {
        super((bsx<? extends cfd>)$$0, $$1);
    }

    public static String c(int $$0) {
        return "entity.minecraft.tropical_fish.predefined." + $$0;
    }

    static int a(b $$0, cti $$1, cti $$2) {
        return $$0.b() & 0xFFFF | ($$1.a() & 0xFF) << 16 | ($$2.a() & 0xFF) << 24;
    }

    public static cti s(int $$0) {
        return cti.a($$0 >> 16 & 0xFF);
    }

    public static cti t(int $$0) {
        return cti.a($$0 >> 24 & 0xFF);
    }

    public static b u(int $$0) {
        return cge$b.a($$0 & 0xFFFF);
    }

    @Override
    protected void a(aka.a $$0) {
        super.a($$0);
        $$0.a(d, 0);
    }

    @Override
    public void b(ub $$0) {
        super.b($$0);
        $$0.a("Variant", this.gw());
    }

    @Override
    public void a(ub $$0) {
        super.a($$0);
        this.v($$0.h("Variant"));
    }

    private void v(int $$0) {
        this.ao.a(d, $$0);
    }

    @Override
    public boolean r(int $$0) {
        return !this.e;
    }

    private int gw() {
        return this.ao.a(d);
    }

    public cti gt() {
        return cge.s(this.gw());
    }

    public cti gu() {
        return cge.t(this.gw());
    }

    public b gv() {
        return cge.u(this.gw());
    }

    @Override
    public void a(b $$0) {
        int $$1 = this.gw();
        cti $$2 = cge.s($$1);
        cti $$3 = cge.t($$1);
        this.v(cge.a($$0, $$2, $$3));
    }

    @Override
    public void n(cuq $$02) {
        super.n($$02);
        cxh.a(kq.N, $$02, (ub $$0) -> $$0.a(b, this.gw()));
    }

    @Override
    public cuq b() {
        return new cuq(cut.qI);
    }

    @Override
    protected avo v() {
        return avp.zM;
    }

    @Override
    protected avo n_() {
        return avp.zN;
    }

    @Override
    protected avo d(brk $$0) {
        return avp.zP;
    }

    @Override
    protected avo gl() {
        return avp.zO;
    }

    @Override
    public void h(ub $$0) {
        super.h($$0);
        if ($$0.b(b, 3)) {
            this.v($$0.h(b));
        }
    }

    @Override
    @Nullable
    public buh a(ddl $$0, bqp $$1, btr $$2, @Nullable buh $$3) {
        d $$13;
        $$3 = super.a($$0, $$1, $$2, $$3);
        ayw $$4 = $$0.E_();
        if ($$3 instanceof c) {
            c $$5 = (c)$$3;
            d $$6 = $$5.b;
        } else if ((double)$$4.i() < 0.9) {
            d $$7 = ad.a(c, $$4);
            $$3 = new c(this, $$7);
        } else {
            this.e = false;
            b[] $$8 = cge$b.values();
            cti[] $$9 = cti.values();
            b $$10 = ad.a($$8, $$4);
            cti $$11 = ad.a($$9, $$4);
            cti $$12 = ad.a($$9, $$4);
            $$13 = new d($$10, $$11, $$12);
        }
        this.v($$13.a());
        return $$3;
    }

    public static boolean b(bsx<cge> $$0, dcx $$1, btr $$2, jd $$3, ayw $$4) {
        return $$1.b_($$3.e()).a(awk.a) && $$1.a_($$3.d()).a(dga.G) && ($$1.t($$3).a(awd.an) || cgg.c($$0, $$1, $$2, $$3, $$4));
    }

    @Override
    public /* synthetic */ Object d() {
        return this.gv();
    }

    public static final class b
    extends Enum<b>
    implements azk {
        public static final /* enum */ b a = new b("kob", cge$a.a, 0);
        public static final /* enum */ b b = new b("sunstreak", cge$a.a, 1);
        public static final /* enum */ b c = new b("snooper", cge$a.a, 2);
        public static final /* enum */ b d = new b("dasher", cge$a.a, 3);
        public static final /* enum */ b e = new b("brinely", cge$a.a, 4);
        public static final /* enum */ b f = new b("spotty", cge$a.a, 5);
        public static final /* enum */ b g = new b("flopper", cge$a.b, 0);
        public static final /* enum */ b h = new b("stripey", cge$a.b, 1);
        public static final /* enum */ b i = new b("glitter", cge$a.b, 2);
        public static final /* enum */ b j = new b("blockfish", cge$a.b, 3);
        public static final /* enum */ b k = new b("betty", cge$a.b, 4);
        public static final /* enum */ b l = new b("clayfish", cge$a.b, 5);
        public static final Codec<b> m;
        private static final IntFunction<b> n;
        private final String o;
        private final wz p;
        private final a q;
        private final int r;
        private static final /* synthetic */ b[] s;

        public static b[] values() {
            return (b[])s.clone();
        }

        public static b valueOf(String $$0) {
            return Enum.valueOf(b.class, $$0);
        }

        private b(String $$0, a $$1, int $$2) {
            this.o = $$0;
            this.q = $$1;
            this.r = $$1.c | $$2 << 8;
            this.p = wz.c("entity.minecraft.tropical_fish.type." + this.o);
        }

        public static b a(int $$0) {
            return n.apply($$0);
        }

        public a a() {
            return this.q;
        }

        public int b() {
            return this.r;
        }

        @Override
        public String c() {
            return this.o;
        }

        public wz d() {
            return this.p;
        }

        private static /* synthetic */ b[] e() {
            return new b[]{a, b, c, d, e, f, g, h, i, j, k, l};
        }

        static {
            s = cge$b.e();
            m = azk.a(b::values);
            n = axe.a(b::b, cge$b.values(), a);
        }
    }

    static class c
    extends cfd.a {
        final d b;

        c(cge $$0, d $$1) {
            super($$0);
            this.b = $$1;
        }
    }

    public record d(b b, cti c, cti d) {
        public static final Codec<d> a = Codec.INT.xmap(d::new, d::a);

        public d(int $$0) {
            this(cge.u($$0), cge.s($$0), cge.t($$0));
        }

        public int a() {
            return cge.a(this.b, this.c, this.d);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{d.class, "pattern;baseColor;patternColor", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{d.class, "pattern;baseColor;patternColor", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{d.class, "pattern;baseColor;patternColor", "b", "c", "d"}, this, $$0);
        }
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a(0);
        public static final /* enum */ a b = new a(1);
        final int c;
        private static final /* synthetic */ a[] d;

        public static a[] values() {
            return (a[])d.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private a(int $$0) {
            this.c = $$0;
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b};
        }

        static {
            d = cge$a.a();
        }
    }
}

