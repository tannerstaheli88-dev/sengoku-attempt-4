/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.ints.Int2ObjectMap
 *  it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap
 *  it.unimi.dsi.fastutil.objects.Object2ObjectMap
 *  it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap
 */
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import java.io.IOException;
import java.util.Optional;

public class gpg<T extends btn, M extends fvk<T>>
extends gov<T, M> {
    private static final Int2ObjectMap<akr> a = (Int2ObjectMap)ad.a(new Int2ObjectOpenHashMap(), $$0 -> {
        $$0.put(1, (Object)akr.b("stone"));
        $$0.put(2, (Object)akr.b("iron"));
        $$0.put(3, (Object)akr.b("gold"));
        $$0.put(4, (Object)akr.b("emerald"));
        $$0.put(5, (Object)akr.b("diamond"));
    });
    private final Object2ObjectMap<cmp, grz.a> b = new Object2ObjectOpenHashMap();
    private final Object2ObjectMap<cmn, grz.a> c = new Object2ObjectOpenHashMap();
    private final aue d;
    private final String e;

    public gpg(gmf<T, M> $$0, aue $$1, String $$2) {
        super($$0);
        this.d = $$1;
        this.e = $$2;
    }

    @Override
    public void a(fbi $$0, gez $$1, int $$2, T $$3, float $$4, float $$5, float $$6, float $$7, float $$8, float $$9) {
        if (((bsr)$$3).ci()) {
            return;
        }
        cml $$10 = ((cmm)$$3).gv();
        cmp $$11 = $$10.a();
        cmn $$12 = $$10.b();
        grz.a $$13 = this.a(this.b, "type", lt.w, $$11);
        grz.a $$14 = this.a(this.c, "profession", lt.x, $$12);
        Object $$15 = this.c();
        ((fxu)$$15).a($$14 == grz.a.a || $$14 == grz.a.b && $$13 != grz.a.c);
        akr $$16 = this.a("type", lt.w.b($$11));
        gpg.a($$15, $$16, $$0, $$1, $$2, $$3, -1);
        ((fxu)$$15).a(true);
        if ($$12 != cmn.b && !((btn)$$3).o_()) {
            akr $$17 = this.a("profession", lt.x.b($$12));
            gpg.a($$15, $$17, $$0, $$1, $$2, $$3, -1);
            if ($$12 != cmn.m) {
                akr $$18 = this.a("profession_level", (akr)a.get(ayo.a($$10.c(), 1, a.size())));
                gpg.a($$15, $$18, $$0, $$1, $$2, $$3, -1);
            }
        }
    }

    private akr a(String $$0, akr $$12) {
        return $$12.a($$1 -> "textures/entity/" + this.e + "/" + $$0 + "/" + $$1 + ".png");
    }

    public <K> grz.a a(Object2ObjectMap<K, grz.a> $$0, String $$1, jh<K> $$2, K $$32) {
        return (grz.a)((Object)$$0.computeIfAbsent($$32, $$3 -> this.d.getResource(this.a($$1, $$2.b($$32))).flatMap($$0 -> {
            try {
                return $$0.f().a(grz.a).map(grz::a);
            }
            catch (IOException $$1) {
                return Optional.empty();
            }
        }).orElse(grz.a.a)));
    }
}

