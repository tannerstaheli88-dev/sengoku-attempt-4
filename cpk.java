/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Sets
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  org.slf4j.Logger
 */
import com.google.common.collect.Sets;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import org.slf4j.Logger;

public class cpk {
    private static final Logger a = LogUtils.getLogger();
    private final cpm b;
    private final Map<akr, cpj> c;
    private final cpl d;

    cpk(cpm $$0, cpl $$1, Map<akr, cpj> $$2) {
        this.b = $$0;
        this.c = $$2;
        this.d = $$1;
    }

    public boolean a(cpl $$0) {
        return $$0.a(this.d);
    }

    public cpl a() {
        return this.d;
    }

    public cpl a(Iterable<akr> $$02) {
        return this.a($$02, (akr $$0) -> a.warn("Unknown feature flag: {}", $$0));
    }

    public cpl a(cpj ... $$0) {
        return cpl.a(this.b, Arrays.asList($$0));
    }

    public cpl a(Iterable<akr> $$0, Consumer<akr> $$1) {
        Set $$2 = Sets.newIdentityHashSet();
        for (akr $$3 : $$0) {
            cpj $$4 = this.c.get($$3);
            if ($$4 == null) {
                $$1.accept($$3);
                continue;
            }
            $$2.add($$4);
        }
        return cpl.a(this.b, $$2);
    }

    public Set<akr> b(cpl $$0) {
        HashSet<akr> $$1 = new HashSet<akr>();
        this.c.forEach(($$2, $$3) -> {
            if ($$0.b((cpj)$$3)) {
                $$1.add((akr)$$2);
            }
        });
        return $$1;
    }

    public Codec<cpl> b() {
        return akr.a.listOf().comapFlatMap($$0 -> {
            HashSet $$1 = new HashSet();
            cpl $$2 = this.a((Iterable<akr>)$$0, $$1::add);
            if (!$$1.isEmpty()) {
                return DataResult.error(() -> "Unknown feature ids: " + String.valueOf($$1), (Object)$$2);
            }
            return DataResult.success((Object)$$2);
        }, $$0 -> List.copyOf(this.b((cpl)$$0)));
    }

    public static class a {
        private final cpm a;
        private int b;
        private final Map<akr, cpj> c = new LinkedHashMap<akr, cpj>();

        public a(String $$0) {
            this.a = new cpm($$0);
        }

        public cpj a(String $$0) {
            return this.a(akr.b($$0));
        }

        public cpj a(akr $$0) {
            cpj $$1;
            cpj $$2;
            if (this.b >= 64) {
                throw new IllegalStateException("Too many feature flags");
            }
            if (($$2 = this.c.put($$0, $$1 = new cpj(this.a, this.b++))) != null) {
                throw new IllegalStateException("Duplicate feature flag " + String.valueOf($$0));
            }
            return $$1;
        }

        public cpk a() {
            cpl $$0 = cpl.a(this.a, this.c.values());
            return new cpk(this.a, $$0, Map.copyOf(this.c));
        }
    }
}

