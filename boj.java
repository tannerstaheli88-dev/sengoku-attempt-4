/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 */
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.time.Duration;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

public record boj<T extends boi>(T a, T b, @Nullable T c, int d, Map<Integer, Double> e, Duration f) {
    public static <T extends boi> boj<T> a(List<T> $$02) {
        if ($$02.isEmpty()) {
            throw new IllegalArgumentException("No values");
        }
        List<boi> $$1 = $$02.stream().sorted(Comparator.comparing(boi::a)).toList();
        Duration $$2 = $$1.stream().map(boi::a).reduce(Duration::plus).orElse(Duration.ZERO);
        boi $$3 = $$1.get(0);
        boi $$4 = $$1.get($$1.size() - 1);
        boi $$5 = $$1.size() > 1 ? $$1.get($$1.size() - 2) : null;
        int $$6 = $$1.size();
        Map<Integer, Double> $$7 = bnm.a($$1.stream().mapToLong($$0 -> $$0.a().toNanos()).toArray());
        return new boj<boi>($$3, $$4, $$5, $$6, $$7, $$2);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{boj.class, "fastest;slowest;secondSlowest;count;percentilesNanos;totalDuration", "a", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{boj.class, "fastest;slowest;secondSlowest;count;percentilesNanos;totalDuration", "a", "b", "c", "d", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{boj.class, "fastest;slowest;secondSlowest;count;percentilesNanos;totalDuration", "a", "b", "c", "d", "e", "f"}, this, $$0);
    }
}

