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

public class eak
extends eaq {
    final awu<dfy> a;
    public static final MapCodec<eak> e = RecordCodecBuilder.mapCodec($$02 -> eak.a($$02).and((App)awu.a(lu.f).fieldOf("tag").forGetter($$0 -> $$0.a)).apply((Applicative)$$02, eak::new));

    protected eak(kh $$0, awu<dfy> $$1) {
        super($$0);
        this.a = $$1;
    }

    @Override
    protected boolean a(dtc $$0) {
        return $$0.a(this.a);
    }

    @Override
    public eag<?> a() {
        return eag.b;
    }
}

