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

public class eek
implements eei {
    public static final Codec<eek> a = RecordCodecBuilder.create($$02 -> $$02.group((App)egj.a.fieldOf("cap_provider").forGetter($$0 -> $$0.b), (App)egj.a.fieldOf("stem_provider").forGetter($$0 -> $$0.c), (App)Codec.INT.fieldOf("foliage_radius").orElse((Object)2).forGetter($$0 -> $$0.d)).apply((Applicative)$$02, eek::new));
    public final egj b;
    public final egj c;
    public final int d;

    public eek(egj $$0, egj $$1, int $$2) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
    }
}

