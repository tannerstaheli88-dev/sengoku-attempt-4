/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
import com.mojang.logging.LogUtils;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.slf4j.Logger;

public class gqg {
    public static final Set<atd<?>> a = Set.of(grw.a);
    private static final Logger b = LogUtils.getLogger();
    private final akr c;
    private final int d;
    private final int e;
    private final int f;

    public gqg(akr $$0, int $$1, int $$2, int $$3) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
        this.f = $$3;
    }

    public static gqg a(gqk $$0) {
        return new gqg($$0.g(), $$0.h(), $$0.i(), $$0.j());
    }

    public a a(List<gqf> $$02, int $$1, Executor $$2) {
        CompletableFuture<Object> $$21;
        int $$12;
        int $$3 = this.d;
        gqi<gqf> $$4 = new gqi<gqf>($$3, $$3, $$1);
        int $$5 = Integer.MAX_VALUE;
        int $$6 = 1 << $$1;
        for (gqf $$7 : $$02) {
            $$5 = Math.min($$5, Math.min($$7.a(), $$7.b()));
            int $$8 = Math.min(Integer.lowestOneBit($$7.a()), Integer.lowestOneBit($$7.b()));
            if ($$8 < $$6) {
                b.warn("Texture {} with size {}x{} limits mip level from {} to {}", new Object[]{$$7.c(), $$7.a(), $$7.b(), ayo.f($$6), ayo.f($$8)});
                $$6 = $$8;
            }
            $$4.a($$7);
        }
        int $$9 = Math.min($$5, $$6);
        int $$10 = ayo.f($$9);
        if ($$10 < $$1) {
            b.warn("{}: dropping miplevel from {} to {}, because of minimum power of two: {}", new Object[]{this.c, $$1, $$10, $$9});
            int $$11 = $$10;
        } else {
            $$12 = $$1;
        }
        try {
            $$4.c();
        }
        catch (gqj $$13) {
            o $$14 = o.a($$13, "Stitching");
            p $$15 = $$14.a("Stitcher");
            $$15.a("Sprites", $$13.a().stream().map($$0 -> String.format(Locale.ROOT, "%s[%dx%d]", $$0.c(), $$0.a(), $$0.b())).collect(Collectors.joining(",")));
            $$15.a("Max Texture Size", $$3);
            throw new z($$14);
        }
        int $$16 = Math.max($$4.a(), this.e);
        int $$17 = Math.max($$4.b(), this.f);
        Map<akr, gql> $$18 = this.a($$4, $$16, $$17);
        gql $$19 = $$18.get(gqb.b());
        if ($$12 > 0) {
            CompletableFuture<Void> $$20 = CompletableFuture.runAsync(() -> $$18.values().forEach($$1 -> $$1.e().a($$12)), $$2);
        } else {
            $$21 = CompletableFuture.completedFuture(null);
        }
        return new a($$16, $$17, $$12, $$19, $$18, $$21);
    }

    public static CompletableFuture<List<gqf>> a(gqo $$02, List<Function<gqo, gqf>> $$1, Executor $$22) {
        List<CompletableFuture> $$3 = $$1.stream().map($$2 -> CompletableFuture.supplyAsync(() -> (gqf)$$2.apply($$02), $$22)).toList();
        return ad.d($$3).thenApply($$0 -> $$0.stream().filter(Objects::nonNull).toList());
    }

    public CompletableFuture<a> a(aue $$0, akr $$1, int $$2, Executor $$3) {
        return this.a($$0, $$1, $$2, $$3, a);
    }

    public CompletableFuture<a> a(aue $$0, akr $$1, int $$22, Executor $$3, Collection<atd<?>> $$4) {
        gqo $$5 = gqo.create($$4);
        return ((CompletableFuture)CompletableFuture.supplyAsync(() -> gqq.a($$0, $$1).a($$0), $$3).thenCompose($$2 -> gqg.a($$5, $$2, $$3))).thenApply($$2 -> this.a((List<gqf>)$$2, $$22, $$3));
    }

    private Map<akr, gql> a(gqi<gqf> $$0, int $$1, int $$2) {
        HashMap<akr, gql> $$32 = new HashMap<akr, gql>();
        $$0.a(($$3, $$4, $$5) -> $$32.put($$3.c(), new gql(this.c, (gqf)$$3, $$1, $$2, $$4, $$5)));
        return $$32;
    }

    public record a(int a, int b, int c, gql d, Map<akr, gql> e, CompletableFuture<Void> f) {
        private final int a;
        private final int b;
        private final int c;
        private final gql d;
        private final Map<akr, gql> e;
        private final CompletableFuture<Void> f;

        public CompletableFuture<a> a() {
            return this.f.thenApply($$0 -> this);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "width;height;mipLevel;missing;regions;readyForUpload", "a", "b", "c", "d", "e", "f"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "width;height;mipLevel;missing;regions;readyForUpload", "a", "b", "c", "d", "e", "f"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "width;height;mipLevel;missing;regions;readyForUpload", "a", "b", "c", "d", "e", "f"}, this, $$0);
        }

        public int b() {
            return this.a;
        }

        public int c() {
            return this.b;
        }

        public int d() {
            return this.c;
        }

        public gql e() {
            return this.d;
        }

        public Map<akr, gql> f() {
            return this.e;
        }

        public CompletableFuture<Void> g() {
            return this.f;
        }
    }
}

