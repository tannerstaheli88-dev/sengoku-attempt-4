/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Streams
 */
import com.google.common.collect.Lists;
import com.google.common.collect.Streams;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class ss {
    private static final int a = 50;

    public static Collection<sr> a(Collection<tr> $$0, aqu $$12) {
        Map<String, List<tr>> $$2 = $$0.stream().collect(Collectors.groupingBy(tr::b));
        return $$2.entrySet().stream().flatMap($$1 -> {
            String $$22 = (String)$$1.getKey();
            List $$32 = (List)$$1.getValue();
            return Streams.mapWithIndex(Lists.partition((List)$$32, (int)50).stream(), ($$2, $$3) -> ss.a($$2.stream().map($$1 -> ss.a($$1, 0, $$12)).toList(), $$22, $$3));
        }).toList();
    }

    public static sx a(tr $$0, int $$1, aqu $$2) {
        return new sx($$0, tn.a($$1), $$2, tk.a());
    }

    public static ta.b a() {
        return ss.a(50);
    }

    public static ta.b a(int $$0) {
        return $$1 -> {
            Map<String, List<sx>> $$2 = $$1.stream().filter(Objects::nonNull).collect(Collectors.groupingBy($$0 -> $$0.u().b()));
            return $$2.entrySet().stream().flatMap($$12 -> {
                String $$22 = (String)$$12.getKey();
                List $$3 = (List)$$12.getValue();
                return Streams.mapWithIndex(Lists.partition((List)$$3, (int)$$0).stream(), ($$1, $$2) -> ss.a(List.copyOf($$1), $$22, $$2));
            }).toList();
        };
    }

    public static sr a(Collection<sx> $$0, String $$1, long $$2) {
        Consumer<aqu> $$3 = sz.c($$1);
        Consumer<aqu> $$4 = sz.d($$1);
        return new sr($$1 + ":" + $$2, $$0, $$3, $$4);
    }
}

