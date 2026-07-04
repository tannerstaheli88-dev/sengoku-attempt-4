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

public class czn<T extends cyq>
implements cze<T> {
    private final MapCodec<T> x = RecordCodecBuilder.mapCodec($$1 -> $$1.group((App)cyo.e.fieldOf("category").orElse((Object)cyo.d).forGetter(cyq::d)).apply((Applicative)$$1, $$0::create));
    private final yx<wk, T> y = yx.a(cyo.g, cyq::d, $$0::create);

    public czn(a<T> $$0) {
    }

    @Override
    public MapCodec<T> a() {
        return this.x;
    }

    @Override
    public yx<wk, T> b() {
        return this.y;
    }

    @FunctionalInterface
    public static interface a<T extends cyq> {
        public T create(cyo var1);
    }
}

