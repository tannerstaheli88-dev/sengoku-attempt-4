/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  it.unimi.dsi.fastutil.objects.Object2IntMap$Entry
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;

public final class bq
extends Record {
    private final Optional<jq<dac>> b;
    private final dh.d c;
    public static final Codec<bq> a = RecordCodecBuilder.create($$0 -> $$0.group((App)kb.a(lu.aL).optionalFieldOf("enchantments").forGetter(bq::a), (App)dh.d.d.optionalFieldOf("levels", (Object)dh.d.c).forGetter(bq::b)).apply((Applicative)$$0, bq::new));

    public bq(jm<dac> $$0, dh.d $$1) {
        this(Optional.of(jq.a($$0)), $$1);
    }

    public bq(jq<dac> $$0, dh.d $$1) {
        this(Optional.of($$0), $$1);
    }

    public bq(Optional<jq<dac>> $$0, dh.d $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    public boolean a(dai $$0) {
        if (this.b.isPresent()) {
            for (jm jm2 : this.b.get()) {
                if (!this.a($$0, jm2)) continue;
                return true;
            }
            return false;
        }
        if (this.c != dh.d.c) {
            for (Object2IntMap.Entry<jm<dac>> entry : $$0.b()) {
                if (!this.c.d(entry.getIntValue())) continue;
                return true;
            }
            return false;
        }
        return !$$0.d();
    }

    private boolean a(dai $$0, jm<dac> $$1) {
        int $$2 = $$0.a($$1);
        if ($$2 == 0) {
            return false;
        }
        if (this.c == dh.d.c) {
            return true;
        }
        return this.c.d($$2);
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{bq.class, "enchantments;level", "b", "c"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{bq.class, "enchantments;level", "b", "c"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{bq.class, "enchantments;level", "b", "c"}, this, $$0);
    }

    public Optional<jq<dac>> a() {
        return this.b;
    }

    public dh.d b() {
        return this.c;
    }
}

