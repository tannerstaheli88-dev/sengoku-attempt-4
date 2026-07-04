/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.Dynamic
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  org.slf4j.Logger
 */
import com.google.common.collect.Lists;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.ArrayList;
import org.slf4j.Logger;

public class emf
extends ekb {
    private static final Logger h = LogUtils.getLogger();
    private static final float i = 0.3f;
    private static final float j = 0.07f;
    private static final float k = 0.2f;
    private final b l;
    private final a m;

    public emf(enu $$0, jd $$1, b $$2, a $$3, akr $$4, ent $$5, dmm $$6, dkv $$7, jd $$8) {
        super(eki.J, 0, $$0, $$4, $$4.toString(), emf.a($$7, $$6, $$2, $$8, $$3), $$1);
        this.l = $$2;
        this.m = $$3;
    }

    public emf(enu $$0, ub $$1) {
        super(eki.J, $$1, $$0, $$2 -> emf.a($$0, $$1, $$2));
        this.l = emf$b.a($$1.l("VerticalPlacement"));
        this.m = (a)emf$a.a.parse(new Dynamic((DynamicOps)up.a, (Object)$$1.c("Properties"))).getPartialOrThrow();
    }

    @Override
    protected void a(ekh $$0, ub $$12) {
        super.a($$0, $$12);
        $$12.a("Rotation", this.c.d().name());
        $$12.a("Mirror", this.c.c().name());
        $$12.a("VerticalPlacement", this.l.a());
        emf$a.a.encodeStart((DynamicOps)up.a, (Object)this.m).resultOrPartial(arg_0 -> ((Logger)h).error(arg_0)).ifPresent($$1 -> $$12.a("Properties", (uy)$$1));
    }

    private static enp a(enu $$0, ub $$1, akr $$2) {
        ent $$3 = $$0.a($$2);
        jd $$4 = new jd($$3.a().u() / 2, 0, $$3.a().w() / 2);
        return emf.a(dkv.valueOf($$1.l("Mirror")), dmm.valueOf($$1.l("Rotation")), emf$b.a($$1.l("VerticalPlacement")), $$4, (a)emf$a.a.parse(new Dynamic((DynamicOps)up.a, (Object)$$1.c("Properties"))).getPartialOrThrow());
    }

    private static enp a(dkv $$0, dmm $$1, b $$2, jd $$3, a $$4) {
        emu $$5 = $$4.d ? emu.b : emu.d;
        ArrayList $$6 = Lists.newArrayList();
        $$6.add(emf.a(dga.ch, 0.3f, dga.a));
        $$6.add(emf.a($$2, $$4));
        if (!$$4.b) {
            $$6.add(emf.a(dga.dV, 0.07f, dga.kJ));
        }
        enp $$7 = new enp().a($$1).a($$0).a($$3).a($$5).a(new enm($$6)).a(new emt($$4.c)).a(new enj(awe.bP)).a(new enb());
        if ($$4.g) {
            $$7.a(ems.b);
        }
        return $$7;
    }

    private static eni a(b $$0, a $$1) {
        if ($$0 == emf$b.c) {
            return emf.a(dga.H, dga.kJ);
        }
        if ($$1.b) {
            return emf.a(dga.H, dga.dV);
        }
        return emf.a(dga.H, 0.2f, dga.kJ);
    }

    @Override
    public void a(dds $$0, ddq $$1, duz $$22, ayw $$3, ejj $$4, dcd $$5, jd $$6) {
        ejj $$7 = this.b.b(this.c, this.d);
        if (!$$4.b($$7.g())) {
            return;
        }
        $$4.b($$7);
        super.a($$0, $$1, $$22, $$3, $$4, $$5, $$6);
        this.b($$3, $$0);
        this.a($$3, $$0);
        if (this.m.f || this.m.e) {
            jd.a(this.f()).forEach($$2 -> {
                if (this.m.f) {
                    this.a($$3, (dcx)$$0, (jd)$$2);
                }
                if (this.m.e) {
                    this.b($$3, $$0, (jd)$$2);
                }
            });
        }
    }

    @Override
    protected void a(String $$0, jd $$1, ddl $$2, ayw $$3, ejj $$4) {
    }

    private void a(ayw $$0, dcx $$1, jd $$2) {
        dtc $$3 = $$1.a_($$2);
        if ($$3.i() || $$3.a(dga.ff)) {
            return;
        }
        ji $$4 = emf.a($$0);
        jd $$5 = $$2.a($$4);
        dtc $$6 = $$1.a_($$5);
        if (!$$6.i()) {
            return;
        }
        if (!dfy.a($$3.k($$1, $$2), $$4)) {
            return;
        }
        dtt $$7 = dov.a($$4.g());
        $$1.a($$5, (dtc)dga.ff.o().a($$7, true), 3);
    }

    private void b(ayw $$0, dcx $$1, jd $$2) {
        if ($$0.i() < 0.5f && $$1.a_($$2).a(dga.dV) && $$1.a_($$2.d()).i()) {
            $$1.a($$2.d(), (dtc)dga.aH.o().a(dki.e, true), 3);
        }
    }

    private void a(ayw $$0, dcx $$1) {
        for (int $$2 = this.f.h() + 1; $$2 < this.f.k(); ++$$2) {
            for (int $$3 = this.f.j() + 1; $$3 < this.f.m(); ++$$3) {
                jd $$4 = new jd($$2, this.f.i(), $$3);
                if (!$$1.a_($$4).a(dga.dV)) continue;
                this.c($$0, $$1, $$4.e());
            }
        }
    }

    private void c(ayw $$0, dcx $$1, jd $$2) {
        jd.a $$3 = $$2.k();
        this.d($$0, $$1, $$3);
        for (int $$4 = 8; $$4 > 0 && $$0.i() < 0.5f; --$$4) {
            $$3.c(ji.a);
            this.d($$0, $$1, $$3);
        }
    }

    private void b(ayw $$0, dcx $$1) {
        boolean $$2 = this.l == emf$b.a || this.l == emf$b.c;
        jd $$3 = this.f.g();
        int $$4 = $$3.u();
        int $$5 = $$3.w();
        float[] $$6 = new float[]{1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.9f, 0.9f, 0.8f, 0.7f, 0.6f, 0.4f, 0.2f};
        int $$7 = $$6.length;
        int $$8 = (this.f.d() + this.f.f()) / 2;
        int $$9 = $$0.a(Math.max(1, 8 - $$8 / 2));
        int $$10 = 3;
        jd.a $$11 = jd.c.k();
        for (int $$12 = $$4 - $$7; $$12 <= $$4 + $$7; ++$$12) {
            for (int $$13 = $$5 - $$7; $$13 <= $$5 + $$7; ++$$13) {
                int $$14 = Math.abs($$12 - $$4) + Math.abs($$13 - $$5);
                int $$15 = Math.max(0, $$14 + $$9);
                if ($$15 >= $$7) continue;
                float $$16 = $$6[$$15];
                if (!($$0.j() < (double)$$16)) continue;
                int $$17 = emf.a($$1, $$12, $$13, this.l);
                int $$18 = $$2 ? $$17 : Math.min(this.f.i(), $$17);
                $$11.d($$12, $$18, $$13);
                if (Math.abs($$18 - this.f.i()) > 3 || !this.a($$1, $$11)) continue;
                this.d($$0, $$1, $$11);
                if (this.m.e) {
                    this.b($$0, $$1, $$11);
                }
                this.c($$0, $$1, $$11.e());
            }
        }
    }

    private boolean a(dcx $$0, jd $$1) {
        dtc $$2 = $$0.a_($$1);
        return !$$2.a(dga.a) && !$$2.a(dga.co) && !$$2.a(awe.bP) && (this.l == emf$b.f || !$$2.a(dga.H));
    }

    private void d(ayw $$0, dcx $$1, jd $$2) {
        if (!this.m.b && $$0.i() < 0.07f) {
            $$1.a($$2, dga.kJ.o(), 3);
        } else {
            $$1.a($$2, dga.dV.o(), 3);
        }
    }

    private static int a(dcx $$0, int $$1, int $$2, b $$3) {
        return $$0.a(emf.a($$3), $$1, $$2) - 1;
    }

    public static dyy.a a(b $$0) {
        return $$0 == emf$b.c ? dyy.a.c : dyy.a.a;
    }

    private static eni a(dfy $$0, float $$1, dfy $$2) {
        return new eni(new enk($$0, $$1), emq.b, $$2.o());
    }

    private static eni a(dfy $$0, dfy $$1) {
        return new eni(new emv($$0), emq.b, $$1.o());
    }

    public static final class b
    extends Enum<b>
    implements azk {
        public static final /* enum */ b a = new b("on_land_surface");
        public static final /* enum */ b b = new b("partly_buried");
        public static final /* enum */ b c = new b("on_ocean_floor");
        public static final /* enum */ b d = new b("in_mountain");
        public static final /* enum */ b e = new b("underground");
        public static final /* enum */ b f = new b("in_nether");
        public static final azk.a<b> g;
        private final String h;
        private static final /* synthetic */ b[] i;

        public static b[] values() {
            return (b[])i.clone();
        }

        public static b valueOf(String $$0) {
            return Enum.valueOf(b.class, $$0);
        }

        private b(String $$0) {
            this.h = $$0;
        }

        public String a() {
            return this.h;
        }

        public static b a(String $$0) {
            return g.a($$0);
        }

        @Override
        public String c() {
            return this.h;
        }

        private static /* synthetic */ b[] b() {
            return new b[]{a, b, c, d, e, f};
        }

        static {
            i = emf$b.b();
            g = azk.a(b::values);
        }
    }

    public static class a {
        public static final Codec<a> a = RecordCodecBuilder.create($$02 -> $$02.group((App)Codec.BOOL.fieldOf("cold").forGetter($$0 -> $$0.b), (App)Codec.FLOAT.fieldOf("mossiness").forGetter($$0 -> Float.valueOf($$0.c)), (App)Codec.BOOL.fieldOf("air_pocket").forGetter($$0 -> $$0.d), (App)Codec.BOOL.fieldOf("overgrown").forGetter($$0 -> $$0.e), (App)Codec.BOOL.fieldOf("vines").forGetter($$0 -> $$0.f), (App)Codec.BOOL.fieldOf("replace_with_blackstone").forGetter($$0 -> $$0.g)).apply((Applicative)$$02, a::new));
        public boolean b;
        public float c;
        public boolean d;
        public boolean e;
        public boolean f;
        public boolean g;

        public a() {
        }

        public a(boolean $$0, float $$1, boolean $$2, boolean $$3, boolean $$4, boolean $$5) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
            this.e = $$3;
            this.f = $$4;
            this.g = $$5;
        }
    }
}

