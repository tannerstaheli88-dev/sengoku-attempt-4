/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap
 */
import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Map;
import java.util.stream.Stream;

public final class dtr
extends Record {
    private final String r;
    private final boolean s;
    private final boolean t;
    private final boolean u;
    private final a v;
    private final dnm w;
    private final avo x;
    private final avo y;
    private final avo z;
    private final avo A;
    private final avo B;
    private final avo C;
    private final avo D;
    private final avo E;
    private static final Map<String, dtr> F = new Object2ObjectArrayMap();
    public static final Codec<dtr> a = Codec.stringResolver(dtr::b, F::get);
    public static final dtr b = dtr.a(new dtr("iron", false, false, false, dtr$a.a, dnm.g, avp.nm, avp.nn, avp.nu, avp.nv, avp.oI, avp.oJ, avp.ze, avp.zf));
    public static final dtr c = dtr.a(new dtr("copper", true, true, false, dtr$a.a, dnm.aj, avp.fN, avp.fO, avp.fU, avp.fV, avp.oI, avp.oJ, avp.ze, avp.zf));
    public static final dtr d = dtr.a(new dtr("gold", false, true, false, dtr$a.a, dnm.g, avp.nm, avp.nn, avp.nu, avp.nv, avp.oI, avp.oJ, avp.ze, avp.zf));
    public static final dtr e = dtr.a(new dtr("stone", true, true, false, dtr$a.b, dnm.f, avp.nm, avp.nn, avp.nu, avp.nv, avp.zj, avp.zk, avp.ze, avp.zf));
    public static final dtr f = dtr.a(new dtr("polished_blackstone", true, true, false, dtr$a.b, dnm.f, avp.nm, avp.nn, avp.nu, avp.nv, avp.zj, avp.zk, avp.ze, avp.zf));
    public static final dtr g = dtr.a(new dtr("oak"));
    public static final dtr h = dtr.a(new dtr("spruce"));
    public static final dtr i = dtr.a(new dtr("birch"));
    public static final dtr j = dtr.a(new dtr("acacia"));
    public static final dtr k = dtr.a(new dtr("cherry", true, true, true, dtr$a.a, dnm.aU, avp.eE, avp.eF, avp.eG, avp.eH, avp.eK, avp.eL, avp.eI, avp.eJ));
    public static final dtr l = dtr.a(new dtr("jungle"));
    public static final dtr m = dtr.a(new dtr("dark_oak"));
    public static final dtr n = dtr.a(new dtr("crimson", true, true, true, dtr$a.a, dnm.aT, avp.qO, avp.qP, avp.qQ, avp.qR, avp.qU, avp.qV, avp.qS, avp.qT));
    public static final dtr o = dtr.a(new dtr("warped", true, true, true, dtr$a.a, dnm.aT, avp.qO, avp.qP, avp.qQ, avp.qR, avp.qU, avp.qV, avp.qS, avp.qT));
    public static final dtr p = dtr.a(new dtr("mangrove"));
    public static final dtr q = dtr.a(new dtr("bamboo", true, true, true, dtr$a.a, dnm.aS, avp.bo, avp.bp, avp.bq, avp.br, avp.bu, avp.bv, avp.bs, avp.bt));

    public dtr(String $$0) {
        this($$0, true, true, true, dtr$a.a, dnm.b, avp.CV, avp.CW, avp.CX, avp.CY, avp.Db, avp.Dc, avp.CZ, avp.Da);
    }

    public dtr(String $$0, boolean $$1, boolean $$2, boolean $$3, a $$4, dnm $$5, avo $$6, avo $$7, avo $$8, avo $$9, avo $$10, avo $$11, avo $$12, avo $$13) {
        this.r = $$0;
        this.s = $$1;
        this.t = $$2;
        this.u = $$3;
        this.v = $$4;
        this.w = $$5;
        this.x = $$6;
        this.y = $$7;
        this.z = $$8;
        this.A = $$9;
        this.B = $$10;
        this.C = $$11;
        this.D = $$12;
        this.E = $$13;
    }

    private static dtr a(dtr $$0) {
        F.put($$0.r, $$0);
        return $$0;
    }

    public static Stream<dtr> a() {
        return F.values().stream();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dtr.class, "name;canOpenByHand;canOpenByWindCharge;canButtonBeActivatedByArrows;pressurePlateSensitivity;soundType;doorClose;doorOpen;trapdoorClose;trapdoorOpen;pressurePlateClickOff;pressurePlateClickOn;buttonClickOff;buttonClickOn", "r", "s", "t", "u", "v", "w", "x", "y", "z", "A", "B", "C", "D", "E"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dtr.class, "name;canOpenByHand;canOpenByWindCharge;canButtonBeActivatedByArrows;pressurePlateSensitivity;soundType;doorClose;doorOpen;trapdoorClose;trapdoorOpen;pressurePlateClickOff;pressurePlateClickOn;buttonClickOff;buttonClickOn", "r", "s", "t", "u", "v", "w", "x", "y", "z", "A", "B", "C", "D", "E"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dtr.class, "name;canOpenByHand;canOpenByWindCharge;canButtonBeActivatedByArrows;pressurePlateSensitivity;soundType;doorClose;doorOpen;trapdoorClose;trapdoorOpen;pressurePlateClickOff;pressurePlateClickOn;buttonClickOff;buttonClickOn", "r", "s", "t", "u", "v", "w", "x", "y", "z", "A", "B", "C", "D", "E"}, this, $$0);
    }

    public String b() {
        return this.r;
    }

    public boolean c() {
        return this.s;
    }

    public boolean d() {
        return this.t;
    }

    public boolean e() {
        return this.u;
    }

    public a f() {
        return this.v;
    }

    public dnm g() {
        return this.w;
    }

    public avo h() {
        return this.x;
    }

    public avo i() {
        return this.y;
    }

    public avo j() {
        return this.z;
    }

    public avo k() {
        return this.A;
    }

    public avo l() {
        return this.B;
    }

    public avo m() {
        return this.C;
    }

    public avo n() {
        return this.D;
    }

    public avo o() {
        return this.E;
    }

    public static final class a
    extends Enum<a> {
        public static final /* enum */ a a = new a();
        public static final /* enum */ a b = new a();
        private static final /* synthetic */ a[] c;

        public static a[] values() {
            return (a[])c.clone();
        }

        public static a valueOf(String $$0) {
            return Enum.valueOf(a.class, $$0);
        }

        private static /* synthetic */ a[] a() {
            return new a[]{a, b};
        }

        static {
            c = dtr$a.a();
        }
    }
}

