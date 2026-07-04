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

class eam
extends eaq {
    private final jq<epd> e;
    public static final MapCodec<eam> a = RecordCodecBuilder.mapCodec($$02 -> eam.a($$02).and((App)kb.a(lu.D).fieldOf("fluids").forGetter($$0 -> $$0.e)).apply((Applicative)$$02, eam::new));

    public eam(kh $$0, jq<epd> $$1) {
        super($$0);
        this.e = $$1;
    }

    @Override
    protected boolean a(dtc $$0) {
        return $$0.u().a(this.e);
    }

    @Override
    public eag<?> a() {
        return eag.c;
    }
}

