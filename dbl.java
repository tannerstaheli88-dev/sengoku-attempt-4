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

public final class dbl
extends Record
implements dbj {
    private final jq<dac> c;
    private final bpw d;
    public static final MapCodec<dbl> b = RecordCodecBuilder.mapCodec($$0 -> $$0.group((App)kb.a(lu.aL).fieldOf("enchantments").forGetter(dbl::b), (App)bpw.c.fieldOf("cost").forGetter(dbl::c)).apply((Applicative)$$0, dbl::new));

    public dbl(jq<dac> $$0, bpw $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    @Override
    public void a(cuq $$0, dai.a $$1, ayw $$2, bqp $$3) {
        List<daf> $$4 = dae.b($$2, $$0, this.d.a($$2), this.c.a());
        for (daf $$5 : $$4) {
            $$1.b($$5.a, $$5.b);
        }
    }

    public MapCodec<dbl> a() {
        return b;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{dbl.class, "enchantments;cost", "c", "d"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{dbl.class, "enchantments;cost", "c", "d"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{dbl.class, "enchantments;cost", "c", "d"}, this, $$0);
    }

    public jq<dac> b() {
        return this.c;
    }

    public bpw c() {
        return this.d;
    }
}

