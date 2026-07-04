/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.reflect.TypeToken
 *  com.mojang.logging.LogUtils
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.mojang.logging.LogUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class gvf
extends auj<a> {
    public static final akr a = akr.b("empty");
    public static final gtx b = new gtx(a, bps.a(1.0f), bps.a(1.0f), 1, gtx.a.a, false, false, 16);
    public static final akr c = akr.b("intentionally_empty");
    public static final gvg d = new gvg(c, null);
    public static final gtx e = new gtx(c, bps.a(1.0f), bps.a(1.0f), 1, gtx.a.a, false, false, 16);
    static final Logger f = LogUtils.getLogger();
    private static final String g = "sounds.json";
    private static final Gson h = new GsonBuilder().registerTypeHierarchyAdapter(wz.class, (Object)new wz.b(ka.b)).registerTypeAdapter(gty.class, (Object)new gtz()).create();
    private static final TypeToken<Map<String, gty>> i = new TypeToken<Map<String, gty>>(){};
    private final Map<akr, gvg> j = Maps.newHashMap();
    private final gvc k;
    private final Map<akr, auc> l = new HashMap<akr, auc>();

    public gvf(fgs $$0) {
        this.k = new gvc(this, $$0, auh.fromMap(this.l));
    }

    protected a a(aue $$0, bnf $$1) {
        a $$2 = new a();
        $$1.a();
        $$1.a("list");
        $$2.a($$0);
        $$1.c();
        for (String $$3 : $$0.a()) {
            $$1.a($$3);
            try {
                List<auc> $$4 = $$0.a(akr.a($$3, g));
                for (auc $$5 : $$4) {
                    $$1.a($$5.b());
                    try (BufferedReader $$6 = $$5.e();){
                        $$1.a("parse");
                        Map<String, gty> $$7 = aye.a(h, (Reader)$$6, i);
                        $$1.b("register");
                        for (Map.Entry<String, gty> $$8 : $$7.entrySet()) {
                            $$2.a(akr.a($$3, $$8.getKey()), $$8.getValue());
                        }
                        $$1.c();
                    }
                    catch (RuntimeException $$9) {
                        f.warn("Invalid {} in resourcepack: '{}'", new Object[]{g, $$5.b(), $$9});
                    }
                    $$1.c();
                }
            }
            catch (IOException iOException) {
                // empty catch block
            }
            $$1.c();
        }
        $$1.b();
        return $$2;
    }

    @Override
    protected void a(a $$0, aue $$1, bnf $$2) {
        $$0.a(this.j, this.l, this.k);
        if (ab.aV) {
            for (akr $$3 : this.j.keySet()) {
                gvg $$4 = this.j.get($$3);
                if (xc.b($$4.a()) || !lt.b.d($$3)) continue;
                f.error("Missing subtitle {} for sound event: {}", (Object)$$4.a(), (Object)$$3);
            }
        }
        if (f.isDebugEnabled()) {
            for (akr $$5 : this.j.keySet()) {
                if (lt.b.d($$5)) continue;
                f.debug("Not having sound event for: {}", (Object)$$5);
            }
        }
        this.k.a();
    }

    public List<String> a() {
        return this.k.h();
    }

    public ezh b() {
        return this.k.i();
    }

    static boolean a(gtx $$0, akr $$1, auh $$2) {
        akr $$3 = $$0.b();
        if ($$2.getResource($$3).isEmpty()) {
            f.warn("File {} does not exist, cannot add it to event {}", (Object)$$3, (Object)$$1);
            return false;
        }
        return true;
    }

    @Nullable
    public gvg a(akr $$0) {
        return this.j.get($$0);
    }

    public Collection<akr> d() {
        return this.j.keySet();
    }

    public void a(gub $$0) {
        this.k.a($$0);
    }

    public void a(gua $$0) {
        this.k.c($$0);
    }

    public void a(gua $$0, int $$1) {
        this.k.a($$0, $$1);
    }

    public void a(ffy $$0) {
        this.k.a($$0);
    }

    public void e() {
        this.k.e();
    }

    public void f() {
        this.k.d();
    }

    public void g() {
        this.k.b();
    }

    public void h() {
        this.k.c();
    }

    public void a(boolean $$0) {
        this.k.a($$0);
    }

    public void i() {
        this.k.f();
    }

    public void a(avq $$0, float $$1) {
        if ($$0 == avq.a && $$1 <= 0.0f) {
            this.f();
        }
        this.k.a($$0, $$1);
    }

    public void b(gua $$0) {
        this.k.a($$0);
    }

    public boolean c(gua $$0) {
        return this.k.b($$0);
    }

    public void a(gve $$0) {
        this.k.a($$0);
    }

    public void b(gve $$0) {
        this.k.b($$0);
    }

    public void a(@Nullable akr $$0, @Nullable avq $$1) {
        this.k.a($$0, $$1);
    }

    public String j() {
        return this.k.g();
    }

    public void k() {
        this.k.a();
    }

    @Override
    protected /* synthetic */ Object b(aue aue2, bnf bnf2) {
        return this.a(aue2, bnf2);
    }

    protected static class a {
        final Map<akr, gvg> a = Maps.newHashMap();
        private Map<akr, auc> b = Map.of();

        protected a() {
        }

        void a(aue $$0) {
            this.b = gtx.a.a($$0);
        }

        /*
         * WARNING - void declaration
         */
        void a(akr $$0, gty $$1) {
            boolean $$3;
            gvg $$2 = this.a.get($$0);
            boolean bl2 = $$3 = $$2 == null;
            if ($$3 || $$1.b()) {
                if (!$$3) {
                    f.debug("Replaced sound event location {}", (Object)$$0);
                }
                $$2 = new gvg($$0, $$1.c());
                this.a.put($$0, $$2);
            }
            auh $$4 = auh.fromMap(this.b);
            block4: for (final gtx $$5 : $$1.a()) {
                void $$9;
                final akr $$6 = $$5.a();
                switch ($$5.f()) {
                    case a: {
                        if (!gvf.a($$5, $$0, $$4)) continue block4;
                        gtx $$7 = $$5;
                        break;
                    }
                    case b: {
                        gvh<gtx> $$8 = new gvh<gtx>(){

                            @Override
                            public int e() {
                                gvg $$0 = a.get($$6);
                                return $$0 == null ? 0 : $$0.e();
                            }

                            public gtx a(ayw $$0) {
                                gvg $$1 = a.get($$6);
                                if ($$1 == null) {
                                    return gvf.b;
                                }
                                gtx $$2 = $$1.a($$0);
                                return new gtx($$2.a(), new bpy($$2.c(), $$5.c()), new bpy($$2.d(), $$5.d()), $$5.e(), gtx.a.a, $$2.g() || $$5.g(), $$2.h(), $$2.i());
                            }

                            @Override
                            public void a(gvc $$0) {
                                gvg $$1 = a.get($$6);
                                if ($$1 == null) {
                                    return;
                                }
                                $$1.a($$0);
                            }

                            @Override
                            public /* synthetic */ Object b(ayw ayw2) {
                                return this.a(ayw2);
                            }
                        };
                        break;
                    }
                    default: {
                        throw new IllegalStateException("Unknown SoundEventRegistration type: " + String.valueOf((Object)$$5.f()));
                    }
                }
                $$2.a((gvh<gtx>)$$9);
            }
        }

        public void a(Map<akr, gvg> $$0, Map<akr, auc> $$1, gvc $$2) {
            $$0.clear();
            $$1.clear();
            $$1.putAll(this.b);
            for (Map.Entry<akr, gvg> $$3 : this.a.entrySet()) {
                $$0.put($$3.getKey(), $$3.getValue());
                $$3.getValue().a($$2);
            }
        }
    }
}

