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

public class eeg
implements eei {
    public static final Codec<eeg> a = RecordCodecBuilder.create($$02 -> $$02.group((App)Codec.intRange((int)1, (int)512).fieldOf("floor_to_ceiling_search_range").forGetter($$0 -> $$0.b), (App)bpw.b(1, 128).fieldOf("height").forGetter($$0 -> $$0.c), (App)bpw.b(1, 128).fieldOf("radius").forGetter($$0 -> $$0.d), (App)Codec.intRange((int)0, (int)64).fieldOf("max_stalagmite_stalactite_height_diff").forGetter($$0 -> $$0.e), (App)Codec.intRange((int)1, (int)64).fieldOf("height_deviation").forGetter($$0 -> $$0.f), (App)bpw.b(0, 128).fieldOf("dripstone_block_layer_thickness").forGetter($$0 -> $$0.g), (App)bpu.a(0.0f, 2.0f).fieldOf("density").forGetter($$0 -> $$0.h), (App)bpu.a(0.0f, 2.0f).fieldOf("wetness").forGetter($$0 -> $$0.i), (App)Codec.floatRange((float)0.0f, (float)1.0f).fieldOf("chance_of_dripstone_column_at_max_distance_from_center").forGetter($$0 -> Float.valueOf($$0.j)), (App)Codec.intRange((int)1, (int)64).fieldOf("max_distance_from_edge_affecting_chance_of_dripstone_column").forGetter($$0 -> $$0.k), (App)Codec.intRange((int)1, (int)64).fieldOf("max_distance_from_center_affecting_height_bias").forGetter($$0 -> $$0.l)).apply((Applicative)$$02, eeg::new));
    public final int b;
    public final bpw c;
    public final bpw d;
    public final int e;
    public final int f;
    public final bpw g;
    public final bpu h;
    public final bpu i;
    public final float j;
    public final int k;
    public final int l;

    public eeg(int $$0, bpw $$1, bpw $$2, int $$3, int $$4, bpw $$5, bpu $$6, bpu $$7, float $$8, int $$9, int $$10) {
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
        this.l = $$10;
    }
}

