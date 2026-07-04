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

class eal
extends eaq {
    private final jq<dfy> e;
    public static final MapCodec<eal> a = RecordCodecBuilder.mapCodec($$02 -> eal.a($$02).and((App)kb.a(lu.f).fieldOf("blocks").forGetter($$0 -> $$0.e)).apply((Applicative)$$02, eal::new));

    public eal(kh $$0, jq<dfy> $$1) {
        super($$0);
        this.e = $$1;
    }

    @Override
    protected boolean a(dtc $$0) {
        return $$0.a(this.e);
    }

    @Override
    public eag<?> a() {
        return eag.a;
    }
}

