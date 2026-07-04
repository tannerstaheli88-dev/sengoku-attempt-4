/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2ObjectArrayMap;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.invoke.LambdaMetafactory;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class atv
implements aue {
    static final Logger c = LogUtils.getLogger();
    protected final List<d> a = Lists.newArrayList();
    private final ass d;
    private final String e;

    public atv(ass $$0, String $$1) {
        this.d = $$0;
        this.e = $$1;
    }

    public void a(asq $$0) {
        this.a($$0.b(), $$0, null);
    }

    public void a(asq $$0, Predicate<akr> $$1) {
        this.a($$0.b(), $$0, $$1);
    }

    public void a(String $$0, Predicate<akr> $$1) {
        this.a($$0, null, $$1);
    }

    private void a(String $$0, @Nullable asq $$1, @Nullable Predicate<akr> $$2) {
        this.a.add(new d($$0, $$1, $$2));
    }

    @Override
    public Set<String> a() {
        return ImmutableSet.of((Object)this.e);
    }

    @Override
    public Optional<auc> getResource(akr $$0) {
        for (int $$1 = this.a.size() - 1; $$1 >= 0; --$$1) {
            atw<InputStream> $$4;
            d $$2 = this.a.get($$1);
            asq $$3 = $$2.b;
            if ($$3 != null && ($$4 = $$3.a(this.d, $$0)) != null) {
                atw<aug> $$5 = this.a($$0, $$1);
                return Optional.of(atv.a($$3, $$0, $$4, $$5));
            }
            if (!$$2.a($$0)) continue;
            c.warn("Resource {} not found, but was filtered by pack {}", (Object)$$0, (Object)$$2.a);
            return Optional.empty();
        }
        return Optional.empty();
    }

    private static auc a(asq $$0, akr $$1, atw<InputStream> $$2, atw<aug> $$3) {
        return new auc($$0, atv.a($$1, $$0, $$2), $$3);
    }

    private static atw<InputStream> a(akr $$0, asq $$1, atw<InputStream> $$2) {
        if (c.isDebugEnabled()) {
            return () -> new c((InputStream)$$2.get(), $$0, $$1.b());
        }
        return $$2;
    }

    @Override
    public List<auc> a(akr $$0) {
        akr $$1 = atv.d($$0);
        ArrayList<auc> $$2 = new ArrayList<auc>();
        boolean $$3 = false;
        String $$4 = null;
        for (int $$5 = this.a.size() - 1; $$5 >= 0; --$$5) {
            atw<InputStream> $$8;
            d $$6 = this.a.get($$5);
            asq $$7 = $$6.b;
            if ($$7 != null && ($$8 = $$7.a(this.d, $$0)) != null) {
                atw<aug> $$10;
                if ($$3) {
                    atw<aug> $$9 = aug.b;
                } else {
                    $$10 = () -> {
                        atw<InputStream> $$2 = $$7.a(this.d, $$1);
                        return $$2 != null ? atv.b($$2) : aug.a;
                    };
                }
                $$2.add(new auc($$7, $$8, $$10));
            }
            if ($$6.a($$0)) {
                $$4 = $$6.a;
                break;
            }
            if (!$$6.a($$1)) continue;
            $$3 = true;
        }
        if ($$2.isEmpty() && $$4 != null) {
            c.warn("Resource {} not found, but was filtered by pack {}", (Object)$$0, $$4);
        }
        return Lists.reverse($$2);
    }

    private static boolean b(akr $$0) {
        return $$0.a().endsWith(".mcmeta");
    }

    private static akr c(akr $$0) {
        String $$1 = $$0.a().substring(0, $$0.a().length() - ".mcmeta".length());
        return $$0.e($$1);
    }

    static akr d(akr $$0) {
        return $$0.e($$0.a() + ".mcmeta");
    }

    @Override
    public Map<akr, auc> b(String $$0, Predicate<akr> $$1) {
        final class A
        extends Record {
            final asq a;
            final atw<InputStream> b;
            final int c;

            A(asq $$0, atw<InputStream> $$1, int $$2) {
                this.a = $$0;
                this.b = $$1;
                this.c = $$2;
            }

            @Override
            public final String toString() {
                return ObjectMethods.bootstrap("toString", new MethodHandle[]{A.class, "packResources;resource;packIndex", "a", "b", "c"}, this);
            }

            @Override
            public final int hashCode() {
                return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{A.class, "packResources;resource;packIndex", "a", "b", "c"}, this);
            }

            @Override
            public final boolean equals(Object $$0) {
                return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{A.class, "packResources;resource;packIndex", "a", "b", "c"}, this, $$0);
            }

            public asq a() {
                return this.a;
            }

            public atw<InputStream> b() {
                return this.b;
            }

            public int c() {
                return this.c;
            }
        }
        HashMap<akr, A> $$22 = new HashMap<akr, A>();
        HashMap $$32 = new HashMap();
        int $$4 = this.a.size();
        for (int $$52 = 0; $$52 < $$4; ++$$52) {
            d $$62 = this.a.get($$52);
            $$62.a($$22.keySet());
            $$62.a($$32.keySet());
            asq $$7 = $$62.b;
            if ($$7 == null) continue;
            int $$8 = $$52;
            $$7.a(this.d, this.e, $$0, ($$5, $$6) -> {
                if (atv.b($$5)) {
                    if ($$1.test(atv.c($$5))) {
                        $$32.put($$5, new A($$7, (atw<InputStream>)$$6, $$8));
                    }
                } else if ($$1.test((akr)$$5)) {
                    $$22.put((akr)$$5, new A($$7, (atw<InputStream>)$$6, $$8));
                }
            });
        }
        TreeMap $$9 = Maps.newTreeMap();
        $$22.forEach(($$2, $$3) -> {
            atw<aug> $$7;
            akr $$4 = atv.d($$2);
            A $$5 = (A)$$32.get($$4);
            if ($$5 != null && $$5.c >= $$3.c) {
                atw<aug> $$6 = atv.a($$5.b);
            } else {
                $$7 = aug.b;
            }
            $$9.put($$2, atv.a($$3.a, $$2, $$3.b, $$7));
        });
        return $$9;
    }

    private atw<aug> a(akr $$0, int $$1) {
        return () -> {
            akr $$2 = atv.d($$0);
            for (int $$3 = this.a.size() - 1; $$3 >= $$1; --$$3) {
                atw<InputStream> $$6;
                d $$4 = this.a.get($$3);
                asq $$5 = $$4.b;
                if ($$5 != null && ($$6 = $$5.a(this.d, $$2)) != null) {
                    return atv.b($$6);
                }
                if ($$4.a($$2)) break;
            }
            return aug.a;
        };
    }

    private static atw<aug> a(atw<InputStream> $$0) {
        return () -> atv.b($$0);
    }

    private static aug b(atw<InputStream> $$0) throws IOException {
        try (InputStream $$1 = $$0.get();){
            aug aug2 = aug.a($$1);
            return aug2;
        }
    }

    private static void a(d $$0, Map<akr, b> $$1) {
        for (b $$2 : $$1.values()) {
            if ($$0.a($$2.a)) {
                $$2.c.clear();
                continue;
            }
            if (!$$0.a($$2.b())) continue;
            $$2.d.clear();
        }
    }

    private void a(d $$0, String $$1, Predicate<akr> $$2, Map<akr, b> $$32) {
        asq $$42 = $$0.b;
        if ($$42 == null) {
            return;
        }
        $$42.a(this.d, this.e, $$1, ($$3, $$4) -> {
            if (atv.b($$3)) {
                akr $$5 = atv.c($$3);
                if (!$$2.test($$5)) {
                    return;
                }
                $$1.computeIfAbsent($$5, (Function<akr, b>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, <init>(akr ), (Lakr;)Latv$b;)()).d.put($$42, (atw<InputStream>)$$4);
            } else {
                if (!$$2.test((akr)$$3)) {
                    return;
                }
                $$1.computeIfAbsent($$3, (Function<akr, b>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, <init>(akr ), (Lakr;)Latv$b;)()).c.add(new e($$42, (atw<InputStream>)$$4));
            }
        });
    }

    @Override
    public Map<akr, List<auc>> c(String $$0, Predicate<akr> $$1) {
        HashMap $$2 = Maps.newHashMap();
        for (d $$3 : this.a) {
            atv.a($$3, $$2);
            this.a($$3, $$0, $$1, $$2);
        }
        TreeMap $$4 = Maps.newTreeMap();
        for (b $$5 : $$2.values()) {
            if ($$5.c.isEmpty()) continue;
            ArrayList<auc> $$6 = new ArrayList<auc>();
            for (e $$7 : $$5.c) {
                asq $$8 = $$7.a;
                atw<InputStream> $$9 = $$5.d.get($$8);
                atw<aug> $$10 = $$9 != null ? atv.a($$9) : aug.b;
                $$6.add(atv.a($$8, $$5.a, $$7.b, $$10));
            }
            $$4.put($$5.a, $$6);
        }
        return $$4;
    }

    @Override
    public Stream<asq> b() {
        return this.a.stream().map($$0 -> $$0.b).filter(Objects::nonNull);
    }

    static final class d
    extends Record {
        final String a;
        @Nullable
        final asq b;
        @Nullable
        private final Predicate<akr> c;

        d(String $$0, @Nullable asq $$1, @Nullable Predicate<akr> $$2) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
        }

        public void a(Collection<akr> $$0) {
            if (this.c != null) {
                $$0.removeIf(this.c);
            }
        }

        public boolean a(akr $$0) {
            return this.c != null && this.c.test($$0);
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{d.class, "name;resources;filter", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{d.class, "name;resources;filter", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{d.class, "name;resources;filter", "a", "b", "c"}, this, $$0);
        }

        public String a() {
            return this.a;
        }

        @Nullable
        public asq b() {
            return this.b;
        }

        @Nullable
        public Predicate<akr> c() {
            return this.c;
        }
    }

    static final class b
    extends Record {
        final akr a;
        private final akr b;
        final List<e> c;
        final Map<asq, atw<InputStream>> d;

        b(akr $$0) {
            this($$0, atv.d($$0), new ArrayList<e>(), (Map<asq, atw<InputStream>>)new Object2ObjectArrayMap());
        }

        private b(akr $$0, akr $$1, List<e> $$2, Map<asq, atw<InputStream>> $$3) {
            this.a = $$0;
            this.b = $$1;
            this.c = $$2;
            this.d = $$3;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "fileLocation;metadataLocation;fileSources;metaSources", "a", "b", "c", "d"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "fileLocation;metadataLocation;fileSources;metaSources", "a", "b", "c", "d"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "fileLocation;metadataLocation;fileSources;metaSources", "a", "b", "c", "d"}, this, $$0);
        }

        public akr a() {
            return this.a;
        }

        public akr b() {
            return this.b;
        }

        public List<e> c() {
            return this.c;
        }

        public Map<asq, atw<InputStream>> d() {
            return this.d;
        }
    }

    static final class e
    extends Record {
        final asq a;
        final atw<InputStream> b;

        e(asq $$0, atw<InputStream> $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{e.class, "source;resource", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{e.class, "source;resource", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{e.class, "source;resource", "a", "b"}, this, $$0);
        }

        public asq a() {
            return this.a;
        }

        public atw<InputStream> b() {
            return this.b;
        }
    }

    static class c
    extends FilterInputStream {
        private final Supplier<String> a;
        private boolean b;

        public c(InputStream $$0, akr $$1, String $$2) {
            super($$0);
            Exception $$3 = new Exception("Stacktrace");
            this.a = () -> {
                StringWriter $$3 = new StringWriter();
                $$3.printStackTrace(new PrintWriter($$3));
                return "Leaked resource: '" + String.valueOf($$1) + "' loaded from pack: '" + $$2 + "'\n" + String.valueOf($$3);
            };
        }

        @Override
        public void close() throws IOException {
            super.close();
            this.b = true;
        }

        protected void finalize() throws Throwable {
            if (!this.b) {
                c.warn("{}", (Object)this.a.get());
            }
            super.finalize();
        }
    }
}

