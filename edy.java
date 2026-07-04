/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class edy {
    public static final Codec<edy> a = RecordCodecBuilder.create($$02 -> $$02.group((App)eiv.b.fieldOf("feature").forGetter($$0 -> $$0.b), (App)Codec.floatRange((float)0.0f, (float)1.0f).fieldOf("chance").forGetter($$0 -> Float.valueOf($$0.c))).apply((Applicative)$$02, edy::new));
    public final jm<eiv> b;
    public final float c;

    public edy(jm<eiv> $$0, float $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    public boolean a(dds $$0, duz $$1, ayw $$2, jd $$3) {
        return this.b.a().a($$0, $$1, $$2, $$3);
    }
}

