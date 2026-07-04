/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Sets
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.mojang.datafixers.util.Pair
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import com.google.common.collect.Sets;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.datafixers.util.Pair;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.stream.Stream;

public class nu
implements nr {
    private final dfy a;
    private final List<nx> b;
    private final Set<duf<?>> c = Sets.newHashSet();
    private final List<nv> d = Lists.newArrayList();

    private nu(dfy $$0, List<nx> $$1) {
        this.a = $$0;
        this.b = $$1;
    }

    public nu a(nv $$02) {
        $$02.b().forEach($$0 -> {
            if (this.a.l().a($$0.f()) != $$0) {
                throw new IllegalStateException("Property " + String.valueOf($$0) + " is not defined for block " + String.valueOf(this.a));
            }
            if (!this.c.add((duf<?>)$$0)) {
                throw new IllegalStateException("Values of property " + String.valueOf($$0) + " already defined for block " + String.valueOf(this.a));
            }
        });
        this.d.add($$02);
        return this;
    }

    public JsonElement b() {
        Stream<Object> $$0 = Stream.of(Pair.of((Object)nw.a(), this.b));
        for (nv $$13 : this.d) {
            Map<nw, List<nx>> $$2 = $$13.a();
            $$0 = $$0.flatMap($$12 -> $$2.entrySet().stream().map($$1 -> {
                nw $$2 = ((nw)$$12.getFirst()).a((nw)$$1.getKey());
                List<nx> $$3 = nu.a((List)$$12.getSecond(), (List)$$1.getValue());
                return Pair.of((Object)$$2, $$3);
            }));
        }
        TreeMap $$3 = new TreeMap();
        $$0.forEach($$1 -> $$3.put(((nw)$$1.getFirst()).b(), nx.a((List)$$1.getSecond())));
        JsonObject $$4 = new JsonObject();
        $$4.add("variants", (JsonElement)ad.a(new JsonObject(), (? super T $$1) -> $$3.forEach((arg_0, arg_1) -> ((JsonObject)$$1).add(arg_0, arg_1))));
        return $$4;
    }

    private static List<nx> a(List<nx> $$0, List<nx> $$1) {
        ImmutableList.Builder $$2 = ImmutableList.builder();
        $$0.forEach($$22 -> $$1.forEach($$2 -> $$2.add((Object)nx.a($$22, $$2))));
        return $$2.build();
    }

    @Override
    public dfy a() {
        return this.a;
    }

    public static nu a(dfy $$0) {
        return new nu($$0, (List<nx>)ImmutableList.of((Object)nx.a()));
    }

    public static nu a(dfy $$0, nx $$1) {
        return new nu($$0, (List<nx>)ImmutableList.of((Object)$$1));
    }

    public static nu a(dfy $$0, nx ... $$1) {
        return new nu($$0, (List<nx>)ImmutableList.copyOf((Object[])$$1));
    }

    @Override
    public /* synthetic */ Object get() {
        return this.b();
    }
}

