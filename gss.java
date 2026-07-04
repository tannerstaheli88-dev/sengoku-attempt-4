/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.annotations.VisibleForTesting
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.annotations.VisibleForTesting;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.StringReader;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class gss {
    public static final gsq a = new gsq(gqk.e, akr.b("block/fire_0"));
    public static final gsq b = new gsq(gqk.e, akr.b("block/fire_1"));
    public static final gsq c = new gsq(gqk.e, akr.b("block/lava_flow"));
    public static final gsq d = new gsq(gqk.e, akr.b("block/water_flow"));
    public static final gsq e = new gsq(gqk.e, akr.b("block/water_overlay"));
    public static final gsq f = new gsq(gfo.c, akr.b("entity/banner_base"));
    public static final gsq g = new gsq(gfo.d, akr.b("entity/shield_base"));
    public static final gsq h = new gsq(gfo.d, akr.b("entity/shield_base_nopattern"));
    public static final int i = 10;
    public static final List<akr> j = IntStream.range(0, 10).mapToObj($$0 -> akr.b("block/destroy_stage_" + $$0)).collect(Collectors.toList());
    public static final List<akr> k = j.stream().map($$02 -> $$02.a($$0 -> "textures/" + $$0 + ".png")).collect(Collectors.toList());
    public static final List<gfh> l = k.stream().map(gfh::s).collect(Collectors.toList());
    private static final Logger s = LogUtils.getLogger();
    private static final String t = "builtin/";
    private static final String u = "builtin/generated";
    private static final String v = "builtin/entity";
    private static final String w = "missing";
    public static final akr m = akr.b("builtin/missing");
    public static final gsu n = new gsu(m, "missing");
    public static final akk o = akk.a("models");
    @VisibleForTesting
    public static final String p = ("{    'textures': {       'particle': '" + gqb.b().a() + "',       'missingno': '" + gqb.b().a() + "'    },    'elements': [         {  'from': [ 0, 0, 0 ],            'to': [ 16, 16, 16 ],            'faces': {                'down':  { 'uv': [ 0, 0, 16, 16 ], 'cullface': 'down',  'texture': '#missingno' },                'up':    { 'uv': [ 0, 0, 16, 16 ], 'cullface': 'up',    'texture': '#missingno' },                'north': { 'uv': [ 0, 0, 16, 16 ], 'cullface': 'north', 'texture': '#missingno' },                'south': { 'uv': [ 0, 0, 16, 16 ], 'cullface': 'south', 'texture': '#missingno' },                'west':  { 'uv': [ 0, 0, 16, 16 ], 'cullface': 'west',  'texture': '#missingno' },                'east':  { 'uv': [ 0, 0, 16, 16 ], 'cullface': 'east',  'texture': '#missingno' }            }        }    ]}").replace('\'', '\"');
    private static final Map<String, String> x = Map.of("missing", p);
    public static final ggb q = ad.a(ggb.a("{\"gui_light\": \"front\"}"), $$0 -> {
        $$0.c = "generation marker";
    });
    public static final ggb r = ad.a(ggb.a("{\"gui_light\": \"side\"}"), $$0 -> {
        $$0.c = "block entity marker";
    });
    static final gge y = new gge();
    private final Map<akr, ggb> z;
    private final Set<akr> A = new HashSet<akr>();
    private final Map<akr, gsy> B = new HashMap<akr, gsy>();
    final Map<a, gsm> C = new HashMap<a, gsm>();
    private final Map<gsu, gsy> D = new HashMap<gsu, gsy>();
    private final Map<gsu, gsm> E = new HashMap<gsu, gsm>();
    private final gsy F;
    private final Object2IntMap<dtc> G;

    public gss(fhq $$02, bnf $$1, Map<akr, ggb> $$2, Map<akr, List<gso.b>> $$3) {
        this.z = $$2;
        $$1.a("missing_model");
        try {
            this.F = this.c(m);
            this.b(n, this.F);
        }
        catch (IOException $$4) {
            s.error("Error loading missing model, should never happen :(", (Throwable)$$4);
            throw new RuntimeException($$4);
        }
        gso $$5 = new gso($$3, $$1, this.F, $$02, this::a);
        $$5.a();
        this.G = $$5.b();
        $$1.b("items");
        for (akr $$6 : lt.g.f()) {
            this.b($$6);
        }
        $$1.b("special");
        this.a(glh.i);
        this.a(glh.j);
        this.D.values().forEach($$0 -> $$0.a(this::a));
        $$1.c();
    }

    public void a(c $$0) {
        this.D.forEach(($$1, $$2) -> {
            gsm $$3 = null;
            try {
                $$3 = new b($$0, (gsu)$$1).a((gsy)$$2, (gsv)gsn.a);
            }
            catch (Exception $$4) {
                s.warn("Unable to bake model: '{}': {}", $$1, (Object)$$4);
            }
            if ($$3 != null) {
                this.E.put((gsu)$$1, $$3);
            }
        });
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    gsy a(akr $$0) {
        if (this.B.containsKey($$0)) {
            return this.B.get($$0);
        }
        if (this.A.contains($$0)) {
            throw new IllegalStateException("Circular reference while loading " + String.valueOf($$0));
        }
        this.A.add($$0);
        while (!this.A.isEmpty()) {
            akr $$1 = this.A.iterator().next();
            try {
                if (this.B.containsKey($$1)) continue;
                ggb $$2 = this.c($$1);
                this.B.put($$1, $$2);
                this.A.addAll($$2.f());
            }
            catch (Exception $$3) {
                s.warn("Unable to load model: '{}' referenced from: {}: {}", new Object[]{$$1, $$0, $$3});
                this.B.put($$1, this.F);
            }
            finally {
                this.A.remove($$1);
            }
        }
        return this.B.getOrDefault($$0, this.F);
    }

    private void b(akr $$0) {
        gsu $$1 = gsu.a($$0);
        akr $$2 = $$0.f("item/");
        gsy $$3 = this.a($$2);
        this.a($$1, $$3);
    }

    private void a(gsu $$0) {
        akr $$1 = $$0.b().f("item/");
        gsy $$2 = this.a($$1);
        this.a($$0, $$2);
    }

    private void a(gsu $$0, gsy $$1) {
        for (akr $$2 : $$1.f()) {
            this.a($$2);
        }
        this.b($$0, $$1);
    }

    private void b(gsu $$0, gsy $$1) {
        this.D.put($$0, $$1);
    }

    private ggb c(akr $$0) throws IOException {
        String $$1 = $$0.a();
        if (u.equals($$1)) {
            return q;
        }
        if (v.equals($$1)) {
            return r;
        }
        if ($$1.startsWith(t)) {
            String $$2 = $$1.substring(t.length());
            String $$3 = x.get($$2);
            if ($$3 == null) {
                throw new FileNotFoundException($$0.toString());
            }
            StringReader $$4 = new StringReader($$3);
            ggb $$5 = ggb.a($$4);
            $$5.c = $$0.toString();
            return $$5;
        }
        akr $$6 = o.a($$0);
        ggb $$7 = this.z.get($$6);
        if ($$7 == null) {
            throw new FileNotFoundException($$6.toString());
        }
        $$7.c = $$0.toString();
        return $$7;
    }

    public Map<gsu, gsm> a() {
        return this.E;
    }

    public Object2IntMap<dtc> b() {
        return this.G;
    }

    @FunctionalInterface
    public static interface c {
        public gql get(gsu var1, gsq var2);
    }

    class b
    implements gsr {
        private final Function<gsq, gql> b = $$2 -> $$0.get($$1, (gsq)$$2);

        b(c $$0, gsu $$1) {
        }

        @Override
        public gsy a(akr $$0) {
            return gss.this.a($$0);
        }

        @Override
        public gsm a(akr $$0, gsv $$1) {
            a $$2 = new a($$0, $$1.b(), $$1.c());
            gsm $$3 = gss.this.C.get($$2);
            if ($$3 != null) {
                return $$3;
            }
            gsy $$4 = this.a($$0);
            gsm $$5 = this.a($$4, $$1);
            gss.this.C.put($$2, $$5);
            return $$5;
        }

        @Nullable
        gsm a(gsy $$0, gsv $$1) {
            ggb $$2;
            if ($$0 instanceof ggb && ($$2 = (ggb)$$0).g() == q) {
                return y.a(this.b, $$2).a(this, $$2, this.b, $$1, false);
            }
            return $$0.a(this, this.b, $$1);
        }
    }

    record a(akr a, j b, boolean c) {
        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "id;transformation;isUvLocked", "a", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "id;transformation;isUvLocked", "a", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "id;transformation;isUvLocked", "a", "b", "c"}, this, $$0);
        }
    }
}

