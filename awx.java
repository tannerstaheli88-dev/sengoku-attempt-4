/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  it.unimi.dsi.fastutil.ints.IntArrayList
 *  it.unimi.dsi.fastutil.ints.IntList
 */
import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.ints.IntList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class awx {
    public static Map<akq<? extends jz<?>>, a> a(jt<ala> $$02) {
        return kd.b($$02).map($$0 -> Pair.of($$0.a(), (Object)awx.a($$0.b()))).filter($$0 -> ((a)$$0.getSecond()).a() > 0).collect(Collectors.toMap(Pair::getFirst, Pair::getSecond));
    }

    private static <T> a a(jz<T> $$0) {
        HashMap<akr, IntList> $$1 = new HashMap<akr, IntList>();
        $$0.j().forEach($$2 -> {
            jq $$3 = (jq)$$2.getSecond();
            IntArrayList $$4 = new IntArrayList($$3.b());
            for (jm $$5 : $$3) {
                if ($$5.f() != jm.b.a) {
                    throw new IllegalStateException("Can't serialize unregistered value " + String.valueOf($$5));
                }
                $$4.add($$0.a($$5.a()));
            }
            $$1.put(((awu)$$2.getFirst()).b(), (IntList)$$4);
        });
        return new a($$1);
    }

    static <T> void a(akq<? extends jz<T>> $$0, jz<T> $$1, a $$2, b<T> $$32) {
        $$2.a.forEach(($$3, $$4) -> {
            awu $$5 = awu.a($$0, $$3);
            List $$6 = $$4.intStream().mapToObj($$1::c).flatMap(Optional::stream).collect(Collectors.toUnmodifiableList());
            $$32.accept($$5, $$6);
        });
    }

    public static final class a {
        final Map<akr, IntList> a;

        a(Map<akr, IntList> $$0) {
            this.a = $$0;
        }

        public void a(vw $$0) {
            $$0.a(this.a, vw::a, vw::a);
        }

        public static a b(vw $$0) {
            return new a((Map<akr, IntList>)$$0.a(vw::q, vw::a));
        }

        public int a() {
            return this.a.size();
        }

        public <T> void a(jz<T> $$0) {
            if (this.a() == 0) {
                return;
            }
            HashMap $$1 = new HashMap(this.a());
            awx.a($$0.d(), $$0, this, $$1::put);
            $$0.a($$1);
        }
    }

    @FunctionalInterface
    public static interface b<T> {
        public void accept(awu<T> var1, List<jm<T>> var2);
    }
}

