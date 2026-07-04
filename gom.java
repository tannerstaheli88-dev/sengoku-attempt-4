/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 */
import com.google.common.collect.ImmutableMap;
import java.util.Map;

public class gom
extends gov<cfq, fvz<cfq>> {
    private static final Map<bsp.a, akr> a = ImmutableMap.of((Object)((Object)bsp.a.b), (Object)akr.b("textures/entity/iron_golem/iron_golem_crackiness_low.png"), (Object)((Object)bsp.a.c), (Object)akr.b("textures/entity/iron_golem/iron_golem_crackiness_medium.png"), (Object)((Object)bsp.a.d), (Object)akr.b("textures/entity/iron_golem/iron_golem_crackiness_high.png"));

    public gom(gmf<cfq, fvz<cfq>> $$0) {
        super($$0);
    }

    @Override
    public void a(fbi $$0, gez $$1, int $$2, cfq $$3, float $$4, float $$5, float $$6, float $$7, float $$8, float $$9) {
        if ($$3.ci()) {
            return;
        }
        bsp.a $$10 = $$3.t();
        if ($$10 == bsp.a.a) {
            return;
        }
        akr $$11 = a.get((Object)$$10);
        gom.a(this.c(), $$11, $$0, $$1, $$2, $$3, -1);
    }
}

