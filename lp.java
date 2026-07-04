/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class lp
implements lk {
    public static final MapCodec<lp> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)Codec.INT.fieldOf("delay").forGetter($$0 -> $$0.c)).apply((Applicative)$$02, lp::new));
    public static final yx<wk, lp> b = yx.a(yv.g, $$0 -> $$0.c, lp::new);
    private final int c;

    public lp(int $$0) {
        this.c = $$0;
    }

    public ll<lp> a() {
        return lm.aV;
    }

    public int b() {
        return this.c;
    }
}

