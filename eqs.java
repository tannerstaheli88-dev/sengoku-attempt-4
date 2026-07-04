/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.Object2IntMap$Entry
 *  it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap
 */
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import it.unimi.dsi.fastutil.objects.Object2IntOpenHashMap;

public class eqs
extends eql {
    public static final String a = "idcounts";
    private final Object2IntMap<String> b = new Object2IntOpenHashMap();

    public static eql.a<eqs> a() {
        return new eql.a<eqs>(eqs::new, eqs::b, azw.k);
    }

    public eqs() {
        this.b.defaultReturnValue(-1);
    }

    public static eqs b(ub $$0, jo.a $$1) {
        eqs $$2 = new eqs();
        for (String $$3 : $$0.e()) {
            if (!$$0.b($$3, 99)) continue;
            $$2.b.put((Object)$$3, $$0.h($$3));
        }
        return $$2;
    }

    @Override
    public ub a(ub $$0, jo.a $$1) {
        for (Object2IntMap.Entry $$2 : this.b.object2IntEntrySet()) {
            $$0.a((String)$$2.getKey(), $$2.getIntValue());
        }
        return $$0;
    }

    public eqr b() {
        int $$0 = this.b.getInt((Object)"map") + 1;
        this.b.put((Object)"map", $$0);
        this.c();
        return new eqr($$0);
    }
}

