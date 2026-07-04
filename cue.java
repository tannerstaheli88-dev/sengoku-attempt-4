/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Maps
 *  com.mojang.datafixers.util.Pair
 */
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.mojang.datafixers.util.Pair;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class cue
extends cte {
    protected static final Map<dfy, Pair<Predicate<cyf>, Consumer<cyf>>> a = Maps.newHashMap((Map)ImmutableMap.of((Object)dga.i, (Object)Pair.of(cue::b, cue.a(dga.cC.o())), (Object)dga.kE, (Object)Pair.of(cue::b, cue.a(dga.cC.o())), (Object)dga.j, (Object)Pair.of(cue::b, cue.a(dga.cC.o())), (Object)dga.k, (Object)Pair.of(cue::b, cue.a(dga.j.o())), (Object)dga.sH, (Object)Pair.of($$0 -> true, cue.a(dga.j.o(), cut.dO))));

    public cue(cwi $$0, cul.a $$1) {
        super($$0, awe.bC, $$1);
    }

    @Override
    public bqr a(cyf $$0) {
        jd $$2;
        dcw $$1 = $$0.q();
        Pair<Predicate<cyf>, Consumer<cyf>> $$3 = a.get($$1.a_($$2 = $$0.a()).b());
        if ($$3 == null) {
            return bqr.e;
        }
        Predicate $$4 = (Predicate)$$3.getFirst();
        Consumer $$5 = (Consumer)$$3.getSecond();
        if ($$4.test($$0)) {
            cmx $$6 = $$0.o();
            $$1.a($$6, $$2, avp.mn, avq.e, 1.0f, 1.0f);
            if (!$$1.B) {
                $$5.accept($$0);
                if ($$6 != null) {
                    $$0.n().a(1, (btn)$$6, btn.d($$0.p()));
                }
            }
            return bqr.a($$1.B);
        }
        return bqr.e;
    }

    public static Consumer<cyf> a(dtc $$0) {
        return $$1 -> {
            $$1.q().a($$1.a(), $$0, 11);
            $$1.q().a(dxz.c, $$1.a(), dxz.a.a($$1.o(), $$0));
        };
    }

    public static Consumer<cyf> a(dtc $$0, dcv $$1) {
        return $$2 -> {
            $$2.q().a($$2.a(), $$0, 11);
            $$2.q().a(dxz.c, $$2.a(), dxz.a.a($$2.o(), $$0));
            dfy.a($$2.q(), $$2.a(), $$2.k(), new cuq($$1));
        };
    }

    public static boolean b(cyf $$0) {
        return $$0.k() != ji.a && $$0.q().a_($$0.a().d()).i();
    }
}

