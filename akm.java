/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonParser
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.Decoder
 *  com.mojang.serialization.JsonOps
 *  com.mojang.serialization.Lifecycle
 *  org.slf4j.Logger
 */
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Decoder;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.Lifecycle;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.slf4j.Logger;

public class akm {
    private static final Logger d = LogUtils.getLogger();
    private static final jy e = new jy(Optional.empty(), Lifecycle.experimental());
    private static final Function<Optional<atl>, jy> f = ad.b((T $$02) -> {
        Lifecycle $$1 = $$02.map(atl::a).map($$0 -> Lifecycle.stable()).orElse(Lifecycle.experimental());
        return new jy((Optional<atl>)$$02, $$1);
    });
    public static final List<c<?>> a = List.of(new c<dwy>(lu.aK, dwy.h), new c<ddw>(lu.aF, ddw.a), new c<wv>(lu.aG, wv.a), new c(lu.aH, ebc.a), new c(lu.aI, ebq.a), new c<eiv>(lu.aQ, eiv.a), new c<ejr>(lu.aR, ejr.a), new c<ejx>(lu.aT, ejx.a), new c<enr>(lu.aS, ens.c), new c<elb>(lu.aU, elb.a), new c<dzd>(lu.aO, dzd.a), new c<eoh.a>(lu.aP, eoh.a.a), new c<dyr>(lu.aJ, dyr.b), new c<ejg>(lu.aY, ejg.a), new c<ehr>(lu.aN, ehr.a), new c<cxa>(lu.aX, cxa.a), new c<cwy>(lu.aW, cwy.a), new c<cgi>(lu.m, cgi.a, true), new c<cjd>(lu.X, cjd.a, true), new c<brm>(lu.s, brm.a), new c<dek>(lu.aZ, dek.a), new c<dpx>(lu.d, dpx.a), new c<dac>(lu.aL, dac.b), new c<dbj>(lu.aM, dbj.a), new c<cuv>(lu.L, cuv.a));
    public static final List<c<?>> b = List.of(new c<dwz>(lu.bb, dwz.a));
    public static final List<c<?>> c = List.of(new c<ddw>(lu.aF, ddw.b), new c<wv>(lu.aG, wv.a), new c<cxa>(lu.aX, cxa.a), new c<cwy>(lu.aW, cwy.a), new c<cgi>(lu.m, cgi.a, true), new c<cjd>(lu.X, cjd.a, true), new c<dwy>(lu.aK, dwy.h), new c<brm>(lu.s, brm.a), new c<dpx>(lu.d, dpx.a), new c<dac>(lu.aL, dac.b), new c<cuv>(lu.L, cuv.a));

    public static ka.b a(aue $$0, ka $$12, List<c<?>> $$22) {
        return akm.a((a<?> $$1, akp.c $$2) -> $$1.a($$0, $$2), $$12, $$22);
    }

    public static ka.b a(Map<akq<? extends jz<?>>, List<kd.a>> $$0, auh $$1, ka $$22, List<c<?>> $$32) {
        return akm.a((a<?> $$2, akp.c $$3) -> $$2.a($$0, $$1, $$3), $$22, $$32);
    }

    private static ka.b a(b $$0, ka $$12, List<c<?>> $$22) {
        HashMap $$3 = new HashMap();
        List<a<?>> $$4 = $$22.stream().map($$1 -> $$1.a(Lifecycle.stable(), $$3)).collect(Collectors.toUnmodifiableList());
        akp.c $$5 = akm.a($$12, $$4);
        $$4.forEach($$2 -> $$0.apply((a<?>)$$2, $$5));
        $$4.forEach($$1 -> {
            ki $$2 = $$1.b();
            try {
                $$2.m();
            }
            catch (Exception $$3) {
                $$3.put($$2.d(), $$3);
            }
            if ($$1.a.c && $$2.c() == 0) {
                $$3.put($$2.d(), new IllegalStateException("Registry must be non-empty"));
            }
        });
        if (!$$3.isEmpty()) {
            akm.a($$3);
            throw new IllegalStateException("Failed to load registries due to above errors");
        }
        return new ka.c($$4.stream().map(a::b).toList()).d();
    }

    private static akp.c a(ka $$0, List<a<?>> $$12) {
        final HashMap $$2 = new HashMap();
        $$0.c().forEach($$1 -> $$2.put($$1.a(), akm.a($$1.b())));
        $$12.forEach($$1 -> $$2.put($$1.b.d(), akm.a($$1.b)));
        return new akp.c(){

            @Override
            public <T> Optional<akp.b<T>> a(akq<? extends jz<? extends T>> $$0) {
                return Optional.ofNullable((akp.b)$$2.get($$0));
            }
        };
    }

    private static <T> akp.b<T> a(ki<T> $$0) {
        return new akp.b($$0.q(), $$0.o(), $$0.e());
    }

    private static <T> akp.b<T> a(jz<T> $$0) {
        return new akp.b<T>($$0.q(), $$0.v(), $$0.e());
    }

    private static void a(Map<akq<?>, Exception> $$02) {
        StringWriter $$1 = new StringWriter();
        PrintWriter $$2 = new PrintWriter($$1);
        Map<akr, Map<akr, Exception>> $$3 = $$02.entrySet().stream().collect(Collectors.groupingBy($$0 -> ((akq)$$0.getKey()).b(), Collectors.toMap($$0 -> ((akq)$$0.getKey()).a(), Map.Entry::getValue)));
        $$3.entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach($$12 -> {
            $$2.printf("> Errors in registry %s:%n", $$12.getKey());
            ((Map)$$12.getValue()).entrySet().stream().sorted(Map.Entry.comparingByKey()).forEach($$1 -> {
                $$2.printf(">> Errors in element %s:%n", $$1.getKey());
                ((Exception)$$1.getValue()).printStackTrace($$2);
            });
        });
        $$2.flush();
        d.error("Registry loading errors:\n{}", (Object)$$1);
    }

    private static <E> void a(ki<E> $$0, Decoder<E> $$1, akp<JsonElement> $$2, akq<E> $$3, auc $$4, jy $$5) throws IOException {
        try (BufferedReader $$6 = $$4.e();){
            JsonElement $$7 = JsonParser.parseReader((Reader)$$6);
            DataResult $$8 = $$1.parse($$2, (Object)$$7);
            Object $$9 = $$8.getOrThrow();
            $$0.a($$3, $$9, $$5);
        }
    }

    static <E> void a(aue $$0, akp.c $$1, ki<E> $$2, Decoder<E> $$3, Map<akq<?>, Exception> $$4) {
        String $$5 = lu.c($$2.d());
        akk $$6 = akk.a($$5);
        akp<JsonElement> $$7 = akp.a(JsonOps.INSTANCE, $$1);
        for (Map.Entry<akr, auc> $$8 : $$6.a($$0).entrySet()) {
            akr $$9 = $$8.getKey();
            akq $$10 = akq.a($$2.d(), $$6.b($$9));
            auc $$11 = $$8.getValue();
            jy $$12 = f.apply($$11.c());
            try {
                akm.a($$2, $$3, $$7, $$10, $$11, $$12);
            }
            catch (Exception $$13) {
                $$4.put($$10, new IllegalStateException(String.format(Locale.ROOT, "Failed to parse %s from pack %s", $$9, $$11.b()), $$13));
            }
        }
    }

    static <E> void a(Map<akq<? extends jz<?>>, List<kd.a>> $$0, auh $$1, akp.c $$2, ki<E> $$3, Decoder<E> $$4, Map<akq<?>, Exception> $$5) {
        List<kd.a> $$6 = $$0.get($$3.d());
        if ($$6 == null) {
            return;
        }
        akp<uy> $$7 = akp.a(up.a, $$2);
        akp<JsonElement> $$8 = akp.a(JsonOps.INSTANCE, $$2);
        String $$9 = lu.c($$3.d());
        akk $$10 = akk.a($$9);
        for (kd.a $$11 : $$6) {
            akq $$12 = akq.a($$3.d(), $$11.a());
            Optional<uy> $$13 = $$11.b();
            if ($$13.isPresent()) {
                try {
                    DataResult $$14 = $$4.parse($$7, (Object)$$13.get());
                    Object $$15 = $$14.getOrThrow();
                    $$3.a($$12, $$15, e);
                }
                catch (Exception $$16) {
                    $$5.put($$12, new IllegalStateException(String.format(Locale.ROOT, "Failed to parse value %s from server", $$13.get()), $$16));
                }
                continue;
            }
            akr $$17 = $$10.a($$11.a());
            try {
                auc $$18 = $$1.getResourceOrThrow($$17);
                akm.a($$3, $$4, $$8, $$12, $$18, e);
            }
            catch (Exception $$19) {
                $$5.put($$12, new IllegalStateException("Failed to parse local data", $$19));
            }
        }
    }

    @FunctionalInterface
    static interface b {
        public void apply(a<?> var1, akp.c var2);
    }

    static final class a<T>
    extends Record {
        final c<T> a;
        final ki<T> b;
        private final Map<akq<?>, Exception> c;

        a(c<T> $$0, ki<T> $$1, Map<akq<?>, Exception> $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }

        public void a(aue $$0, akp.c $$1) {
            akm.a($$0, $$1, this.b, this.a.b, this.c);
        }

        public void a(Map<akq<? extends jz<?>>, List<kd.a>> $$0, auh $$1, akp.c $$2) {
            akm.a($$0, $$1, $$2, this.b, this.a.b, this.c);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "data;registry;loadingErrors", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "data;registry;loadingErrors", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "data;registry;loadingErrors", "a", "b", "c"}, this, $$0);
        }

        public c<T> a() {
            return this.a;
        }

        public ki<T> b() {
            return this.b;
        }

        public Map<akq<?>, Exception> c() {
            return this.c;
        }
    }

    public static final class c<T>
    extends Record {
        private final akq<? extends jz<T>> a;
        final Codec<T> b;
        final boolean c;

        c(akq<? extends jz<T>> $$0, Codec<T> $$1) {
            this($$0, $$1, false);
        }

        public c(akq<? extends jz<T>> $$0, Codec<T> $$1, boolean $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }

        a<T> a(Lifecycle $$0, Map<akq<?>, Exception> $$1) {
            ju $$2 = new ju(this.a, $$0);
            return new a(this, $$2, $$1);
        }

        public void a(BiConsumer<akq<? extends jz<T>>, Codec<T>> $$0) {
            $$0.accept(this.a, this.b);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "key;elementCodec;requiredNonEmpty", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "key;elementCodec;requiredNonEmpty", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "key;elementCodec;requiredNonEmpty", "a", "b", "c"}, this, $$0);
        }

        public akq<? extends jz<T>> a() {
            return this.a;
        }

        public Codec<T> b() {
            return this.b;
        }

        public boolean c() {
            return this.c;
        }
    }
}

