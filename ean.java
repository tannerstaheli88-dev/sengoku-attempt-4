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

class ean
implements eaf {
    public static final MapCodec<ean> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)eaf.b.fieldOf("predicate").forGetter($$0 -> $$0.e)).apply((Applicative)$$02, ean::new));
    private final eaf e;

    public ean(eaf $$0) {
        this.e = $$0;
    }

    public boolean a(dds $$0, jd $$1) {
        return !this.e.test($$0, $$1);
    }

    @Override
    public eag<?> a() {
        return eag.k;
    }

    @Override
    public /* synthetic */ boolean test(Object object, Object object2) {
        return this.a((dds)object, (jd)object2);
    }
}

