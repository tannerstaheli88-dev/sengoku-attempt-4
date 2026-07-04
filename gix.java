/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
import com.google.common.collect.Maps;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class gix
implements gim.a {
    private final fgo a;
    private final Map<akq<dcw>, Map<String, ejj>> b = Maps.newIdentityHashMap();
    private final Map<akq<dcw>, Map<String, aax.a>> c = Maps.newIdentityHashMap();
    private static final int d = 500;

    public gix(fgo $$0) {
        this.a = $$0;
    }

    @Override
    public void a(fbi $$0, gez $$1, double $$2, double $$3, double $$4) {
        Map<String, aax.a> $$10;
        ffy $$5 = this.a.j.l();
        akq<dcw> $$6 = this.a.r.af();
        jd $$7 = jd.a($$5.b().c, 0.0, $$5.b().e);
        fbm $$8 = $$1.getBuffer(gfh.y());
        if (this.b.containsKey($$6)) {
            for (ejj $$9 : this.b.get($$6).values()) {
                if (!$$7.a($$9.g(), 500.0)) continue;
                gex.a($$0, $$8, (double)$$9.h() - $$2, (double)$$9.i() - $$3, (double)$$9.j() - $$4, (double)($$9.k() + 1) - $$2, (double)($$9.l() + 1) - $$3, (double)($$9.m() + 1) - $$4, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f);
            }
        }
        if (($$10 = this.c.get($$6)) != null) {
            for (aax.a $$11 : $$10.values()) {
                ejj $$12 = $$11.a();
                if (!$$7.a($$12.g(), 500.0)) continue;
                if ($$11.b()) {
                    gex.a($$0, $$8, (double)$$12.h() - $$2, (double)$$12.i() - $$3, (double)$$12.j() - $$4, (double)($$12.k() + 1) - $$2, (double)($$12.l() + 1) - $$3, (double)($$12.m() + 1) - $$4, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, 0.0f);
                    continue;
                }
                gex.a($$0, $$8, (double)$$12.h() - $$2, (double)$$12.i() - $$3, (double)$$12.j() - $$4, (double)($$12.k() + 1) - $$2, (double)($$12.l() + 1) - $$3, (double)($$12.m() + 1) - $$4, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f);
            }
        }
    }

    public void a(ejj $$02, List<aax.a> $$1, akq<dcw> $$2) {
        this.b.computeIfAbsent($$2, $$0 -> new HashMap()).put($$02.toString(), $$02);
        Map $$3 = this.c.computeIfAbsent($$2, $$0 -> new HashMap());
        for (aax.a $$4 : $$1) {
            $$3.put($$4.a().toString(), $$4);
        }
    }

    @Override
    public void a() {
        this.b.clear();
        this.c.clear();
    }
}

