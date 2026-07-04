/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonElement
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.JsonOps
 *  com.mojang.serialization.Lifecycle
 *  org.slf4j.Logger
 */
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.Lifecycle;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.stream.Stream;
import org.slf4j.Logger;

public class alb {
    private static final Logger a = LogUtils.getLogger();
    private static final Gson b = new GsonBuilder().create();
    private static final jy c = new jy(Optional.empty(), Lifecycle.experimental());

    public static CompletableFuture<jt<ala>> a(jt<ala> $$0, aue $$12, Executor $$2) {
        ka.b $$32 = $$0.b(ala.d);
        akp $$4 = new a($$32).a(JsonOps.INSTANCE);
        List<CompletableFuture> $$5 = ert.a().map($$3 -> alb.a($$3, $$4, $$12, $$2)).toList();
        CompletableFuture $$6 = ad.d($$5);
        return $$6.thenApplyAsync($$1 -> alb.a($$0, $$1), $$2);
    }

    private static <T> CompletableFuture<ki<?>> a(ert<T> $$0, akp<JsonElement> $$1, aue $$2, Executor $$3) {
        return CompletableFuture.supplyAsync(() -> {
            ju $$3 = new ju($$0.b(), Lifecycle.experimental());
            HashMap<akr, JsonElement> $$42 = new HashMap<akr, JsonElement>();
            String $$5 = lu.c($$0.b());
            aui.a($$2, $$5, b, $$42);
            $$42.forEach(($$32, $$4) -> $$0.a((akr)$$32, $$1, $$4).ifPresent($$3 -> $$3.a(akq.a($$0.b(), $$32), $$3, c)));
            return $$3;
        }, $$3);
    }

    private static jt<ala> a(jt<ala> $$02, List<ki<?>> $$12) {
        jt<ala> $$22 = alb.b($$02, $$12);
        ayu.a $$3 = new ayu.a();
        ka.b $$4 = $$22.a();
        erx $$5 = new erx($$3, eum.q, $$4.b());
        ert.a().forEach($$2 -> alb.a($$5, $$2, $$4));
        $$3.a().forEach(($$0, $$1) -> a.warn("Found loot table element validation problem in {}: {}", $$0, $$1));
        return $$22;
    }

    private static jt<ala> b(jt<ala> $$0, List<ki<?>> $$1) {
        ka.c $$2 = new ka.c($$1);
        ((ki)$$2.d(lu.bc)).a(ern.a, erw.a, c);
        return $$0.a(ala.d, $$2.d());
    }

    private static <T> void a(erx $$0, ert<T> $$1, ka $$22) {
        jz<T> $$3 = $$22.d($$1.b());
        $$3.i().forEach($$2 -> $$1.a($$0, $$2.h(), $$2.a()));
    }

    static class a
    implements jo.a {
        private final ka a;

        a(ka $$0) {
            this.a = $$0;
        }

        @Override
        public Stream<akq<? extends jz<?>>> a() {
            return this.a.a();
        }

        @Override
        public <T> Optional<jo.b<T>> a(akq<? extends jz<? extends T>> $$0) {
            return this.a.c($$0).map(jz::v);
        }
    }

    public static class b {
        private final ka.b a;

        public b(ka.b $$0) {
            this.a = $$0;
        }

        public ka.b a() {
            return this.a;
        }

        public jn.a b() {
            return this.a.b();
        }

        public Collection<akr> a(akq<? extends jz<?>> $$0) {
            return this.a.c($$0).stream().flatMap($$02 -> $$02.i().map($$0 -> $$0.h().a())).toList();
        }

        public erw b(akq<erw> $$0) {
            return this.a.a(lu.bc).flatMap($$1 -> $$1.a($$0)).map(jm::a).orElse(erw.a);
        }
    }
}

