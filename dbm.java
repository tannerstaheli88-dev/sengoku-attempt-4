/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;

public final class dbm
extends Record
implements dbj {
    private final jq<dac> d;
    private final int e;
    private final int f;
    public static final int b = 10000;
    public static final MapCodec<dbm> c = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)kb.a(lu.aL).fieldOf("enchantments").forGetter(dbm::b), (App)axw.a(1, 10000).fieldOf("min_cost").forGetter(dbm::c), (App)axw.a(0, 10000).fieldOf("max_cost_span").forGetter(dbm::d)).apply((Applicative)$$0, dbm::new));

    public dbm(jq<dac> $$0, int $$1, int $$2) {
        this.d = $$0;
        this.e = $$1;
        this.f = $$2;
    }

    @Override
    public void a(cuq $$0, dai.a $$1, ayw $$2, bqp $$3) {
        float $$4 = $$3.d();
        int $$5 = ayo.b($$2, this.e, this.e + (int)($$4 * (float)this.f));
        List<daf> $$6 = dae.b($$2, $$0, $$5, this.d.a());
        for (daf $$7 : $$6) {
            $$1.b($$7.a, $$7.b);
        }
    }

    public MapCodec<dbm> a() {
        return c;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dbm.class, "enchantments;minCost;maxCostSpan", "d", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dbm.class, "enchantments;minCost;maxCostSpan", "d", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dbm.class, "enchantments;minCost;maxCostSpan", "d", "e", "f"}, this, $$0);
    }

    public jq<dac> b() {
        return this.d;
    }

    public int c() {
        return this.e;
    }

    public int d() {
        return this.f;
    }
}

