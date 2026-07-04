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

public class eaj
implements eaf {
    public static final MapCodec<eaj> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)kh.v(16).optionalFieldOf("offset", (Object)jd.c).forGetter($$0 -> $$0.e)).apply((Applicative)$$02, eaj::new));
    private final kh e;

    public eaj(kh $$0) {
        this.e = $$0;
    }

    public boolean a(dds $$0, jd $$1) {
        return !$$0.s($$1.a(this.e));
    }

    @Override
    public eag<?> a() {
        return eag.h;
    }

    @Override
    public /* synthetic */ boolean test(Object object, Object object2) {
        return this.a((dds)object, (jd)object2);
    }
}

