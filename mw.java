/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Multimap
 *  com.google.common.collect.Sets
 *  com.google.common.collect.Sets$SetView
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Lifecycle
 *  it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap
 *  org.slf4j.Logger
 */
import com.google.common.collect.Multimap;
import com.google.common.collect.Sets;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Lifecycle;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import org.slf4j.Logger;

public class mw
implements ma {
    private static final Logger d = LogUtils.getLogger();
    private final mc.a e;
    private final Set<akq<erw>> f;
    private final List<a> g;
    private final CompletableFuture<jo.a> h;

    public mw(mc $$0, Set<akq<erw>> $$1, List<a> $$2, CompletableFuture<jo.a> $$3) {
        this.e = $$0.a(lu.bc);
        this.g = $$2;
        this.f = $$1;
        this.h = $$3;
    }

    @Override
    public CompletableFuture<?> a(ly $$0) {
        return this.h.thenCompose($$1 -> this.a($$0, (jo.a)$$1));
    }

    private CompletableFuture<?> a(ly $$02, jo.a $$12) {
        ju<erw> $$22 = new ju<erw>(lu.bc, Lifecycle.experimental());
        Object2ObjectOpenHashMap $$3 = new Object2ObjectOpenHashMap();
        this.g.forEach(arg_0 -> mw.a($$12, (Map)$$3, $$22, arg_0));
        $$22.m();
        ayu.a $$4 = new ayu.a();
        jn.a $$5 = new ka.c(List.of($$22)).d().b();
        erx $$6 = new erx($$4, eum.q, $$5);
        Sets.SetView $$7 = Sets.difference(this.f, $$22.g());
        for (akq $$8 : $$7) {
            $$4.b("Missing built-in table: " + String.valueOf($$8.a()));
        }
        $$22.i().forEach($$1 -> ((erw)$$1.a()).a($$6.a(((erw)$$1.a()).a()).a("{" + String.valueOf($$1.h().a()) + "}", $$1.h())));
        Multimap<String, String> $$9 = $$4.a();
        if (!$$9.isEmpty()) {
            $$9.forEach(($$0, $$1) -> d.warn("Found validation problem in {}: {}", $$0, $$1));
            throw new IllegalStateException("Failed to validate loot tables, see logs");
        }
        return CompletableFuture.allOf((CompletableFuture[])$$22.h().stream().map($$2 -> {
            akq $$3 = (akq)$$2.getKey();
            erw $$4 = (erw)$$2.getValue();
            Path $$5 = this.e.a($$3.a());
            return ma.a($$02, $$12, erw.d, $$4, $$5);
        }).toArray(CompletableFuture[]::new));
    }

    private static akr a(akq<erw> $$0) {
        return $$0.a();
    }

    @Override
    public final String a() {
        return "Loot Tables";
    }

    private static /* synthetic */ void a(jo.a $$0, Map $$1, ki $$2, a $$32) {
        $$32.a().apply($$0).generate(($$3, $$4) -> {
            akr $$5 = mw.a($$3);
            akr $$6 = $$1.put(bqx.a($$5), $$5);
            if ($$6 != null) {
                ad.b("Loot table random sequence seed collision on " + String.valueOf($$6) + " and " + String.valueOf($$3.a()));
            }
            $$4.a($$5);
            erw $$7 = $$4.a($$1.b).b();
            $$2.a($$3, $$7, jy.a);
        });
    }

    public static final class a
    extends Record {
        private final Function<jo.a, mx> a;
        final eul b;

        public a(Function<jo.a, mx> $$0, eul $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "provider;paramSet", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "provider;paramSet", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "provider;paramSet", "a", "b"}, this, $$0);
        }

        public Function<jo.a, mx> a() {
            return this.a;
        }

        public eul b() {
            return this.b;
        }
    }
}

