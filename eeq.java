/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;

public class eeq
implements eei {
    public static final Codec<eeq> a = RecordCodecBuilder.create($$02 -> $$02.group((App)Codec.list(eeq$a.a).fieldOf("targets").forGetter($$0 -> $$0.b), (App)Codec.intRange((int)0, (int)64).fieldOf("size").forGetter($$0 -> $$0.c), (App)Codec.floatRange((float)0.0f, (float)1.0f).fieldOf("discard_chance_on_air_exposure").forGetter($$0 -> Float.valueOf($$0.d))).apply((Applicative)$$02, eeq::new));
    public final List<a> b;
    public final int c;
    public final float d;

    public eeq(List<a> $$0, int $$1, float $$2) {
        this.c = $$1;
        this.b = $$0;
        this.d = $$2;
    }

    public eeq(List<a> $$0, int $$1) {
        this($$0, $$1, 0.0f);
    }

    public eeq(enn $$0, dtc $$1, int $$2, float $$3) {
        this((List<a>)ImmutableList.of((Object)new a($$0, $$1)), $$2, $$3);
    }

    public eeq(enn $$0, dtc $$1, int $$2) {
        this((List<a>)ImmutableList.of((Object)new a($$0, $$1)), $$2, 0.0f);
    }

    public static a a(enn $$0, dtc $$1) {
        return new a($$0, $$1);
    }

    public static class a {
        public static final Codec<a> a = RecordCodecBuilder.create($$02 -> $$02.group((App)enn.c.fieldOf("target").forGetter($$0 -> $$0.b), (App)dtc.b.fieldOf("state").forGetter($$0 -> $$0.c)).apply((Applicative)$$02, a::new));
        public final enn b;
        public final dtc c;

        a(enn $$0, dtc $$1) {
            this.b = $$0;
            this.c = $$1;
        }
    }
}

