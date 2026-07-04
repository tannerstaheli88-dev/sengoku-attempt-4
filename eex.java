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

public class eex
implements eei {
    public static final Codec<eex> a = RecordCodecBuilder.create($$02 -> $$02.group((App)dtc.b.fieldOf("target").forGetter($$0 -> $$0.b), (App)dtc.b.fieldOf("state").forGetter($$0 -> $$0.c), (App)bpw.b(0, 12).fieldOf("radius").forGetter($$0 -> $$0.d)).apply((Applicative)$$02, eex::new));
    public final dtc b;
    public final dtc c;
    private final bpw d;

    public eex(dtc $$0, dtc $$1, bpw $$2) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
    }

    public bpw a() {
        return this.d;
    }
}

