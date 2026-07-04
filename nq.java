/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.google.common.collect.Sets
 *  com.google.gson.JsonElement
 */
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.gson.JsonElement;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class nq
implements ma {
    private final mc.a d;
    private final mc.a e;

    public nq(mc $$0) {
        this.d = $$0.a(mc.b.b, "blockstates");
        this.e = $$0.a(mc.b.b, "models");
    }

    @Override
    public CompletableFuture<?> a(ly $$02) {
        HashMap $$12 = Maps.newHashMap();
        Consumer<nr> $$22 = $$1 -> {
            dfy $$2 = $$1.a();
            nr $$3 = $$12.put($$2, $$1);
            if ($$3 != null) {
                throw new IllegalStateException("Duplicate blockstate definition for " + String.valueOf($$2));
            }
        };
        HashMap $$3 = Maps.newHashMap();
        HashSet $$4 = Sets.newHashSet();
        BiConsumer<akr, Supplier<JsonElement>> $$5 = ($$1, $$2) -> {
            Supplier $$3 = $$3.put($$1, $$2);
            if ($$3 != null) {
                throw new IllegalStateException("Duplicate model definition for " + String.valueOf($$1));
            }
        };
        Consumer<cul> $$6 = $$4::add;
        new no($$22, $$5, $$6).a();
        new np($$5).a();
        List<dfy> $$7 = lt.e.h().stream().filter($$0 -> true).map(Map.Entry::getValue).filter($$1 -> !$$12.containsKey($$1)).toList();
        if (!$$7.isEmpty()) {
            throw new IllegalStateException("Missing blockstate definitions for: " + String.valueOf($$7));
        }
        lt.e.forEach($$2 -> {
            cul $$3 = cul.d.get($$2);
            if ($$3 != null) {
                if ($$4.contains($$3)) {
                    return;
                }
                akr $$4 = oc.a($$3);
                if (!$$3.containsKey($$4)) {
                    $$3.put($$4, new ob(oc.a($$2)));
                }
            }
        });
        CompletableFuture[] completableFutureArray = new CompletableFuture[2];
        completableFutureArray[0] = this.a($$02, $$12, $$0 -> this.d.a($$0.s().h().a()));
        completableFutureArray[1] = this.a($$02, $$3, this.e::a);
        return CompletableFuture.allOf(completableFutureArray);
    }

    private <T> CompletableFuture<?> a(ly $$0, Map<T, ? extends Supplier<JsonElement>> $$1, Function<T, Path> $$22) {
        return CompletableFuture.allOf((CompletableFuture[])$$1.entrySet().stream().map($$2 -> {
            Path $$3 = (Path)$$22.apply($$2.getKey());
            JsonElement $$4 = (JsonElement)((Supplier)$$2.getValue()).get();
            return ma.a($$0, $$4, $$3);
        }).toArray(CompletableFuture[]::new));
    }

    @Override
    public final String a() {
        return "Model Definitions";
    }
}

