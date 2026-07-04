/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet
 *  javax.annotation.Nullable
 */
import com.google.common.collect.ImmutableList;
import it.unimi.dsi.fastutil.objects.ObjectOpenCustomHashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import javax.annotation.Nullable;

public class eyo<T>
implements eyu<T>,
eyw<T> {
    private final Queue<eyt<T>> a = new PriorityQueue(eyt.a);
    @Nullable
    private List<eys<T>> b;
    private final Set<eyt<?>> c = new ObjectOpenCustomHashSet(eyt.c);
    @Nullable
    private BiConsumer<eyo<T>, eyt<T>> d;

    public eyo() {
    }

    public eyo(List<eys<T>> $$0) {
        this.b = $$0;
        for (eys<T> $$1 : $$0) {
            this.c.add(eyt.a($$1.a(), $$1.b()));
        }
    }

    public void a(@Nullable BiConsumer<eyo<T>, eyt<T>> $$0) {
        this.d = $$0;
    }

    @Nullable
    public eyt<T> b() {
        return this.a.peek();
    }

    @Nullable
    public eyt<T> c() {
        eyt<T> $$0 = this.a.poll();
        if ($$0 != null) {
            this.c.remove($$0);
        }
        return $$0;
    }

    @Override
    public void a(eyt<T> $$0) {
        if (this.c.add($$0)) {
            this.b($$0);
        }
    }

    private void b(eyt<T> $$0) {
        this.a.add($$0);
        if (this.d != null) {
            this.d.accept(this, $$0);
        }
    }

    @Override
    public boolean a(jd $$0, T $$1) {
        return this.c.contains(eyt.a($$1, $$0));
    }

    @Override
    public void a(Predicate<eyt<T>> $$0) {
        Iterator $$1 = this.a.iterator();
        while ($$1.hasNext()) {
            eyt $$2 = (eyt)$$1.next();
            if (!$$0.test($$2)) continue;
            $$1.remove();
            this.c.remove($$2);
        }
    }

    public Stream<eyt<T>> d() {
        return this.a.stream();
    }

    @Override
    public int a() {
        return this.a.size() + (this.b != null ? this.b.size() : 0);
    }

    public uh a(long $$0, Function<T, String> $$1) {
        uh $$2 = new uh();
        if (this.b != null) {
            for (eys<Object> eys2 : this.b) {
                $$2.add(eys2.a($$1));
            }
        }
        for (eyt eyt2 : this.a) {
            $$2.add(eys.a(eyt2, $$1, $$0));
        }
        return $$2;
    }

    public void a(long $$0) {
        if (this.b != null) {
            int $$1 = -this.b.size();
            for (eys<T> $$2 : this.b) {
                this.b($$2.a($$0, $$1++));
            }
        }
        this.b = null;
    }

    public static <T> eyo<T> a(uh $$0, Function<String, Optional<T>> $$1, dcd $$2) {
        ImmutableList.Builder $$3 = ImmutableList.builder();
        eys.a($$0, $$1, $$2, arg_0 -> ((ImmutableList.Builder)$$3).add(arg_0));
        return new eyo<T>($$3.build());
    }

    @Override
    public /* synthetic */ uy b(long l2, Function function) {
        return this.a(l2, function);
    }
}

