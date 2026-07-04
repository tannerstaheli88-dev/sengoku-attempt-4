/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.serialization.Codec
 *  it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap
 *  it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap
 */
import com.mojang.serialization.Codec;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Map;
import java.util.function.Predicate;

public interface kj {
    public static final Map<String, a> a = new Object2ObjectArrayMap();
    public static final Codec<a> b = Codec.stringResolver(a::a, a::get);
    public static final a c = kj.a("empty");
    public static final a d = kj.a("water");
    public static final a e = kj.a("lava");
    public static final a f = kj.a("powder_snow");
    public static final kj g = ($$0, $$1, $$2, $$3, $$4, $$5) -> kj.a($$1, $$2, $$3, $$4, $$5, (dtc)dga.fu.o().a(dkh.g, 3), avp.dc);
    public static final kj h = ($$0, $$1, $$2, $$3, $$4, $$5) -> kj.a($$1, $$2, $$3, $$4, $$5, dga.fv.o(), avp.df);
    public static final kj i = ($$0, $$1, $$2, $$3, $$4, $$5) -> kj.a($$1, $$2, $$3, $$4, $$5, (dtc)dga.fw.o().a(dkh.g, 3), avp.dg);
    public static final kj j = ($$0, $$1, $$2, $$3, $$4, $$5) -> {
        dfy $$6 = dfy.a($$5.g());
        if (!($$6 instanceof dmy)) {
            return bqt.d;
        }
        if (!$$1.B) {
            cuq $$7 = $$5.a(dga.kP, 1);
            $$3.a($$4, cus.a($$5, $$3, $$7, false));
            $$3.a(avz.Z);
            dkh.d($$0, $$1, $$2);
        }
        return bqt.a($$1.B);
    };
    public static final kj k = ($$0, $$1, $$2, $$3, $$4, $$5) -> {
        dpy $$6 = $$5.a(kq.Y, dpy.a);
        if ($$6.b().isEmpty()) {
            return bqt.d;
        }
        if (!$$1.B) {
            cuq $$7 = $$5.c(1);
            $$7.b(kq.Y, $$6.a());
            $$3.a($$4, cus.a($$5, $$3, $$7, false));
            $$3.a(avz.Y);
            dkh.d($$0, $$1, $$2);
        }
        return bqt.a($$1.B);
    };
    public static final kj l = ($$0, $$1, $$2, $$3, $$4, $$5) -> {
        if (!$$5.a(awn.bx)) {
            return bqt.d;
        }
        if (!$$5.b(kq.z)) {
            return bqt.d;
        }
        if (!$$1.B) {
            $$5.c(kq.z);
            $$3.a(avz.X);
            dkh.d($$0, $$1, $$2);
        }
        return bqt.a($$1.B);
    };

    public static a a(String $$02) {
        Object2ObjectOpenHashMap $$12 = new Object2ObjectOpenHashMap();
        $$12.defaultReturnValue(($$0, $$1, $$2, $$3, $$4, $$5) -> bqt.d);
        a $$22 = new a($$02, (Map<cul, kj>)$$12);
        a.put($$02, $$22);
        return $$22;
    }

    public bqt interact(dtc var1, dcw var2, jd var3, cmx var4, bqq var5, cuq var6);

    public static void a() {
        Map<cul, kj> $$03 = c.b();
        kj.a($$03);
        $$03.put(cut.sk, ($$0, $$1, $$2, $$3, $$4, $$5) -> {
            cwu $$6 = $$5.a(kq.G);
            if ($$6 == null || !$$6.a(cwv.a)) {
                return bqt.d;
            }
            if (!$$1.B) {
                cul $$7 = $$5.g();
                $$3.a($$4, cus.a($$5, $$3, new cuq(cut.sl)));
                $$3.a(avz.W);
                $$3.b(avz.c.b($$7));
                $$1.b($$2, dga.fu.o());
                $$1.a(null, $$2, avp.cB, avq.e, 1.0f, 1.0f);
                $$1.a(null, dxz.z, $$2);
            }
            return bqt.a($$1.B);
        });
        Map<cul, kj> $$12 = d.b();
        kj.a($$12);
        $$12.put(cut.qy, ($$02, $$1, $$2, $$3, $$4, $$5) -> kj.a($$02, $$1, $$2, $$3, $$4, $$5, new cuq(cut.qz), $$0 -> $$0.c(dkh.g) == 3, avp.di));
        $$12.put(cut.sl, ($$0, $$1, $$2, $$3, $$4, $$5) -> {
            if (!$$1.B) {
                cul $$6 = $$5.g();
                $$3.a($$4, cus.a($$5, $$3, cwu.a(cut.sk, cwv.a)));
                $$3.a(avz.W);
                $$3.b(avz.c.b($$6));
                dkh.d($$0, $$1, $$2);
                $$1.a(null, $$2, avp.cC, avq.e, 1.0f, 1.0f);
                $$1.a(null, dxz.y, $$2);
            }
            return bqt.a($$1.B);
        });
        $$12.put(cut.sk, ($$0, $$1, $$2, $$3, $$4, $$5) -> {
            if ($$0.c(dkh.g) == 3) {
                return bqt.d;
            }
            cwu $$6 = $$5.a(kq.G);
            if ($$6 == null || !$$6.a(cwv.a)) {
                return bqt.d;
            }
            if (!$$1.B) {
                $$3.a($$4, cus.a($$5, $$3, new cuq(cut.sl)));
                $$3.a(avz.W);
                $$3.b(avz.c.b($$5.g()));
                $$1.b($$2, (dtc)$$0.a(dkh.g));
                $$1.a(null, $$2, avp.cB, avq.e, 1.0f, 1.0f);
                $$1.a(null, dxz.z, $$2);
            }
            return bqt.a($$1.B);
        });
        $$12.put(cut.pB, l);
        $$12.put(cut.pA, l);
        $$12.put(cut.pz, l);
        $$12.put(cut.py, l);
        $$12.put(cut.uJ, l);
        $$12.put(cut.or, l);
        $$12.put(cut.uP, k);
        $$12.put(cut.uW, k);
        $$12.put(cut.ve, k);
        $$12.put(cut.va, k);
        $$12.put(cut.vb, k);
        $$12.put(cut.uY, k);
        $$12.put(cut.vc, k);
        $$12.put(cut.uS, k);
        $$12.put(cut.uX, k);
        $$12.put(cut.uU, k);
        $$12.put(cut.uR, k);
        $$12.put(cut.uQ, k);
        $$12.put(cut.uV, k);
        $$12.put(cut.uZ, k);
        $$12.put(cut.vd, k);
        $$12.put(cut.uT, k);
        $$12.put(cut.jd, j);
        $$12.put(cut.jk, j);
        $$12.put(cut.js, j);
        $$12.put(cut.jo, j);
        $$12.put(cut.jp, j);
        $$12.put(cut.jm, j);
        $$12.put(cut.jq, j);
        $$12.put(cut.jg, j);
        $$12.put(cut.jl, j);
        $$12.put(cut.ji, j);
        $$12.put(cut.jf, j);
        $$12.put(cut.je, j);
        $$12.put(cut.jj, j);
        $$12.put(cut.jn, j);
        $$12.put(cut.jr, j);
        $$12.put(cut.jh, j);
        Map<cul, kj> $$22 = e.b();
        $$22.put(cut.qy, ($$02, $$1, $$2, $$3, $$4, $$5) -> kj.a($$02, $$1, $$2, $$3, $$4, $$5, new cuq(cut.qA), $$0 -> true, avp.dl));
        kj.a($$22);
        Map<cul, kj> $$32 = f.b();
        $$32.put(cut.qy, ($$02, $$1, $$2, $$3, $$4, $$5) -> kj.a($$02, $$1, $$2, $$3, $$4, $$5, new cuq(cut.qB), $$0 -> $$0.c(dkh.g) == 3, avp.dm));
        kj.a($$32);
    }

    public static void a(Map<cul, kj> $$0) {
        $$0.put(cut.qA, h);
        $$0.put(cut.qz, g);
        $$0.put(cut.qB, i);
    }

    public static bqt a(dtc $$0, dcw $$1, jd $$2, cmx $$3, bqq $$4, cuq $$5, cuq $$6, Predicate<dtc> $$7, avo $$8) {
        if (!$$7.test($$0)) {
            return bqt.d;
        }
        if (!$$1.B) {
            cul $$9 = $$5.g();
            $$3.a($$4, cus.a($$5, $$3, $$6));
            $$3.a(avz.W);
            $$3.b(avz.c.b($$9));
            $$1.b($$2, dga.ft.o());
            $$1.a(null, $$2, $$8, avq.e, 1.0f, 1.0f);
            $$1.a(null, dxz.y, $$2);
        }
        return bqt.a($$1.B);
    }

    public static bqt a(dcw $$0, jd $$1, cmx $$2, bqq $$3, cuq $$4, dtc $$5, avo $$6) {
        if (!$$0.B) {
            cul $$7 = $$4.g();
            $$2.a($$3, cus.a($$4, $$2, new cuq(cut.qy)));
            $$2.a(avz.V);
            $$2.b(avz.c.b($$7));
            $$0.b($$1, $$5);
            $$0.a(null, $$1, $$6, avq.e, 1.0f, 1.0f);
            $$0.a(null, dxz.z, $$1);
        }
        return bqt.a($$0.B);
    }

    public record a(String a, Map<cul, kj> b) {
        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "name;map", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "name;map", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "name;map", "a", "b"}, this, $$0);
        }
    }
}

