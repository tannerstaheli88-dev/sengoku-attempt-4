/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonParseException
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.datafixers.util.Either
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.JsonOps
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  it.unimi.dsi.fastutil.ints.IntCollection
 *  it.unimi.dsi.fastutil.ints.IntOpenHashSet
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.Lists;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.datafixers.util.Either;
import com.mojang.datafixers.util.Pair;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.JsonOps;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.ints.IntCollection;
import it.unimi.dsi.fastutil.ints.IntOpenHashSet;
import java.io.BufferedReader;
import java.io.Reader;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class flb
implements aty,
AutoCloseable {
    static final Logger b = LogUtils.getLogger();
    private static final String c = "fonts.json";
    public static final akr a = akr.b("missing");
    private static final akk d = akk.a("font");
    private static final Gson e = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
    private final fld f;
    private final List<ezm> g = new ArrayList<ezm>();
    private final Map<akr, fld> h = new HashMap<akr, fld>();
    private final gqm i;
    @Nullable
    private volatile fld j;

    public flb(gqm $$02) {
        this.i = $$02;
        this.f = ad.a(new fld($$02, a), (? super T $$0) -> $$0.a(List.of(flb.d()), Set.of()));
    }

    private static ezm.a d() {
        return new ezm.a(new fkz(), flc.a.b);
    }

    @Override
    public CompletableFuture<Void> a(aty.a $$0, aue $$12, bnf $$2, bnf $$3, Executor $$4, Executor $$5) {
        $$2.a();
        $$2.b();
        return ((CompletableFuture)this.a($$12, $$4).thenCompose($$0::a)).thenAcceptAsync($$1 -> this.a((d)$$1, $$3), $$5);
    }

    private CompletableFuture<d> a(aue $$0, Executor $$12) {
        ArrayList<CompletableFuture<e>> $$2 = new ArrayList<CompletableFuture<e>>();
        for (Map.Entry<akr, List<auc>> $$3 : d.b($$0).entrySet()) {
            akr $$4 = d.b($$3.getKey());
            $$2.add(CompletableFuture.supplyAsync(() -> {
                List<Pair<a, flo.a>> $$4 = flb.a((List<auc>)((List)$$3.getValue()), $$4);
                e $$52 = new e($$4);
                for (Pair<a, flo.a> $$6 : $$4) {
                    a $$7 = (a)$$6.getFirst();
                    flc.a $$8 = ((flo.a)$$6.getSecond()).b();
                    ((flo.a)$$6.getSecond()).a().b().ifLeft($$5 -> {
                        CompletableFuture<Optional<ezm>> $$6 = this.a($$7, (flo.b)$$5, $$0, $$12);
                        $$52.a($$7, $$8, $$6);
                    }).ifRight($$3 -> $$52.a($$7, $$8, (flo.c)$$3));
                }
                return $$52;
            }, $$12));
        }
        return ad.d($$2).thenCompose($$1 -> {
            List $$2 = $$1.stream().flatMap(e::d).collect(ad.b());
            ezm.a $$32 = flb.d();
            $$2.add(CompletableFuture.completedFuture(Optional.of($$32.a())));
            return ad.d($$2).thenCompose($$3 -> {
                Map<akr, List<ezm.a>> $$4 = this.a((List<e>)$$1);
                CompletableFuture[] $$5 = (CompletableFuture[])$$4.values().stream().map($$2 -> CompletableFuture.runAsync(() -> this.a((List<ezm.a>)$$2, $$32), $$12)).toArray(CompletableFuture[]::new);
                return CompletableFuture.allOf($$5).thenApply($$2 -> {
                    List<ezm> $$3 = $$3.stream().flatMap(Optional::stream).toList();
                    return new d($$4, $$3);
                });
            });
        });
    }

    private CompletableFuture<Optional<ezm>> a(a $$0, flo.b $$1, aue $$2, Executor $$3) {
        return CompletableFuture.supplyAsync(() -> {
            try {
                return Optional.of($$1.load($$2));
            }
            catch (Exception $$3) {
                b.warn("Failed to load builder {}, rejecting", (Object)$$0, (Object)$$3);
                return Optional.empty();
            }
        }, $$3);
    }

    private Map<akr, List<ezm.a>> a(List<e> $$0) {
        HashMap<akr, List<ezm.a>> $$12 = new HashMap<akr, List<ezm.a>>();
        axs<akr, e> $$2 = new axs<akr, e>();
        $$0.forEach($$1 -> $$2.a($$1.a, (e)$$1));
        $$2.a((K $$1, V $$22) -> $$22.a($$12::get).ifPresent($$2 -> $$12.put((akr)$$1, (List<ezm.a>)$$2)));
        return $$12;
    }

    private void a(List<ezm.a> $$0, ezm.a $$12) {
        $$0.add(0, $$12);
        IntOpenHashSet $$2 = new IntOpenHashSet();
        for (ezm.a $$3 : $$0) {
            $$2.addAll((IntCollection)$$3.a().a());
        }
        $$2.forEach($$1 -> {
            ezm.a $$2;
            if ($$1 == 32) {
                return;
            }
            Iterator iterator = Lists.reverse((List)$$0).iterator();
            while (iterator.hasNext() && ($$2 = (ezm.a)iterator.next()).a().a($$1) == null) {
            }
        });
    }

    private static Set<flc> b(fgs $$0) {
        EnumSet<flc> $$1 = EnumSet.noneOf(flc.class);
        if ($$0.P().c().booleanValue()) {
            $$1.add(flc.a);
        }
        if ($$0.Q().c().booleanValue()) {
            $$1.add(flc.b);
        }
        return $$1;
    }

    private void a(d $$0, bnf $$12) {
        $$12.a();
        $$12.a("closing");
        this.j = null;
        this.h.values().forEach(fld::close);
        this.h.clear();
        this.g.forEach(ezm::close);
        this.g.clear();
        Set<flc> $$22 = flb.b(fgo.Q().m);
        $$12.b("reloading");
        $$0.a().forEach(($$1, $$2) -> {
            fld $$3 = new fld(this.i, (akr)$$1);
            $$3.a(Lists.reverse((List)$$2), $$22);
            this.h.put((akr)$$1, $$3);
        });
        this.g.addAll($$0.b);
        $$12.c();
        $$12.b();
        if (!this.h.containsKey(fgo.b)) {
            throw new IllegalStateException("Default font failed to load");
        }
    }

    public void a(fgs $$0) {
        Set<flc> $$1 = flb.b($$0);
        for (fld $$2 : this.h.values()) {
            $$2.a($$1);
        }
    }

    private static List<Pair<a, flo.a>> a(List<auc> $$0, akr $$1) {
        ArrayList<Pair<a, flo.a>> $$2 = new ArrayList<Pair<a, flo.a>>();
        for (auc $$3 : $$0) {
            try {
                BufferedReader $$4 = $$3.e();
                try {
                    JsonElement $$5 = (JsonElement)e.fromJson((Reader)$$4, JsonElement.class);
                    c $$6 = (c)flb$c.a.parse((DynamicOps)JsonOps.INSTANCE, (Object)$$5).getOrThrow(JsonParseException::new);
                    List<flo.a> $$7 = $$6.b;
                    for (int $$8 = $$7.size() - 1; $$8 >= 0; --$$8) {
                        a $$9 = new a($$1, $$3.b(), $$8);
                        $$2.add((Pair<a, flo.a>)Pair.of((Object)$$9, (Object)$$7.get($$8)));
                    }
                }
                finally {
                    if ($$4 == null) continue;
                    ((Reader)$$4).close();
                }
            }
            catch (Exception $$10) {
                b.warn("Unable to load font '{}' in {} in resourcepack: '{}'", new Object[]{$$1, c, $$3.b(), $$10});
            }
        }
        return $$2;
    }

    public fhx a() {
        return new fhx(this::b, false);
    }

    public fhx b() {
        return new fhx(this::b, true);
    }

    private fld a(akr $$0) {
        return this.h.getOrDefault($$0, this.f);
    }

    private fld b(akr $$0) {
        fld $$2;
        fld $$1 = this.j;
        if ($$1 != null && $$0.equals($$1.a())) {
            return $$1;
        }
        this.j = $$2 = this.a($$0);
        return $$2;
    }

    @Override
    public void close() {
        this.h.values().forEach(fld::close);
        this.g.forEach(ezm::close);
        this.f.close();
    }

    record a(akr a, String b, int c) {
        @Override
        public String toString() {
            return "(" + String.valueOf(this.a) + ": builder #" + this.c + " from pack " + this.b + ")";
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "fontId;pack;index", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "fontId;pack;index", "a", "b", "c"}, this, $$0);
        }
    }

    static final class d
    extends Record {
        private final Map<akr, List<ezm.a>> a;
        final List<ezm> b;

        d(Map<akr, List<ezm.a>> $$0, List<ezm> $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{d.class, "fontSets;allProviders", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{d.class, "fontSets;allProviders", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{d.class, "fontSets;allProviders", "a", "b"}, this, $$0);
        }

        public Map<akr, List<ezm.a>> a() {
            return this.a;
        }

        public List<ezm> b() {
            return this.b;
        }
    }

    static final class c
    extends Record {
        final List<flo.a> b;
        public static final Codec<c> a = RecordCodecBuilder.create($$0 -> $$0.group((App)flo.a.a.listOf().fieldOf("providers").forGetter(c::a)).apply((Applicative)$$0, c::new));

        private c(List<flo.a> $$0) {
            this.b = $$0;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "providers", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "providers", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "providers", "b"}, this, $$0);
        }

        public List<flo.a> a() {
            return this.b;
        }
    }

    static final class e
    extends Record
    implements axs.a<akr> {
        final akr a;
        private final List<b> b;
        private final Set<akr> c;

        public e(akr $$0) {
            this($$0, new ArrayList<b>(), new HashSet<akr>());
        }

        private e(akr $$0, List<b> $$1, Set<akr> $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }

        public void a(a $$0, flc.a $$1, flo.c $$2) {
            this.b.add(new b($$0, $$1, (Either<CompletableFuture<Optional<ezm>>, akr>)Either.right((Object)$$2.a())));
            this.c.add($$2.a());
        }

        public void a(a $$0, flc.a $$1, CompletableFuture<Optional<ezm>> $$2) {
            this.b.add(new b($$0, $$1, (Either<CompletableFuture<Optional<ezm>>, akr>)Either.left($$2)));
        }

        private Stream<CompletableFuture<Optional<ezm>>> d() {
            return this.b.stream().flatMap($$0 -> $$0.c.left().stream());
        }

        public Optional<List<ezm.a>> a(Function<akr, List<ezm.a>> $$0) {
            ArrayList $$1 = new ArrayList();
            for (b $$2 : this.b) {
                Optional<List<ezm.a>> $$3 = $$2.a($$0);
                if ($$3.isPresent()) {
                    $$1.addAll($$3.get());
                    continue;
                }
                return Optional.empty();
            }
            return Optional.of($$1);
        }

        @Override
        public void a(Consumer<akr> $$0) {
            this.c.forEach($$0);
        }

        @Override
        public void b(Consumer<akr> $$0) {
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{e.class, "fontId;builders;dependencies", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{e.class, "fontId;builders;dependencies", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{e.class, "fontId;builders;dependencies", "a", "b", "c"}, this, $$0);
        }

        public akr a() {
            return this.a;
        }

        public List<b> b() {
            return this.b;
        }

        public Set<akr> c() {
            return this.c;
        }
    }

    static final class b
    extends Record {
        private final a a;
        private final flc.a b;
        final Either<CompletableFuture<Optional<ezm>>, akr> c;

        b(a $$0, flc.a $$1, Either<CompletableFuture<Optional<ezm>>, akr> $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }

        public Optional<List<ezm.a>> a(Function<akr, List<ezm.a>> $$0) {
            return (Optional)this.c.map($$02 -> ((Optional)$$02.join()).map($$0 -> List.of(new ezm.a((ezm)$$0, this.b))), $$1 -> {
                List $$2 = (List)$$0.apply((akr)$$1);
                if ($$2 == null) {
                    b.warn("Can't find font {} referenced by builder {}, either because it's missing, failed to load or is part of loading cycle", $$1, (Object)this.a);
                    return Optional.empty();
                }
                return Optional.of($$2.stream().map(this::a).toList());
            });
        }

        private ezm.a a(ezm.a $$0) {
            return new ezm.a($$0.a(), this.b.a($$0.b()));
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "id;filter;result", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "id;filter;result", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "id;filter;result", "a", "b", "c"}, this, $$0);
        }

        public a a() {
            return this.a;
        }

        public flc.a b() {
            return this.b;
        }

        public Either<CompletableFuture<Optional<ezm>>, akr> c() {
            return this.c;
        }
    }
}

