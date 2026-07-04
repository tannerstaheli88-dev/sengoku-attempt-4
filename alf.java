/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableMap$Builder
 *  com.google.common.collect.Maps
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Executor;
import org.slf4j.Logger;

public class alf
implements aty {
    private static final Logger b = LogUtils.getLogger();
    public static final akq<jz<ig<et>>> a = akq.a(akr.b("function"));
    private static final akk c = new akk(lu.c(a), ".mcfunction");
    private volatile Map<akr, ig<et>> d = ImmutableMap.of();
    private final awv<ig<et>> e = new awv<ig<et>>(this::a, lu.d(a));
    private volatile Map<akr, Collection<ig<et>>> f = Map.of();
    private final int g;
    private final CommandDispatcher<et> h;

    public Optional<ig<et>> a(akr $$0) {
        return Optional.ofNullable(this.d.get($$0));
    }

    public Map<akr, ig<et>> a() {
        return this.d;
    }

    public Collection<ig<et>> b(akr $$0) {
        return this.f.getOrDefault($$0, List.of());
    }

    public Iterable<akr> b() {
        return this.f.keySet();
    }

    public alf(int $$0, CommandDispatcher<et> $$1) {
        this.g = $$0;
        this.h = $$1;
    }

    @Override
    public CompletableFuture<Void> a(aty.a $$02, aue $$1, bnf $$2, bnf $$3, Executor $$4, Executor $$5) {
        CompletableFuture<Map> $$6 = CompletableFuture.supplyAsync(() -> this.e.a($$1), $$4);
        CompletionStage $$7 = CompletableFuture.supplyAsync(() -> c.a($$1), $$4).thenCompose($$12 -> {
            HashMap $$22 = Maps.newHashMap();
            et $$3 = new et(es.a, exc.b, exb.a, null, this.g, "", wy.a, null, null);
            for (Map.Entry $$4 : $$12.entrySet()) {
                akr $$5 = (akr)$$4.getKey();
                akr $$6 = c.b($$5);
                $$22.put($$6, CompletableFuture.supplyAsync(() -> {
                    List<String> $$3 = alf.a((auc)$$4.getValue());
                    return ig.a($$6, this.h, $$3, $$3);
                }, $$4));
            }
            CompletableFuture[] $$7 = $$22.values().toArray(new CompletableFuture[0]);
            return CompletableFuture.allOf($$7).handle(($$1, $$2) -> $$22);
        });
        return ((CompletableFuture)((CompletableFuture)$$6.thenCombine($$7, Pair::of)).thenCompose($$02::a)).thenAcceptAsync($$0 -> {
            Map $$12 = (Map)$$0.getSecond();
            ImmutableMap.Builder $$2 = ImmutableMap.builder();
            $$12.forEach(($$1, $$22) -> ((CompletableFuture)$$22.handle(($$2, $$3) -> {
                if ($$3 != null) {
                    b.error("Failed to load function {}", $$1, $$3);
                } else {
                    $$2.put($$1, $$2);
                }
                return null;
            })).join());
            this.d = $$2.build();
            this.f = this.e.a((Map)$$0.getFirst());
        }, $$5);
    }

    private static List<String> a(auc $$0) {
        List<String> list;
        block8: {
            BufferedReader $$1 = $$0.e();
            try {
                list = $$1.lines().toList();
                if ($$1 == null) break block8;
            }
            catch (Throwable throwable) {
                try {
                    if ($$1 != null) {
                        try {
                            $$1.close();
                        }
                        catch (Throwable throwable2) {
                            throwable.addSuppressed(throwable2);
                        }
                    }
                    throw throwable;
                }
                catch (IOException $$2) {
                    throw new CompletionException($$2);
                }
            }
            $$1.close();
        }
        return list;
    }
}

