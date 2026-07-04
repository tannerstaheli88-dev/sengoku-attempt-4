/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 */
import com.google.common.collect.Lists;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3f;
import org.joml.Vector3fc;

public class ctc
extends cvn {
    private static final float k = 1.25f;
    public static final int a = 8;
    private boolean l = false;
    private boolean m = false;
    private static final float n = 0.2f;
    private static final float o = 0.5f;
    private static final float p = 3.15f;
    private static final float q = 1.6f;
    public static final float b = 1.6f;
    private static final a r = new a(Optional.of(avp.gq), Optional.of(avp.gp), Optional.of(avp.go));

    public ctc(cul.a $$0) {
        super($$0);
    }

    @Override
    public Predicate<cuq> d() {
        return j;
    }

    @Override
    public Predicate<cuq> b() {
        return c;
    }

    @Override
    public bqs<cuq> a(dcw $$0, cmx $$1, bqq $$2) {
        cuq $$3 = $$1.b($$2);
        cxg $$4 = $$3.a(kq.E);
        if ($$4 != null && !$$4.b()) {
            this.a($$0, $$1, $$2, $$3, ctc.a($$4), 1.0f, null);
            return bqs.b($$3);
        }
        if (!$$1.g($$3).e()) {
            this.l = false;
            this.m = false;
            $$1.c($$2);
            return bqs.b($$3);
        }
        return bqs.d($$3);
    }

    private static float a(cxg $$0) {
        if ($$0.a(cut.uu)) {
            return 1.6f;
        }
        return 3.15f;
    }

    @Override
    public void a(cuq $$0, dcw $$1, btn $$22, int $$3) {
        int $$4 = this.a($$0, $$22) - $$3;
        float $$5 = ctc.a($$4, $$0, $$22);
        if ($$5 >= 1.0f && !ctc.i($$0) && ctc.a($$22, $$0)) {
            a $$6 = this.k($$0);
            $$6.c().ifPresent($$2 -> $$1.a(null, $$22.dt(), $$22.dv(), $$22.dz(), (avo)$$2.a(), $$22.de(), 1.0f, 1.0f / ($$1.E_().i() * 0.5f + 1.0f) + 0.2f));
        }
    }

    private static boolean a(btn $$0, cuq $$1) {
        List<cuq> $$2 = ctc.a($$1, $$0.g($$1), $$0);
        if (!$$2.isEmpty()) {
            $$1.b(kq.E, cxg.a($$2));
            return true;
        }
        return false;
    }

    public static boolean i(cuq $$0) {
        cxg $$1 = $$0.a(kq.E, cxg.a);
        return !$$1.b();
    }

    @Override
    protected void a(btn $$0, cnp $$1, int $$2, float $$3, float $$4, float $$5, @Nullable btn $$6) {
        Vector3f $$15;
        if ($$6 != null) {
            double $$7 = $$6.dt() - $$0.dt();
            double $$8 = $$6.dz() - $$0.dz();
            double $$9 = Math.sqrt($$7 * $$7 + $$8 * $$8);
            double $$10 = $$6.e(0.3333333333333333) - $$1.dv() + $$9 * (double)0.2f;
            Vector3f $$11 = ctc.a($$0, new exc($$7, $$10, $$8), $$5);
        } else {
            exc $$12 = $$0.j(1.0f);
            Quaternionf $$13 = new Quaternionf().setAngleAxis((double)($$5 * ((float)Math.PI / 180)), $$12.c, $$12.d, $$12.e);
            exc $$14 = $$0.g(1.0f);
            $$15 = $$14.j().rotate((Quaternionfc)$$13);
        }
        $$1.c($$15.x(), $$15.y(), $$15.z(), $$3, $$4);
        float $$16 = ctc.a($$0.dR(), $$2);
        $$0.dO().a(null, $$0.dt(), $$0.dv(), $$0.dz(), avp.gu, $$0.de(), 1.0f, $$16);
    }

    private static Vector3f a(btn $$0, exc $$1, float $$2) {
        Vector3f $$3 = $$1.j().normalize();
        Vector3f $$4 = new Vector3f((Vector3fc)$$3).cross((Vector3fc)new Vector3f(0.0f, 1.0f, 0.0f));
        if ((double)$$4.lengthSquared() <= 1.0E-7) {
            exc $$5 = $$0.j(1.0f);
            $$4 = new Vector3f((Vector3fc)$$3).cross((Vector3fc)$$5.j());
        }
        Vector3f $$6 = new Vector3f((Vector3fc)$$3).rotateAxis(1.5707964f, $$4.x, $$4.y, $$4.z);
        return new Vector3f((Vector3fc)$$3).rotateAxis($$2 * ((float)Math.PI / 180), $$6.x, $$6.y, $$6.z);
    }

    @Override
    protected cnp a(dcw $$0, btn $$1, cuq $$2, cuq $$3, boolean $$4) {
        if ($$3.a(cut.uu)) {
            return new cnk($$0, $$3, $$1, $$1.dt(), $$1.dx() - (double)0.15f, $$1.dz(), true);
        }
        cnp $$5 = super.a($$0, $$1, $$2, $$3, $$4);
        if ($$5 instanceof cnd) {
            cnd $$6 = (cnd)$$5;
            $$6.b(avp.gn);
        }
        return $$5;
    }

    @Override
    protected int j(cuq $$0) {
        return $$0.a(cut.uu) ? 3 : 1;
    }

    /*
     * WARNING - void declaration
     */
    public void a(dcw $$0, btn $$1, bqq $$2, cuq $$3, float $$4, float $$5, @Nullable btn $$6) {
        void $$8;
        if (!($$0 instanceof aqu)) {
            return;
        }
        aqu $$7 = (aqu)$$0;
        cxg $$9 = $$3.b(kq.E, cxg.a);
        if ($$9 == null || $$9.b()) {
            return;
        }
        this.a((aqu)$$8, $$1, $$2, $$3, $$9.a(), $$4, $$5, $$1 instanceof cmx, $$6);
        if ($$1 instanceof aqv) {
            aqv $$10 = (aqv)$$1;
            an.G.a($$10, $$3);
            $$10.b(avz.c.b($$3.g()));
        }
    }

    private static float a(ayw $$0, int $$1) {
        if ($$1 == 0) {
            return 1.0f;
        }
        return ctc.a(($$1 & 1) == 1, $$0);
    }

    private static float a(boolean $$0, ayw $$1) {
        float $$2 = $$0 ? 0.63f : 0.43f;
        return 1.0f / ($$1.i() * 0.5f + 1.8f) + $$2;
    }

    @Override
    public void a(dcw $$0, btn $$1, cuq $$22, int $$3) {
        if (!$$0.B) {
            a $$4 = this.k($$22);
            float $$5 = (float)($$22.a($$1) - $$3) / (float)ctc.b($$22, $$1);
            if ($$5 < 0.2f) {
                this.l = false;
                this.m = false;
            }
            if ($$5 >= 0.2f && !this.l) {
                this.l = true;
                $$4.a().ifPresent($$2 -> $$0.a(null, $$1.dt(), $$1.dv(), $$1.dz(), (avo)$$2.a(), avq.h, 0.5f, 1.0f));
            }
            if ($$5 >= 0.5f && !this.m) {
                this.m = true;
                $$4.b().ifPresent($$2 -> $$0.a(null, $$1.dt(), $$1.dv(), $$1.dz(), (avo)$$2.a(), avq.h, 0.5f, 1.0f));
            }
        }
    }

    @Override
    public int a(cuq $$0, btn $$1) {
        return ctc.b($$0, $$1) + 3;
    }

    public static int b(cuq $$0, btn $$1) {
        float $$2 = dae.a($$0, $$1, 1.25f);
        return ayo.d($$2 * 20.0f);
    }

    @Override
    public cwo b(cuq $$0) {
        return cwo.g;
    }

    a k(cuq $$0) {
        return dae.b($$0, dad.B).orElse(r);
    }

    private static float a(int $$0, cuq $$1, btn $$2) {
        float $$3 = (float)$$0 / (float)ctc.b($$1, $$2);
        if ($$3 > 1.0f) {
            $$3 = 1.0f;
        }
        return $$3;
    }

    @Override
    public void a(cuq $$0, cul.b $$1, List<wz> $$2, cwm $$3) {
        cxg $$4 = $$0.a(kq.E);
        if ($$4 == null || $$4.b()) {
            return;
        }
        cuq $$5 = $$4.a().get(0);
        $$2.add(wz.c("item.minecraft.crossbow.projectile").b(wy.v).b($$5.F()));
        if ($$3.a() && $$5.a(cut.uu)) {
            ArrayList $$6 = Lists.newArrayList();
            cut.uu.a($$5, $$1, $$6, $$3);
            if (!$$6.isEmpty()) {
                for (int $$7 = 0; $$7 < $$6.size(); ++$$7) {
                    $$6.set($$7, wz.b("  ").b((wz)$$6.get($$7)).a(n.h));
                }
                $$2.addAll($$6);
            }
        }
    }

    @Override
    public boolean l(cuq $$0) {
        return $$0.a(this);
    }

    @Override
    public int c() {
        return 8;
    }

    public static final class a
    extends Record {
        private final Optional<jm<avo>> b;
        private final Optional<jm<avo>> c;
        private final Optional<jm<avo>> d;
        public static final Codec<a> a = RecordCodecBuilder.create($$0 -> $$0.group((App)avo.b.optionalFieldOf("start").forGetter(a::a), (App)avo.b.optionalFieldOf("mid").forGetter(a::b), (App)avo.b.optionalFieldOf("end").forGetter(a::c)).apply((Applicative)$$0, a::new));

        public a(Optional<jm<avo>> $$0, Optional<jm<avo>> $$1, Optional<jm<avo>> $$2) {
            this.b = $$0;
            this.c = $$1;
            this.d = $$2;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "start;mid;end", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "start;mid;end", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "start;mid;end", "b", "c", "d"}, this, $$0);
        }

        public Optional<jm<avo>> a() {
            return this.b;
        }

        public Optional<jm<avo>> b() {
            return this.c;
        }

        public Optional<jm<avo>> c() {
            return this.d;
        }
    }
}

