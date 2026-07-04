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

public class ecn
implements eei {
    public static final Codec<ecn> a = RecordCodecBuilder.create($$02 -> $$02.group((App)dtc.b.fieldOf("valid_base_block").forGetter($$0 -> $$0.b), (App)dtc.b.fieldOf("stem_state").forGetter($$0 -> $$0.c), (App)dtc.b.fieldOf("hat_state").forGetter($$0 -> $$0.d), (App)dtc.b.fieldOf("decor_state").forGetter($$0 -> $$0.e), (App)eaf.b.fieldOf("replaceable_blocks").forGetter($$0 -> $$0.f), (App)Codec.BOOL.fieldOf("planted").orElse((Object)false).forGetter($$0 -> $$0.g)).apply((Applicative)$$02, ecn::new));
    public final dtc b;
    public final dtc c;
    public final dtc d;
    public final dtc e;
    public final eaf f;
    public final boolean g;

    public ecn(dtc $$0, dtc $$1, dtc $$2, dtc $$3, eaf $$4, boolean $$5) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
        this.f = $$4;
        this.g = $$5;
    }
}

