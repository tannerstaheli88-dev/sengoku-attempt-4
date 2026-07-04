/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Splitter
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.Sets
 *  com.google.gson.JsonElement
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.base.Splitter;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Sets;
import com.google.gson.JsonElement;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Collection;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class gso {
    private static final Logger c = LogUtils.getLogger();
    static final int a = -1;
    private static final int d = 0;
    public static final akk b = akk.a("blockstates");
    private static final Splitter e = Splitter.on((char)',');
    private static final Splitter f = Splitter.on((char)'=').limit(2);
    private static final dtd<dfy, dtc> g = new dtd.a(dga.a).a(new duf[]{dtt.a("map")}).a(dfy::o, dtc::new);
    private static final Map<akr, dtd<dfy, dtc>> h = Map.of(akr.b("item_frame"), g, akr.b("glow_item_frame"), g);
    private final Map<akr, List<b>> i;
    private final bnf j;
    private final fhq k;
    private final BiConsumer<gsu, gsy> l;
    private int m = 1;
    private final Object2IntMap<dtc> n = (Object2IntMap)ad.a(new Object2IntOpenHashMap(), (? super T $$0) -> $$0.defaultReturnValue(-1));
    private final c o;
    private final ggc.a p = new ggc.a();

    public gso(Map<akr, List<b>> $$02, bnf $$1, gsy $$2, fhq $$3, BiConsumer<gsu, gsy> $$4) {
        this.i = $$02;
        this.j = $$1;
        this.k = $$3;
        this.l = $$4;
        d $$5 = new d(List.of($$2), List.of());
        this.o = new c($$2, () -> $$5);
    }

    public void a() {
        this.j.a("static_definitions");
        h.forEach(this::a);
        this.j.b("blocks");
        for (dfy $$0 : lt.e) {
            this.a($$0.s().h().a(), $$0.l());
        }
        this.j.c();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(akr $$02, dtd<dfy, dtc> $$12) {
        this.p.a($$12);
        List<duf<?>> $$22 = List.copyOf(this.k.a($$12.c()));
        ImmutableList<dtc> $$32 = $$12.a();
        HashMap<gsu, dtc> $$42 = new HashMap<gsu, dtc>();
        $$32.forEach($$2 -> $$42.put(gfs.a($$02, $$2), (dtc)$$2));
        HashMap $$5 = new HashMap();
        akr $$6 = b.a($$02);
        try {
            for (b $$7 : this.i.getOrDefault($$6, List.of())) {
                ggo $$11;
                ggc $$82 = $$7.a($$02, this.p);
                IdentityHashMap $$92 = new IdentityHashMap();
                if ($$82.c()) {
                    ggo $$10 = $$82.d();
                    $$32.forEach($$3 -> $$92.put($$3, new c($$10, () -> gso$d.a($$3, $$10, $$22))));
                } else {
                    $$11 = null;
                }
                $$82.a().forEach(($$8, $$9) -> {
                    try {
                        $$32.stream().filter(gso.a($$12, $$8)).forEach($$5 -> {
                            akr $$6 = $$92.put($$5, new c((gsy)$$9, () -> gso$d.a($$5, $$9, $$22)));
                            if ($$6 != null && $$6.a != $$11) {
                                $$92.put($$5, this.o);
                                throw new RuntimeException("Overlapping definition with: " + (String)$$82.a().entrySet().stream().filter($$1 -> $$1.getValue() == $$0.a).findFirst().get().getKey());
                            }
                        });
                    }
                    catch (Exception $$10) {
                        c.warn("Exception loading blockstate definition: '{}' in resourcepack: '{}' for variant: '{}': {}", new Object[]{$$6, $$7.a, $$8, $$10.getMessage()});
                    }
                });
                $$5.putAll($$92);
            }
        }
        catch (a $$13) {
            c.warn("{}", (Object)$$13.getMessage());
        }
        catch (Exception $$15) {
            c.warn("Exception loading blockstate definition: '{}'", (Object)$$6, (Object)$$15);
        }
        finally {
            HashMap<d, Set> $$14 = new HashMap<d, Set>();
            $$42.forEach(($$3, $$4) -> {
                c $$5 = (c)$$5.get($$4);
                if ($$5 == null) {
                    c.warn("Exception loading blockstate definition: '{}' missing model for variant: '{}'", (Object)$$6, $$3);
                    $$5 = this.o;
                }
                this.l.accept((gsu)$$3, $$5.a);
                try {
                    d $$6 = $$5.b().get();
                    $$14.computeIfAbsent($$6, $$0 -> Sets.newIdentityHashSet()).add($$4);
                }
                catch (Exception $$7) {
                    c.warn("Exception evaluating model definition: '{}'", $$3, (Object)$$7);
                }
            });
            $$14.forEach(($$0, $$1) -> {
                Iterator $$2 = $$1.iterator();
                while ($$2.hasNext()) {
                    dtc $$3 = (dtc)$$2.next();
                    if ($$3.l() == dmf.c) continue;
                    $$2.remove();
                    this.n.put((Object)$$3, 0);
                }
                if ($$1.size() > 1) {
                    this.a((Iterable<dtc>)$$1);
                }
            });
        }
    }

    private static Predicate<dtc> a(dtd<dfy, dtc> $$0, String $$1) {
        HashMap $$22 = new HashMap();
        for (String $$3 : e.split((CharSequence)$$1)) {
            Iterator $$4 = f.split((CharSequence)$$3).iterator();
            if (!$$4.hasNext()) continue;
            String $$5 = (String)$$4.next();
            duf<?> $$6 = $$0.a($$5);
            if ($$6 != null && $$4.hasNext()) {
                String $$7 = (String)$$4.next();
                Object $$8 = gso.a($$6, $$7);
                if ($$8 != null) {
                    $$22.put($$6, $$8);
                    continue;
                }
                throw new RuntimeException("Unknown value: '" + $$7 + "' for blockstate property: '" + $$5 + "' " + String.valueOf($$6.a()));
            }
            if ($$5.isEmpty()) continue;
            throw new RuntimeException("Unknown blockstate property: '" + $$5 + "'");
        }
        dfy $$9 = $$0.c();
        return $$2 -> {
            if ($$2 == null || !$$2.a($$9)) {
                return false;
            }
            for (Map.Entry $$3 : $$22.entrySet()) {
                if (Objects.equals($$2.c((duf)$$3.getKey()), $$3.getValue())) continue;
                return false;
            }
            return true;
        };
    }

    @Nullable
    static <T extends Comparable<T>> T a(duf<T> $$0, String $$1) {
        return (T)((Comparable)$$0.b($$1).orElse(null));
    }

    private void a(Iterable<dtc> $$0) {
        int $$12 = this.m++;
        $$0.forEach($$1 -> this.n.put($$1, $$12));
    }

    public Object2IntMap<dtc> b() {
        return this.n;
    }

    record d(List<gsy> a, List<Object> b) {
        public static d a(dtc $$0, ggo $$1, Collection<duf<?>> $$22) {
            dtd<dfy, dtc> $$3 = $$0.b().l();
            List<gsy> $$4 = $$1.a().stream().filter($$2 -> $$2.a($$3).test($$0)).map(ggq::a).collect(Collectors.toUnmodifiableList());
            List<Object> $$5 = gso$d.a($$0, $$22);
            return new d($$4, $$5);
        }

        public static d a(dtc $$0, gsy $$1, Collection<duf<?>> $$2) {
            List<Object> $$3 = gso$d.a($$0, $$2);
            return new d(List.of($$1), $$3);
        }

        private static List<Object> a(dtc $$0, Collection<duf<?>> $$1) {
            return $$1.stream().map($$0::c).collect(Collectors.toUnmodifiableList());
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{d.class, "models;coloringValues", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{d.class, "models;coloringValues", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{d.class, "models;coloringValues", "a", "b"}, this, $$0);
        }
    }

    static final class c
    extends Record {
        final gsy a;
        private final Supplier<d> b;

        c(gsy $$0, Supplier<d> $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{c.class, "model;key", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{c.class, "model;key", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{c.class, "model;key", "a", "b"}, this, $$0);
        }

        public gsy a() {
            return this.a;
        }

        public Supplier<d> b() {
            return this.b;
        }
    }

    public static final class b
    extends Record {
        final String a;
        private final JsonElement b;

        public b(String $$0, JsonElement $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        ggc a(akr $$0, ggc.a $$1) {
            try {
                return ggc.a($$1, this.b);
            }
            catch (Exception $$2) {
                throw new a(String.format(Locale.ROOT, "Exception loading blockstate definition: '%s' in resourcepack: '%s': %s", $$0, this.a, $$2.getMessage()));
            }
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{b.class, "source;data", "a", "b"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{b.class, "source;data", "a", "b"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{b.class, "source;data", "a", "b"}, this, $$0);
        }

        public String a() {
            return this.a;
        }

        public JsonElement b() {
            return this.b;
        }
    }

    static class a
    extends RuntimeException {
        public a(String $$0) {
            super($$0);
        }
    }
}

