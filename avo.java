/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  io.netty.buffer.ByteBuf
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import java.util.Optional;

public class avo {
    public static final Codec<avo> a = RecordCodecBuilder.create($$0 -> $$0.group((App)akr.a.fieldOf("sound_id").forGetter(avo::a), (App)Codec.FLOAT.lenientOptionalFieldOf("range").forGetter(avo::b)).apply((Applicative)$$0, avo::a));
    public static final Codec<jm<avo>> b = akn.a(lu.al, a);
    public static final yx<ByteBuf, avo> c = yx.a(akr.b, avo::a, yv.i.a(yv::a), avo::b, avo::a);
    public static final yx<wk, jm<avo>> d = yv.a(lu.al, c);
    private static final float e = 16.0f;
    private final akr f;
    private final float g;
    private final boolean h;

    private static avo a(akr $$0, Optional<Float> $$12) {
        return $$12.map($$1 -> avo.a($$0, $$1.floatValue())).orElseGet(() -> avo.a($$0));
    }

    public static avo a(akr $$0) {
        return new avo($$0, 16.0f, false);
    }

    public static avo a(akr $$0, float $$1) {
        return new avo($$0, $$1, true);
    }

    private avo(akr $$0, float $$1, boolean $$2) {
        this.f = $$0;
        this.g = $$1;
        this.h = $$2;
    }

    public akr a() {
        return this.f;
    }

    public float a(float $$0) {
        if (this.h) {
            return this.g;
        }
        return $$0 > 1.0f ? 16.0f * $$0 : 16.0f;
    }

    private Optional<Float> b() {
        return this.h ? Optional.of(Float.valueOf(this.g)) : Optional.empty();
    }
}

