/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.DynamicOps
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 *  org.slf4j.Logger
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.DynamicOps;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import javax.annotation.Nullable;
import org.slf4j.Logger;

public class enx
implements eob {
    private static final Logger b = LogUtils.getLogger();
    public static final MapCodec<enx> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)akq.a(lu.bc).fieldOf("loot_table").forGetter($$0 -> $$0.d)).apply((Applicative)$$02, enx::new));
    private final akq<erw> d;

    public enx(akq<erw> $$0) {
        this.d = $$0;
    }

    @Override
    public ub a(ayw $$0, @Nullable ub $$12) {
        ub $$2 = $$12 == null ? new ub() : $$12.i();
        akq.a(lu.bc).encodeStart((DynamicOps)up.a, this.d).resultOrPartial(arg_0 -> ((Logger)b).error(arg_0)).ifPresent($$1 -> $$2.a("LootTable", (uy)$$1));
        $$2.a("LootTableSeed", $$0.g());
        return $$2;
    }

    @Override
    public eoc<?> a() {
        return eoc.d;
    }
}

