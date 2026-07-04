/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  javax.annotation.Nullable
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Optional;
import javax.annotation.Nullable;

public class emw
extends enq {
    public static final MapCodec<emw> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)kb.a(lu.f).optionalFieldOf("rottable_blocks").forGetter($$0 -> $$0.b), (App)Codec.floatRange((float)0.0f, (float)1.0f).fieldOf("integrity").forGetter($$0 -> Float.valueOf($$0.c))).apply((Applicative)$$02, emw::new));
    private final Optional<jq<dfy>> b;
    private final float c;

    public emw(jq<dfy> $$0, float $$1) {
        this(Optional.of($$0), $$1);
    }

    public emw(float $$0) {
        this(Optional.empty(), $$0);
    }

    private emw(Optional<jq<dfy>> $$0, float $$1) {
        this.c = $$1;
        this.b = $$0;
    }

    @Override
    @Nullable
    public ent.c a(dcz $$0, jd $$1, jd $$2, ent.c $$3, ent.c $$4, enp $$5) {
        ayw $$6 = $$5.b($$4.a());
        if (this.b.isPresent() && !$$3.b().a(this.b.get()) || $$6.i() <= this.c) {
            return $$4;
        }
        return null;
    }

    @Override
    protected ens<?> a() {
        return ens.f;
    }
}

