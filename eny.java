/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import javax.annotation.Nullable;

public class eny
implements eob {
    public static final MapCodec<eny> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)ub.a.fieldOf("data").forGetter($$0 -> $$0.b)).apply((Applicative)$$02, eny::new));
    private final ub b;

    public eny(ub $$0) {
        this.b = $$0;
    }

    @Override
    public ub a(ayw $$0, @Nullable ub $$1) {
        return $$1 == null ? this.b.i() : $$1.a(this.b);
    }

    @Override
    public eoc<?> a() {
        return eoc.c;
    }
}

