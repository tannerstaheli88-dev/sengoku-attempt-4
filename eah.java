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
import java.util.List;
import java.util.function.Function;

abstract class eah
implements eaf {
    protected final List<eaf> e;

    protected eah(List<eaf> $$0) {
        this.e = $$0;
    }

    public static <T extends eah> MapCodec<T> a(Function<List<eaf>, T> $$0) {
        return RecordCodecBuilder.mapCodec($$1 -> $$1.group((App)eaf.b.listOf().fieldOf("predicates").forGetter($$0 -> $$0.e)).apply((Applicative)$$1, $$0));
    }
}

