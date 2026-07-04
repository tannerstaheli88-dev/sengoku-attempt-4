/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.stream.Collectors;
import javax.annotation.Nullable;

public class bon {
    public static final bon a = new bon();
    private final WeakHashMap<bop, Void> b = new WeakHashMap();

    private bon() {
    }

    public void a(bop $$0) {
        this.b.put($$0, null);
    }

    public List<bom> a() {
        Map<String, List<bom>> $$02 = this.b.keySet().stream().flatMap($$0 -> $$0.bw().stream()).collect(Collectors.groupingBy(bom::d));
        return bon.a($$02);
    }

    private static List<bom> a(Map<String, List<bom>> $$02) {
        return $$02.entrySet().stream().map($$0 -> {
            String $$1 = (String)$$0.getKey();
            List $$2 = (List)$$0.getValue();
            return $$2.size() > 1 ? new a($$1, $$2) : (bom)$$2.get(0);
        }).collect(Collectors.toList());
    }

    static class a
    extends bom {
        private final List<bom> b;

        a(String $$0, List<bom> $$1) {
            super($$0, $$1.get(0).e(), () -> bon$a.c($$1), () -> bon$a.b($$1), bon$a.a($$1));
            this.b = $$1;
        }

        private static bom.c a(List<bom> $$0) {
            return $$12 -> $$0.stream().anyMatch($$1 -> {
                if ($$1.a != null) {
                    return $$1.a.test($$12);
                }
                return false;
            });
        }

        private static void b(List<bom> $$0) {
            for (bom $$1 : $$0) {
                $$1.a();
            }
        }

        private static double c(List<bom> $$0) {
            double $$1 = 0.0;
            for (bom $$2 : $$0) {
                $$1 += $$2.c().getAsDouble();
            }
            return $$1 / (double)$$0.size();
        }

        @Override
        public boolean equals(@Nullable Object $$0) {
            if (this == $$0) {
                return true;
            }
            if ($$0 == null || this.getClass() != $$0.getClass()) {
                return false;
            }
            if (!super.equals($$0)) {
                return false;
            }
            a $$1 = (a)$$0;
            return this.b.equals($$1.b);
        }

        @Override
        public int hashCode() {
            return Objects.hash(super.hashCode(), this.b);
        }
    }
}

