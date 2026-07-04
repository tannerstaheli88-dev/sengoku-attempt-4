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

public class eic
extends ehx {
    public static final MapCodec<eic> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)bpb.b(ehx.c).fieldOf("distribution").forGetter($$0 -> $$0.b)).apply((Applicative)$$02, eic::new));
    private final bpb<ehx> b;

    public eic(bpb<ehx> $$0) {
        this.b = $$0;
    }

    @Override
    public int a(ayw $$0, dzv $$1) {
        return this.b.a($$0).orElseThrow(IllegalStateException::new).a($$0, $$1);
    }

    @Override
    public ehy<?> a() {
        return ehy.f;
    }
}

