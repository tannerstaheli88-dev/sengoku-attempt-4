/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterables
 *  it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap
 */
import com.google.common.collect.Iterables;
import it.unimi.dsi.fastutil.objects.Object2BooleanOpenHashMap;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Stream;

public class ccu {
    private static final ccu a = new ccu();
    private final List<btn> b;
    private final Predicate<btn> c;

    private ccu() {
        this.b = List.of();
        this.c = $$0 -> false;
    }

    public ccu(btn $$0, List<btn> $$12) {
        this.b = $$12;
        Object2BooleanOpenHashMap $$22 = new Object2BooleanOpenHashMap($$12.size());
        Predicate<btn> $$3 = $$1 -> cdy.b($$0, $$1);
        this.c = $$2 -> $$22.computeIfAbsent($$2, $$3);
    }

    public static ccu a() {
        return a;
    }

    public Optional<btn> a(Predicate<btn> $$0) {
        for (btn $$1 : this.b) {
            if (!$$0.test($$1) || !this.c.test($$1)) continue;
            return Optional.of($$1);
        }
        return Optional.empty();
    }

    public Iterable<btn> b(Predicate<btn> $$0) {
        return Iterables.filter(this.b, $$1 -> $$0.test((btn)$$1) && this.c.test((btn)$$1));
    }

    public Stream<btn> c(Predicate<btn> $$0) {
        return this.b.stream().filter($$1 -> $$0.test((btn)$$1) && this.c.test((btn)$$1));
    }

    public boolean a(btn $$0) {
        return this.b.contains($$0) && this.c.test($$0);
    }

    public boolean d(Predicate<btn> $$0) {
        for (btn $$1 : this.b) {
            if (!$$0.test($$1) || !this.c.test($$1)) continue;
            return true;
        }
        return false;
    }
}

