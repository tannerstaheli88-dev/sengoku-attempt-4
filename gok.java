/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
import com.google.common.collect.Maps;
import java.util.Map;

public class gok
extends gov<chk, fvv<chk>> {
    private static final Map<chm, akr> a = ad.a(Maps.newEnumMap(chm.class), $$0 -> {
        $$0.put(chm.a, null);
        $$0.put(chm.b, akr.b("textures/entity/horse/horse_markings_white.png"));
        $$0.put(chm.c, akr.b("textures/entity/horse/horse_markings_whitefield.png"));
        $$0.put(chm.d, akr.b("textures/entity/horse/horse_markings_whitedots.png"));
        $$0.put(chm.e, akr.b("textures/entity/horse/horse_markings_blackdots.png"));
    });

    public gok(gmf<chk, fvv<chk>> $$0) {
        super($$0);
    }

    @Override
    public void a(fbi $$0, gez $$1, int $$2, chk $$3, float $$4, float $$5, float $$6, float $$7, float $$8, float $$9) {
        akr $$10 = a.get((Object)$$3.t());
        if ($$10 == null || $$3.ci()) {
            return;
        }
        fbm $$11 = $$1.getBuffer(gfh.i($$10));
        ((fvv)this.c()).a($$0, $$11, $$2, glk.c($$3, 0.0f));
    }
}

