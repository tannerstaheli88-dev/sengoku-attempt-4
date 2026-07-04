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

public class eax
extends ees {
    public static final MapCodec<eax> d = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)Codec.floatRange((float)0.0f, (float)1.0f).fieldOf("probability").forGetter($$0 -> Float.valueOf($$0.l)), (App)ehx.c.fieldOf("y").forGetter($$0 -> $$0.e), (App)bpu.c.fieldOf("yScale").forGetter($$0 -> $$0.f), (App)dzs.a.fieldOf("lava_level").forGetter($$0 -> $$0.g), (App)eay.b.optionalFieldOf("debug_settings", (Object)eay.a).forGetter($$0 -> $$0.h), (App)kb.a(lu.f).fieldOf("replaceable").forGetter($$0 -> $$0.i)).apply((Applicative)$$02, eax::new));
    public final ehx e;
    public final bpu f;
    public final dzs g;
    public final eay h;
    public final jq<dfy> i;

    public eax(float $$0, ehx $$1, bpu $$2, dzs $$3, eay $$4, jq<dfy> $$5) {
        super($$0);
        this.e = $$1;
        this.f = $$2;
        this.g = $$3;
        this.h = $$4;
        this.i = $$5;
    }
}

