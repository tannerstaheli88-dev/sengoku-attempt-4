/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.mojang.datafixers.util.Pair
 *  org.joml.Quaternionf
 */
import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.util.Pair;
import java.util.Map;
import java.util.stream.Stream;
import org.joml.Quaternionf;

public class gjn
extends gki<cov> {
    private final Map<cov.b, Pair<akr, fwc<cov>>> a;

    public gjn(gkj.a $$02, boolean $$1) {
        super($$02);
        this.e = 0.8f;
        this.a = (Map)Stream.of(cov.b.values()).collect(ImmutableMap.toImmutableMap($$0 -> $$0, $$2 -> Pair.of((Object)gjn.a($$2, $$1), this.a($$02, (cov.b)$$2, $$1))));
    }

    private fwc<cov> a(gkj.a $$0, cov.b $$1, boolean $$2) {
        fyi $$3 = $$2 ? fyj.d($$1) : fyj.c($$1);
        fyk $$4 = $$0.a($$3);
        if ($$1 == cov.b.i) {
            return $$2 ? new fux($$4) : new fww($$4);
        }
        return $$2 ? new fuw($$4) : new fuq($$4);
    }

    private static akr a(cov.b $$0, boolean $$1) {
        if ($$1) {
            return akr.b("textures/entity/chest_boat/" + $$0.a() + ".png");
        }
        return akr.b("textures/entity/boat/" + $$0.a() + ".png");
    }

    @Override
    public void a(cov $$0, float $$1, float $$2, fbi $$3, gez $$4, int $$5) {
        float $$8;
        $$3.a();
        $$3.a(0.0f, 0.375f, 0.0f);
        $$3.a(a.d.rotationDegrees(180.0f - $$1));
        float $$6 = (float)$$0.O() - $$2;
        float $$7 = $$0.N() - $$2;
        if ($$7 < 0.0f) {
            $$7 = 0.0f;
        }
        if ($$6 > 0.0f) {
            $$3.a(a.b.rotationDegrees(ayo.a($$6) * $$6 * $$7 / 10.0f * (float)$$0.P()));
        }
        if (!ayo.a($$8 = $$0.a($$2), 0.0f)) {
            $$3.a(new Quaternionf().setAngleAxis($$0.a($$2) * ((float)Math.PI / 180), 1.0f, 0.0f, 1.0f));
        }
        Pair<akr, fwc<cov>> $$9 = this.a.get($$0.x());
        akr $$10 = (akr)$$9.getFirst();
        fwc $$11 = (fwc)$$9.getSecond();
        $$3.b(-1.0f, -1.0f, 1.0f);
        $$3.a(a.d.rotationDegrees(90.0f));
        $$11.a($$0, $$2, 0.0f, -0.1f, 0.0f, 0.0f);
        fbm $$12 = $$4.getBuffer($$11.a($$10));
        $$11.a($$3, $$12, $$5, gqc.d);
        if (!$$0.bk()) {
            fbm $$13 = $$4.getBuffer(gfh.i());
            if ($$11 instanceof fxx) {
                fxx $$14 = (fxx)((Object)$$11);
                $$14.c().a($$3, $$13, $$5, gqc.d);
            }
        }
        $$3.b();
        super.a($$0, $$1, $$2, $$3, $$4, $$5);
    }

    @Override
    public akr a(cov $$0) {
        return (akr)this.a.get($$0.x()).getFirst();
    }
}

