/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.datafixers.util.Pair
 *  it.unimi.dsi.fastutil.objects.Object2IntMap$Entry
 *  javax.annotation.Nullable
 *  org.apache.commons.lang3.mutable.MutableBoolean
 *  org.apache.commons.lang3.mutable.MutableFloat
 *  org.apache.commons.lang3.mutable.MutableObject
 */
import com.google.common.collect.Lists;
import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.apache.commons.lang3.mutable.MutableObject;

public class dae {
    public static int a(jm<dac> $$0, cuq $$1) {
        dai $$2 = $$1.a(kq.k, dai.a);
        return $$2.a($$0);
    }

    public static dai a(cuq $$0, Consumer<dai.a> $$1) {
        kp<dai> $$2 = dae.d($$0);
        dai $$3 = $$0.a($$2);
        if ($$3 == null) {
            return dai.a;
        }
        dai.a $$4 = new dai.a($$3);
        $$1.accept($$4);
        dai $$5 = $$4.b();
        $$0.b($$2, $$5);
        return $$5;
    }

    public static boolean a(cuq $$0) {
        return $$0.b(dae.d($$0));
    }

    public static void a(cuq $$0, dai $$1) {
        $$0.b(dae.d($$0), $$1);
    }

    public static dai b(cuq $$0) {
        return $$0.a(dae.d($$0), dai.a);
    }

    private static kp<dai> d(cuq $$0) {
        return $$0.a(cut.uw) ? kq.y : kq.k;
    }

    public static boolean c(cuq $$0) {
        return !$$0.a(kq.k, dai.a).d() || !$$0.a(kq.y, dai.a).d();
    }

    public static int a(aqu $$0, cuq $$1, int $$2) {
        MutableFloat $$32 = new MutableFloat((float)$$2);
        dae.a($$1, (jm<dac> $$3, int $$4) -> ((dac)$$3.a()).a($$0, $$4, $$1, $$32));
        return $$32.intValue();
    }

    public static int a(aqu $$0, cuq $$1, cuq $$2, int $$32) {
        MutableFloat $$42 = new MutableFloat((float)$$32);
        dae.a($$1, (jm<dac> $$3, int $$4) -> ((dac)$$3.a()).b($$0, $$4, $$2, $$42));
        return $$42.intValue();
    }

    public static int b(aqu $$0, cuq $$1, int $$2) {
        MutableFloat $$32 = new MutableFloat((float)$$2);
        dae.a($$1, (jm<dac> $$3, int $$4) -> ((dac)$$3.a()).d($$0, $$4, $$1, $$32));
        return $$32.intValue();
    }

    public static int a(aqu $$0, @Nullable bsr $$1, bsr $$2, int $$32) {
        if ($$1 instanceof btn) {
            btn $$42 = (btn)$$1;
            MutableFloat $$52 = new MutableFloat((float)$$32);
            dae.a($$42, (jm<dac> $$3, int $$4, dab $$5) -> ((dac)$$3.a()).a($$0, $$4, $$5.a(), $$2, $$52));
            return $$52.intValue();
        }
        return $$32;
    }

    private static void a(cuq $$0, b $$1) {
        dai $$2 = $$0.a(kq.k, dai.a);
        for (Object2IntMap.Entry<jm<dac>> $$3 : $$2.b()) {
            $$1.accept((jm)$$3.getKey(), $$3.getIntValue());
        }
    }

    private static void a(cuq $$0, bsy $$1, btn $$2, a $$3) {
        if ($$0.e()) {
            return;
        }
        dai $$4 = $$0.a(kq.k);
        if ($$4 == null || $$4.d()) {
            return;
        }
        dab $$5 = new dab($$0, $$1, $$2);
        for (Object2IntMap.Entry<jm<dac>> $$6 : $$4.b()) {
            jm $$7 = (jm)$$6.getKey();
            if (!((dac)$$7.a()).a($$1)) continue;
            $$3.accept($$7, $$6.getIntValue(), $$5);
        }
    }

    private static void a(btn $$0, a $$1) {
        for (bsy $$2 : bsy.values()) {
            dae.a($$0.a($$2), $$2, $$0, $$1);
        }
    }

    public static boolean a(aqu $$0, btn $$1, brk $$2) {
        MutableBoolean $$3 = new MutableBoolean();
        dae.a($$1, (jm<dac> $$4, int $$5, dab $$6) -> $$3.setValue($$3.isTrue() || ((dac)$$4.a()).a($$0, $$5, $$1, $$2)));
        return $$3.isTrue();
    }

    public static float b(aqu $$0, btn $$1, brk $$2) {
        MutableFloat $$3 = new MutableFloat(0.0f);
        dae.a($$1, (jm<dac> $$4, int $$5, dab $$6) -> ((dac)$$4.a()).a($$0, $$5, $$6.a(), (bsr)$$1, $$2, $$3));
        return $$3.floatValue();
    }

    public static float a(aqu $$0, cuq $$1, bsr $$2, brk $$3, float $$4) {
        MutableFloat $$52 = new MutableFloat($$4);
        dae.a($$1, (jm<dac> $$5, int $$6) -> ((dac)$$5.a()).b($$0, $$6, $$1, $$2, $$3, $$52));
        return $$52.floatValue();
    }

    public static float b(aqu $$0, cuq $$1, bsr $$2, brk $$3, float $$4) {
        MutableFloat $$52 = new MutableFloat($$4);
        dae.a($$1, (jm<dac> $$5, int $$6) -> ((dac)$$5.a()).c($$0, $$6, $$1, $$2, $$3, $$52));
        return $$52.floatValue();
    }

    public static float c(aqu $$0, cuq $$1, bsr $$2, brk $$3, float $$4) {
        MutableFloat $$52 = new MutableFloat($$4);
        dae.a($$1, (jm<dac> $$5, int $$6) -> ((dac)$$5.a()).e($$0, $$6, $$1, $$2, $$3, $$52));
        return $$52.floatValue();
    }

    public static float d(aqu $$0, cuq $$1, bsr $$2, brk $$3, float $$4) {
        MutableFloat $$52 = new MutableFloat($$4);
        dae.a($$1, (jm<dac> $$5, int $$6) -> ((dac)$$5.a()).d($$0, $$6, $$1, $$2, $$3, $$52));
        return $$52.floatValue();
    }

    public static void a(aqu $$0, bsr $$1, brk $$2) {
        bsr bsr2 = $$2.d();
        if (bsr2 instanceof btn) {
            btn $$3 = (btn)bsr2;
            dae.a($$0, $$1, $$2, $$3.dS());
        } else {
            dae.a($$0, $$1, $$2, null);
        }
    }

    public static void a(aqu $$0, bsr $$1, brk $$2, @Nullable cuq $$32) {
        bsr bsr2;
        if ($$1 instanceof btn) {
            btn $$42 = (btn)$$1;
            dae.a($$42, (jm<dac> $$3, int $$4, dab $$5) -> ((dac)$$3.a()).a($$0, $$4, $$5, dag.c, $$1, $$2));
        }
        if ($$32 != null && (bsr2 = $$2.d()) instanceof btn) {
            btn $$52 = (btn)bsr2;
            dae.a($$32, bsy.a, $$52, (jm<dac> $$3, int $$4, dab $$5) -> ((dac)$$3.a()).a($$0, $$4, $$5, dag.a, $$1, $$2));
        }
    }

    public static void a(aqu $$0, btn $$1) {
        dae.a($$1, (jm<dac> $$2, int $$3, dab $$4) -> ((dac)$$2.a()).a($$0, $$3, $$4, $$1));
    }

    public static void a(aqu $$0, cuq $$1, btn $$22, bsy $$32) {
        dae.a($$1, $$32, $$22, (jm<dac> $$2, int $$3, dab $$4) -> ((dac)$$2.a()).a($$0, $$3, $$4, $$22));
    }

    public static void a(btn $$0) {
        dae.a($$0, (jm<dac> $$1, int $$2, dab $$3) -> ((dac)$$1.a()).a($$2, $$3, $$0));
    }

    public static void a(cuq $$0, btn $$12, bsy $$22) {
        dae.a($$0, $$22, $$12, (jm<dac> $$1, int $$2, dab $$3) -> ((dac)$$1.a()).a($$2, $$3, $$12));
    }

    public static void b(aqu $$0, btn $$1) {
        dae.a($$1, (jm<dac> $$2, int $$3, dab $$4) -> ((dac)$$2.a()).a($$0, $$3, $$4, (bsr)$$1));
    }

    public static int a(jm<dac> $$0, btn $$1) {
        Collection<cuq> $$2 = $$0.a().a($$1).values();
        int $$3 = 0;
        for (cuq $$4 : $$2) {
            int $$5 = dae.a($$0, $$4);
            if ($$5 <= $$3) continue;
            $$3 = $$5;
        }
        return $$3;
    }

    public static int a(aqu $$0, cuq $$1, bsr $$2, int $$3) {
        MutableFloat $$42 = new MutableFloat((float)$$3);
        dae.a($$1, (jm<dac> $$4, int $$5) -> ((dac)$$4.a()).e($$0, $$5, $$1, $$2, $$42));
        return Math.max(0, $$42.intValue());
    }

    public static float a(aqu $$0, cuq $$1, bsr $$2, float $$3) {
        MutableFloat $$42 = new MutableFloat($$3);
        dae.a($$1, (jm<dac> $$4, int $$5) -> ((dac)$$4.a()).f($$0, $$5, $$1, $$2, $$42));
        return Math.max(0.0f, $$42.floatValue());
    }

    public static int a(aqu $$0, cuq $$1, cuq $$2) {
        MutableFloat $$32 = new MutableFloat(0.0f);
        dae.a($$1, (jm<dac> $$3, int $$4) -> ((dac)$$3.a()).c($$0, $$4, $$2, $$32));
        return Math.max(0, $$32.intValue());
    }

    public static void a(aqu $$0, cuq $$1, cnd $$2, Consumer<cul> $$32) {
        btn $$42;
        bsr bsr2 = $$2.s();
        btn $$5 = bsr2 instanceof btn ? ($$42 = (btn)bsr2) : null;
        dab $$6 = new dab($$1, null, $$5, $$32);
        dae.a($$1, (jm<dac> $$3, int $$4) -> ((dac)$$3.a()).b($$0, $$4, $$6, $$2));
    }

    public static void a(aqu $$0, cuq $$1, @Nullable btn $$2, bsr $$3, @Nullable bsy $$4, exc $$52, dtc $$62, Consumer<cul> $$7) {
        dab $$8 = new dab($$1, $$4, $$2, $$7);
        dae.a($$1, (jm<dac> $$5, int $$6) -> ((dac)$$5.a()).a($$0, $$6, $$8, $$3, $$52, $$62));
    }

    public static int c(aqu $$0, cuq $$1, int $$2) {
        MutableFloat $$32 = new MutableFloat((float)$$2);
        dae.a($$1, (jm<dac> $$3, int $$4) -> ((dac)$$3.a()).e($$0, $$4, $$1, $$32));
        return Math.max(0, $$32.intValue());
    }

    public static float a(aqu $$0, btn $$1, brk $$2, float $$3) {
        MutableFloat $$4 = new MutableFloat($$3);
        ayw $$52 = $$1.dR();
        dae.a($$1, (jm<dac> $$5, int $$6, dab $$7) -> {
            err $$8 = dac.b($$0, $$6, (bsr)$$1, $$2);
            ((dac)$$5.a()).a(dad.m).forEach($$4 -> {
                if ($$4.a() == dag.c && $$4.b() == dag.c && $$4.a($$8)) {
                    $$4.setValue(((dau)$$4.c()).a($$6, $$52, $$4.floatValue()));
                }
            });
        });
        bsr $$62 = $$2.d();
        if ($$62 instanceof btn) {
            btn $$72 = (btn)$$62;
            dae.a($$72, (jm<dac> $$5, int $$6, dab $$7) -> {
                err $$8 = dac.b($$0, $$6, (bsr)$$1, $$2);
                ((dac)$$5.a()).a(dad.m).forEach($$4 -> {
                    if ($$4.a() == dag.a && $$4.b() == dag.c && $$4.a($$8)) {
                        $$4.setValue(((dau)$$4.c()).a($$6, $$52, $$4.floatValue()));
                    }
                });
            });
        }
        return $$4.floatValue();
    }

    public static void a(cuq $$0, bsz $$1, BiConsumer<jm<bur>, buu> $$22) {
        dae.a($$0, (jm<dac> $$2, int $$3) -> ((dac)$$2.a()).a(dad.l).forEach($$4 -> {
            if (((dac)$$2.a()).g().h().contains($$1)) {
                $$22.accept($$4.c(), $$4.a($$3, $$1));
            }
        }));
    }

    public static void a(cuq $$0, bsy $$1, BiConsumer<jm<bur>, buu> $$22) {
        dae.a($$0, (jm<dac> $$2, int $$3) -> ((dac)$$2.a()).a(dad.l).forEach($$4 -> {
            if (((dac)$$2.a()).a($$1)) {
                $$22.accept($$4.c(), $$4.a($$3, (azk)$$1));
            }
        }));
    }

    public static int a(aqu $$0, cuq $$1, bsr $$2) {
        MutableFloat $$3 = new MutableFloat(0.0f);
        dae.a($$1, (jm<dac> $$4, int $$5) -> ((dac)$$4.a()).d($$0, $$5, $$1, $$2, $$3));
        return Math.max(0, $$3.intValue());
    }

    public static float b(aqu $$0, cuq $$1, bsr $$2) {
        MutableFloat $$3 = new MutableFloat(0.0f);
        dae.a($$1, (jm<dac> $$4, int $$5) -> ((dac)$$4.a()).c($$0, $$5, $$1, $$2, $$3));
        return Math.max(0.0f, $$3.floatValue());
    }

    public static int c(aqu $$0, cuq $$1, bsr $$2) {
        MutableFloat $$3 = new MutableFloat(0.0f);
        dae.a($$1, (jm<dac> $$4, int $$5) -> ((dac)$$4.a()).b($$0, $$5, $$1, $$2, $$3));
        return Math.max(0, $$3.intValue());
    }

    public static float a(cuq $$0, btn $$1, float $$22) {
        MutableFloat $$32 = new MutableFloat($$22);
        dae.a($$0, (jm<dac> $$2, int $$3) -> ((dac)$$2.a()).b($$1.dR(), $$3, $$32));
        return Math.max(0.0f, $$32.floatValue());
    }

    public static float a(cuq $$0, btn $$1) {
        MutableFloat $$22 = new MutableFloat(0.0f);
        dae.a($$0, (jm<dac> $$2, int $$3) -> ((dac)$$2.a()).a($$1.dR(), $$3, $$22));
        return $$22.floatValue();
    }

    public static boolean a(cuq $$0, awu<dac> $$1) {
        dai $$2 = $$0.a(kq.k, dai.a);
        for (Object2IntMap.Entry<jm<dac>> $$3 : $$2.b()) {
            jm $$4 = (jm)$$3.getKey();
            if (!$$4.a($$1)) continue;
            return true;
        }
        return false;
    }

    public static boolean a(cuq $$0, kp<?> $$1) {
        MutableBoolean $$22 = new MutableBoolean(false);
        dae.a($$0, (jm<dac> $$2, int $$3) -> {
            if (((dac)$$2.a()).i().b($$1)) {
                $$22.setTrue();
            }
        });
        return $$22.booleanValue();
    }

    public static <T> Optional<T> b(cuq $$0, kp<List<T>> $$1) {
        Pair<List<T>, Integer> $$2 = dae.c($$0, $$1);
        if ($$2 != null) {
            List $$3 = (List)$$2.getFirst();
            int $$4 = (Integer)$$2.getSecond();
            return Optional.of($$3.get(Math.min($$4, $$3.size()) - 1));
        }
        return Optional.empty();
    }

    @Nullable
    public static <T> Pair<T, Integer> c(cuq $$0, kp<T> $$1) {
        MutableObject $$22 = new MutableObject();
        dae.a($$0, (jm<dac> $$2, int $$3) -> {
            Object $$4;
            if (($$22.getValue() == null || (Integer)((Pair)$$22.getValue()).getSecond() < $$3) && ($$4 = ((dac)$$2.a()).i().a($$1)) != null) {
                $$22.setValue((Object)Pair.of($$4, (Object)$$3));
            }
        });
        return (Pair)$$22.getValue();
    }

    public static Optional<dab> a(kp<?> $$0, btn $$1, Predicate<cuq> $$2) {
        ArrayList<dab> $$3 = new ArrayList<dab>();
        for (bsy $$4 : bsy.values()) {
            cuq $$5 = $$1.a($$4);
            if (!$$2.test($$5)) continue;
            dai $$6 = $$5.a(kq.k, dai.a);
            for (Object2IntMap.Entry<jm<dac>> $$7 : $$6.b()) {
                jm $$8 = (jm)$$7.getKey();
                if (!((dac)$$8.a()).i().b($$0) || !((dac)$$8.a()).a($$4)) continue;
                $$3.add(new dab($$5, $$4, $$1));
            }
        }
        return ad.b($$3, $$1.dR());
    }

    public static int a(ayw $$0, int $$1, int $$2, cuq $$3) {
        cul $$4 = $$3.g();
        int $$5 = $$4.g();
        if ($$5 <= 0) {
            return 0;
        }
        if ($$2 > 15) {
            $$2 = 15;
        }
        int $$6 = $$0.a(8) + 1 + ($$2 >> 1) + $$0.a($$2 + 1);
        if ($$1 == 0) {
            return Math.max($$6 / 3, 1);
        }
        if ($$1 == 1) {
            return $$6 * 2 / 3 + 1;
        }
        return Math.max($$6, $$2 * 2);
    }

    public static cuq a(ayw $$0, cuq $$1, int $$2, ka $$3, Optional<? extends jq<dac>> $$4) {
        return dae.a($$0, $$1, $$2, $$4.map(jq::a).orElseGet(() -> $$3.d(lu.aL).i().map($$0 -> $$0)));
    }

    public static cuq a(ayw $$0, cuq $$1, int $$2, Stream<jm<dac>> $$3) {
        List<daf> $$4 = dae.b($$0, $$1, $$2, $$3);
        if ($$1.a(cut.qP)) {
            $$1 = new cuq(cut.uw);
        }
        for (daf $$5 : $$4) {
            $$1.a($$5.a, $$5.b);
        }
        return $$1;
    }

    public static List<daf> b(ayw $$0, cuq $$1, int $$2, Stream<jm<dac>> $$3) {
        ArrayList $$4 = Lists.newArrayList();
        cul $$5 = $$1.g();
        int $$6 = $$5.g();
        if ($$6 <= 0) {
            return $$4;
        }
        $$2 += 1 + $$0.a($$6 / 4 + 1) + $$0.a($$6 / 4 + 1);
        float $$7 = ($$0.i() + $$0.i() - 1.0f) * 0.15f;
        List<daf> $$8 = dae.a($$2 = ayo.a(Math.round((float)$$2 + (float)$$2 * $$7), 1, Integer.MAX_VALUE), $$1, $$3);
        if (!$$8.isEmpty()) {
            bpe.a($$0, $$8).ifPresent($$4::add);
            while ($$0.a(50) <= $$2) {
                if (!$$4.isEmpty()) {
                    dae.a($$8, (daf)ad.c($$4));
                }
                if ($$8.isEmpty()) break;
                bpe.a($$0, $$8).ifPresent($$4::add);
                $$2 /= 2;
            }
        }
        return $$4;
    }

    public static void a(List<daf> $$0, daf $$12) {
        $$0.removeIf($$1 -> !dac.a($$0.a, $$1.a));
    }

    public static boolean a(Collection<jm<dac>> $$0, jm<dac> $$1) {
        for (jm<dac> $$2 : $$0) {
            if (dac.a($$2, $$1)) continue;
            return false;
        }
        return true;
    }

    public static List<daf> a(int $$0, cuq $$1, Stream<jm<dac>> $$22) {
        ArrayList $$3 = Lists.newArrayList();
        boolean $$4 = $$1.a(cut.qP);
        $$22.filter($$2 -> ((dac)$$2.a()).a($$1) || $$4).forEach($$2 -> {
            dac $$3 = (dac)$$2.a();
            for (int $$4 = $$3.e(); $$4 >= $$3.d(); --$$4) {
                if ($$0 < $$3.b($$4) || $$0 > $$3.c($$4)) continue;
                $$3.add(new daf((jm<dac>)$$2, $$4));
                break;
            }
        });
        return $$3;
    }

    public static void a(cuq $$0, ka $$1, akq<dbj> $$2, bqp $$3, ayw $$42) {
        dbj $$5 = $$1.d(lu.aM).a($$2);
        if ($$5 != null) {
            dae.a($$0, (dai.a $$4) -> $$5.a($$0, (dai.a)$$4, $$42, $$3));
        }
    }

    @FunctionalInterface
    static interface b {
        public void accept(jm<dac> var1, int var2);
    }

    @FunctionalInterface
    static interface a {
        public void accept(jm<dac> var1, int var2, dab var3);
    }
}

