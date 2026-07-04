/*
 * Decompiled with CFR 0.152.
 */
public final class dud
extends Enum<dud>
implements azk {
    public static final /* enum */ dud a = new dud("harp", avp.rY, dud$a.a);
    public static final /* enum */ dud b = new dud("basedrum", avp.rS, dud$a.a);
    public static final /* enum */ dud c = new dud("snare", avp.sb, dud$a.a);
    public static final /* enum */ dud d = new dud("hat", avp.rZ, dud$a.a);
    public static final /* enum */ dud e = new dud("bass", avp.rT, dud$a.a);
    public static final /* enum */ dud f = new dud("flute", avp.rW, dud$a.a);
    public static final /* enum */ dud g = new dud("bell", avp.rU, dud$a.a);
    public static final /* enum */ dud h = new dud("guitar", avp.rX, dud$a.a);
    public static final /* enum */ dud i = new dud("chime", avp.rV, dud$a.a);
    public static final /* enum */ dud j = new dud("xylophone", avp.sc, dud$a.a);
    public static final /* enum */ dud k = new dud("iron_xylophone", avp.sd, dud$a.a);
    public static final /* enum */ dud l = new dud("cow_bell", avp.se, dud$a.a);
    public static final /* enum */ dud m = new dud("didgeridoo", avp.sf, dud$a.a);
    public static final /* enum */ dud n = new dud("bit", avp.sg, dud$a.a);
    public static final /* enum */ dud o = new dud("banjo", avp.sh, dud$a.a);
    public static final /* enum */ dud p = new dud("pling", avp.sa, dud$a.a);
    public static final /* enum */ dud q = new dud("zombie", avp.si, dud$a.b);
    public static final /* enum */ dud r = new dud("skeleton", avp.sj, dud$a.b);
    public static final /* enum */ dud s = new dud("creeper", avp.sk, dud$a.b);
    public static final /* enum */ dud t = new dud("dragon", avp.sl, dud$a.b);
    public static final /* enum */ dud u = new dud("wither_skeleton", avp.sm, dud$a.b);
    public static final /* enum */ dud v = new dud("piglin", avp.sn, dud$a.b);
    public static final /* enum */ dud w = new dud("custom_head", avp.Ar, dud$a.c);
    private final String x;
    private final jm<avo> y;
    private final a z;
    private static final /* synthetic */ dud[] A;

    public static dud[] values() {
        return (dud[])A.clone();
    }

    public static dud valueOf(String $$0) {
        return Enum.valueOf(dud.class, $$0);
    }

    private dud(String $$0, jm<avo> $$1, a $$2) {
        this.x = $$0;
        this.y = $$1;
        this.z = $$2;
    }

    @Override
    public String c() {
        return this.x;
    }

    public jm<avo> a() {
        return this.y;
    }

    public boolean b() {
        return this.z == dud$a.a;
    }

    public boolean d() {
        return this.z == dud$a.c;
    }

    public boolean e() {
        return this.z != dud$a.a;
    }

    private static /* synthetic */ dud[] f() {
        return new dud[]{a, b, c, d, e, f, g, h, i, j, k, l, m, n, o, p, q, r, s, t, u, v, w};
    }

    static {
        A = dud.f();
    }

    static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a();
        public static final /* enum */ a b = new a();
        public static final /* enum */ a c = new a();
        private static final /* synthetic */ a[] d;

        public static a[] values() {
            return (a[])d.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b, c};
        }

        static {
            d = dud$a.a();
        }
    }
}

