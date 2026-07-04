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

public class eij
extends eix {
    public static final MapCodec<eij> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)eaf.b.fieldOf("predicate").forGetter($$0 -> $$0.c)).apply((Applicative)$$02, eij::new));
    private final eaf c;

    private eij(eaf $$0) {
        this.c = $$0;
    }

    public static eij a(eaf $$0) {
        return new eij($$0);
    }

    @Override
    protected boolean a(eiw $$0, ayw $$1, jd $$2) {
        return this.c.test($$0.d(), $$2);
    }

    @Override
    public eiz<?> b() {
        return eiz.a;
    }
}

