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

public class eai
implements eaf {
    private final kh e;
    private final ji f;
    public static final MapCodec<eai> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)kh.v(16).optionalFieldOf("offset", (Object)kh.g).forGetter($$0 -> $$0.e), (App)ji.g.fieldOf("direction").forGetter($$0 -> $$0.f)).apply((Applicative)$$02, eai::new));

    public eai(kh $$0, ji $$1) {
        this.e = $$0;
        this.f = $$1;
    }

    public boolean a(dds $$0, jd $$1) {
        jd $$2 = $$1.a(this.e);
        return $$0.a_($$2).d($$0, $$2, this.f);
    }

    @Override
    public eag<?> a() {
        return eag.d;
    }

    @Override
    public /* synthetic */ boolean test(Object object, Object object2) {
        return this.a((dds)object, (jd)object2);
    }
}

