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

public class efh
implements eei {
    public static final Codec<efh> a = RecordCodecBuilder.create($$02 -> $$02.group((App)awu.b(lu.f).fieldOf("replaceable").forGetter($$0 -> $$0.b), (App)egj.a.fieldOf("ground_state").forGetter($$0 -> $$0.c), (App)eiv.b.fieldOf("vegetation_feature").forGetter($$0 -> $$0.d), (App)eil.c.fieldOf("surface").forGetter($$0 -> $$0.e), (App)bpw.b(1, 128).fieldOf("depth").forGetter($$0 -> $$0.f), (App)Codec.floatRange((float)0.0f, (float)1.0f).fieldOf("extra_bottom_block_chance").forGetter($$0 -> Float.valueOf($$0.g)), (App)Codec.intRange((int)1, (int)256).fieldOf("vertical_range").forGetter($$0 -> $$0.h), (App)Codec.floatRange((float)0.0f, (float)1.0f).fieldOf("vegetation_chance").forGetter($$0 -> Float.valueOf($$0.i)), (App)bpw.c.fieldOf("xz_radius").forGetter($$0 -> $$0.j), (App)Codec.floatRange((float)0.0f, (float)1.0f).fieldOf("extra_edge_column_chance").forGetter($$0 -> Float.valueOf($$0.k))).apply((Applicative)$$02, efh::new));
    public final awu<dfy> b;
    public final egj c;
    public final jm<eiv> d;
    public final eil e;
    public final bpw f;
    public final float g;
    public final int h;
    public final float i;
    public final bpw j;
    public final float k;

    public efh(awu<dfy> $$0, egj $$1, jm<eiv> $$2, eil $$3, bpw $$4, float $$5, int $$6, float $$7, bpw $$8, float $$9) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
        this.f = $$4;
        this.g = $$5;
        this.h = $$6;
        this.i = $$7;
        this.j = $$8;
        this.k = $$9;
    }
}

