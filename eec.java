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

public class eec
implements eei {
    public static final Codec<eec> a = RecordCodecBuilder.create($$02 -> $$02.group((App)bpw.b(0, 3).fieldOf("reach").forGetter($$0 -> $$0.b), (App)bpw.b(1, 10).fieldOf("height").forGetter($$0 -> $$0.c)).apply((Applicative)$$02, eec::new));
    private final bpw b;
    private final bpw c;

    public eec(bpw $$0, bpw $$1) {
        this.b = $$0;
        this.c = $$1;
    }

    public bpw a() {
        return this.b;
    }

    public bpw b() {
        return this.c;
    }
}

