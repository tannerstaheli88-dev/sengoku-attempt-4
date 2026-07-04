/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Maps
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.Dynamic
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.OptionalDynamic
 *  it.unimi.dsi.fastutil.longs.Long2ObjectMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 *  it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Dynamic;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.OptionalDynamic;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.longs.LongLinkedOpenHashSet;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.function.BooleanSupplier;
import java.util.function.Function;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class dwt<R>
implements AutoCloseable {
    private static final Logger a = LogUtils.getLogger();
    private static final String b = "Sections";
    private final dwu d;
    private final Long2ObjectMap<Optional<R>> e = new Long2ObjectOpenHashMap();
    private final LongLinkedOpenHashSet f = new LongLinkedOpenHashSet();
    private final Function<Runnable, Codec<R>> g;
    private final Function<Runnable, R> h;
    private final ka i;
    private final dwg j;
    protected final dcy c;

    public dwt(dwu $$0, Function<Runnable, Codec<R>> $$1, Function<Runnable, R> $$2, ka $$3, dwg $$4, dcy $$5) {
        this.d = $$0;
        this.g = $$1;
        this.h = $$2;
        this.i = $$3;
        this.j = $$4;
        this.c = $$5;
    }

    protected void a(BooleanSupplier $$0) {
        while (this.a() && $$0.getAsBoolean()) {
            dcd $$1 = kf.a(this.f.firstLong()).r();
            this.d($$1);
        }
    }

    public boolean a() {
        return !this.f.isEmpty();
    }

    @Nullable
    protected Optional<R> c(long $$0) {
        return (Optional)this.e.get($$0);
    }

    protected Optional<R> d(long $$0) {
        if (this.e($$0)) {
            return Optional.empty();
        }
        Optional<R> $$1 = this.c($$0);
        if ($$1 != null) {
            return $$1;
        }
        this.b(kf.a($$0).r());
        $$1 = this.c($$0);
        if ($$1 == null) {
            throw ad.b(new IllegalStateException());
        }
        return $$1;
    }

    protected boolean e(long $$0) {
        int $$1 = kf.c(kf.c($$0));
        return this.c.d($$1);
    }

    protected R f(long $$0) {
        if (this.e($$0)) {
            throw ad.b(new IllegalArgumentException("sectionPos out of bounds"));
        }
        Optional<R> $$1 = this.d($$0);
        if ($$1.isPresent()) {
            return $$1.get();
        }
        R $$2 = this.h.apply(() -> this.a($$0));
        this.e.put($$0, Optional.of($$2));
        return $$2;
    }

    private void b(dcd $$0) {
        Optional<ub> $$1 = this.c($$0).join();
        akp<uy> $$2 = this.i.a(up.a);
        this.a($$0, $$2, $$1.orElse(null));
    }

    private CompletableFuture<Optional<ub>> c(dcd $$0) {
        return this.d.a($$0).exceptionally($$1 -> {
            if ($$1 instanceof IOException) {
                IOException $$2 = (IOException)$$1;
                a.error("Error reading chunk {} data from disk", (Object)$$0, (Object)$$2);
                this.j.a($$2, this.d.a(), $$0);
                return Optional.empty();
            }
            throw new CompletionException((Throwable)$$1);
        });
    }

    private void a(dcd $$0, akp<uy> $$12, @Nullable ub $$22) {
        if ($$22 == null) {
            for (int $$3 = this.c.ao(); $$3 < this.c.ap(); ++$$3) {
                this.e.put(dwt.a($$0, $$3), Optional.empty());
            }
        } else {
            int $$6;
            Dynamic $$4 = new Dynamic($$12, (Object)$$22);
            int $$5 = dwt.a($$4);
            boolean $$7 = $$5 != ($$6 = ab.b().d().c());
            Dynamic<uy> $$8 = this.d.a((Dynamic<uy>)$$4, $$5);
            OptionalDynamic $$9 = $$8.get(b);
            for (int $$10 = this.c.ao(); $$10 < this.c.ap(); ++$$10) {
                long $$11 = dwt.a($$0, $$10);
                Optional $$122 = $$9.get(Integer.toString($$10)).result().flatMap($$1 -> this.g.apply(() -> this.a($$11)).parse($$1).resultOrPartial(arg_0 -> ((Logger)a).error(arg_0)));
                this.e.put($$11, $$122);
                $$122.ifPresent($$2 -> {
                    this.b($$11);
                    if ($$7) {
                        this.a($$11);
                    }
                });
            }
        }
    }

    private void d(dcd $$0) {
        akp<uy> $$12 = this.i.a(up.a);
        Dynamic<uy> $$2 = this.a($$0, $$12);
        uy $$3 = (uy)$$2.getValue();
        if ($$3 instanceof ub) {
            this.d.a($$0, (ub)$$3).exceptionally($$1 -> {
                this.j.b((Throwable)$$1, this.d.a(), $$0);
                return null;
            });
        } else {
            a.error("Expected compound tag, got {}", (Object)$$3);
        }
    }

    private <T> Dynamic<T> a(dcd $$0, DynamicOps<T> $$1) {
        HashMap $$2 = Maps.newHashMap();
        for (int $$32 = this.c.ao(); $$32 < this.c.ap(); ++$$32) {
            long $$4 = dwt.a($$0, $$32);
            this.f.remove($$4);
            Optional $$5 = (Optional)this.e.get($$4);
            if ($$5 == null || $$5.isEmpty()) continue;
            DataResult $$6 = this.g.apply(() -> this.a($$4)).encodeStart($$1, $$5.get());
            String $$7 = Integer.toString($$32);
            $$6.resultOrPartial(arg_0 -> ((Logger)a).error(arg_0)).ifPresent($$3 -> $$2.put($$1.createString($$7), $$3));
        }
        return new Dynamic($$1, $$1.createMap((Map)ImmutableMap.of((Object)$$1.createString(b), (Object)$$1.createMap((Map)$$2), (Object)$$1.createString("DataVersion"), (Object)$$1.createInt(ab.b().d().c()))));
    }

    private static long a(dcd $$0, int $$1) {
        return kf.b($$0.e, $$1, $$0.f);
    }

    protected void b(long $$0) {
    }

    protected void a(long $$0) {
        Optional $$1 = (Optional)this.e.get($$0);
        if ($$1 == null || $$1.isEmpty()) {
            a.warn("No data for position: {}", (Object)kf.a($$0));
            return;
        }
        this.f.add($$0);
    }

    private static int a(Dynamic<?> $$0) {
        return $$0.get("DataVersion").asInt(1945);
    }

    public void a(dcd $$0) {
        if (this.a()) {
            for (int $$1 = this.c.ao(); $$1 < this.c.ap(); ++$$1) {
                long $$2 = dwt.a($$0, $$1);
                if (!this.f.contains($$2)) continue;
                this.d($$0);
                return;
            }
        }
    }

    @Override
    public void close() throws IOException {
        this.d.close();
    }
}

