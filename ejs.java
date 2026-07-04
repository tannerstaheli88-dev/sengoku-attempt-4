/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.DataFixer
 *  com.mojang.logging.LogUtils
 *  it.unimi.dsi.fastutil.longs.Long2BooleanMap
 *  it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectMap
 *  it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.Object2IntMaps
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.datafixers.DataFixer;
import com.mojang.logging.LogUtils;
import it.unimi.dsi.fastutil.longs.Long2BooleanMap;
import it.unimi.dsi.fastutil.longs.Long2BooleanOpenHashMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntMaps;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;
import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class ejs {
    private static final Logger a = LogUtils.getLogger();
    private static final int b = -1;
    private final dwh c;
    private final ka d;
    private final enu e;
    private final akq<dcw> f;
    private final duz g;
    private final dzm h;
    private final dcy i;
    private final dea j;
    private final long k;
    private final DataFixer l;
    private final Long2ObjectMap<Object2IntMap<ejr>> m = new Long2ObjectOpenHashMap();
    private final Map<ejr, Long2BooleanMap> n = new HashMap<ejr, Long2BooleanMap>();

    public ejs(dwh $$0, ka $$1, enu $$2, akq<dcw> $$3, duz $$4, dzm $$5, dcy $$6, dea $$7, long $$8, DataFixer $$9) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
        this.f = $$3;
        this.g = $$4;
        this.h = $$5;
        this.i = $$6;
        this.j = $$7;
        this.k = $$8;
        this.l = $$9;
    }

    public ejt a(dcd $$02, ejr $$1, eko $$22, boolean $$3) {
        long $$4 = $$02.a();
        Object2IntMap $$5 = (Object2IntMap)this.m.get($$4);
        if ($$5 != null) {
            return this.a((Object2IntMap<ejr>)$$5, $$1, $$3);
        }
        ejt $$6 = this.a($$02, $$1, $$3, $$4);
        if ($$6 != null) {
            return $$6;
        }
        if (!$$22.a($$02.e, $$02.f, this.k)) {
            return ejt.b;
        }
        boolean $$7 = this.n.computeIfAbsent($$1, $$0 -> new Long2BooleanOpenHashMap()).computeIfAbsent($$4, $$2 -> this.b($$02, $$1));
        if (!$$7) {
            return ejt.b;
        }
        return ejt.c;
    }

    private boolean b(dcd $$0, ejr $$1) {
        return $$1.b(new ejr.a(this.d, this.g, this.j, this.h, this.e, this.k, $$0, this.i, $$1.a()::a)).isPresent();
    }

    /*
     * WARNING - void declaration
     */
    @Nullable
    private ejt a(dcd $$0, ejr $$1, boolean $$2, long $$3) {
        void $$11;
        vf $$4 = new vf(new vh(ug.a, "DataVersion"), new vh("Level", "Structures", ub.b, "Starts"), new vh("structures", ub.b, "starts"));
        try {
            this.c.a($$0, $$4).join();
        }
        catch (Exception $$5) {
            a.warn("Failed to read chunk {}", (Object)$$0, (Object)$$5);
            return ejt.c;
        }
        uy $$6 = $$4.d();
        if (!($$6 instanceof ub)) {
            return null;
        }
        ub $$7 = (ub)$$6;
        int $$8 = dwj.a($$7);
        if ($$8 <= 1493) {
            return ejt.c;
        }
        dwj.a($$7, this.f, this.g.c());
        try {
            ub $$9 = azw.c.a(this.l, $$7, $$8);
        }
        catch (Exception $$10) {
            a.warn("Failed to partially datafix chunk {}", (Object)$$0, (Object)$$10);
            return ejt.c;
        }
        Object2IntMap<ejr> $$12 = this.a((ub)$$11);
        if ($$12 == null) {
            return null;
        }
        this.a($$3, $$12);
        return this.a($$12, $$1, $$2);
    }

    @Nullable
    private Object2IntMap<ejr> a(ub $$0) {
        if (!$$0.b("structures", 10)) {
            return null;
        }
        ub $$1 = $$0.p("structures");
        if (!$$1.b("starts", 10)) {
            return null;
        }
        ub $$2 = $$1.p("starts");
        if ($$2.g()) {
            return Object2IntMaps.emptyMap();
        }
        Object2IntOpenHashMap $$3 = new Object2IntOpenHashMap();
        jz<ejr> $$4 = this.d.d(lu.aR);
        for (String $$5 : $$2.e()) {
            String $$9;
            ub $$8;
            ejr $$7;
            akr $$6 = akr.c($$5);
            if ($$6 == null || ($$7 = $$4.a($$6)) == null || ($$8 = $$2.p($$5)).g() || "INVALID".equals($$9 = $$8.l("id"))) continue;
            int $$10 = $$8.h("references");
            $$3.put((Object)$$7, $$10);
        }
        return $$3;
    }

    private static Object2IntMap<ejr> a(Object2IntMap<ejr> $$0) {
        return $$0.isEmpty() ? Object2IntMaps.emptyMap() : $$0;
    }

    private ejt a(Object2IntMap<ejr> $$0, ejr $$1, boolean $$2) {
        int $$3 = $$0.getOrDefault((Object)$$1, -1);
        return $$3 != -1 && (!$$2 || $$3 == 0) ? ejt.a : ejt.b;
    }

    public void a(dcd $$0, Map<ejr, ejz> $$1) {
        long $$2 = $$0.a();
        Object2IntOpenHashMap $$3 = new Object2IntOpenHashMap();
        $$1.forEach((arg_0, arg_1) -> ejs.a((Object2IntMap)$$3, arg_0, arg_1));
        this.a($$2, (Object2IntMap<ejr>)$$3);
    }

    private void a(long $$0, Object2IntMap<ejr> $$12) {
        this.m.put($$0, ejs.a($$12));
        this.n.values().forEach($$1 -> $$1.remove($$0));
    }

    public void a(dcd $$0, ejr $$1) {
        this.m.compute($$0.a(), ($$12, $$2) -> {
            if ($$2 == null || $$2.isEmpty()) {
                $$2 = new Object2IntOpenHashMap();
            }
            $$2.computeInt((Object)$$1, ($$0, $$1) -> $$1 == null ? 1 : $$1 + 1);
            return $$2;
        });
    }

    private static /* synthetic */ void a(Object2IntMap $$0, ejr $$1, ejz $$2) {
        if ($$2.b()) {
            $$0.put((Object)$$1, $$2.f());
        }
    }
}

