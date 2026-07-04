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

public class eav
extends eax {
    public static final Codec<eav> a = RecordCodecBuilder.create($$02 -> $$02.group((App)eax.d.forGetter($$0 -> $$0), (App)bpu.c.fieldOf("vertical_rotation").forGetter($$0 -> $$0.b), (App)eav$a.a.fieldOf("shape").forGetter($$0 -> $$0.c)).apply((Applicative)$$02, eav::new));
    public final bpu b;
    public final a c;

    public eav(float $$0, ehx $$1, bpu $$2, dzs $$3, eay $$4, jq<dfy> $$5, bpu $$6, a $$7) {
        super($$0, $$1, $$2, $$3, $$4, $$5);
        this.b = $$6;
        this.c = $$7;
    }

    public eav(eax $$0, bpu $$1, a $$2) {
        this($$0.l, $$0.e, $$0.f, $$0.g, $$0.h, $$0.i, $$1, $$2);
    }

    public static class a {
        public static final Codec<a> a = RecordCodecBuilder.create($$02 -> $$02.group((App)bpu.c.fieldOf("distance_factor").forGetter($$0 -> $$0.b), (App)bpu.c.fieldOf("thickness").forGetter($$0 -> $$0.c), (App)axw.k.fieldOf("width_smoothness").forGetter($$0 -> $$0.d), (App)bpu.c.fieldOf("horizontal_radius_factor").forGetter($$0 -> $$0.e), (App)Codec.FLOAT.fieldOf("vertical_radius_default_factor").forGetter($$0 -> Float.valueOf($$0.f)), (App)Codec.FLOAT.fieldOf("vertical_radius_center_factor").forGetter($$0 -> Float.valueOf($$0.g))).apply((Applicative)$$02, a::new));
        public final bpu b;
        public final bpu c;
        public final int d;
        public final bpu e;
        public final float f;
        public final float g;

        public a(bpu $$0, bpu $$1, int $$2, bpu $$3, float $$4, float $$5) {
            this.d = $$2;
            this.e = $$3;
            this.f = $$4;
            this.g = $$5;
            this.b = $$0;
            this.c = $$1;
        }
    }
}

