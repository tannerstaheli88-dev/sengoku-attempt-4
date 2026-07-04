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

public class eeo
extends eea {
    public static final Codec<eeo> c = RecordCodecBuilder.create($$02 -> $$02.group((App)egj.a.fieldOf("state_provider").forGetter($$0 -> $$0.b), (App)axw.l.fieldOf("spread_width").forGetter($$0 -> $$0.d), (App)axw.l.fieldOf("spread_height").forGetter($$0 -> $$0.e)).apply((Applicative)$$02, eeo::new));
    public final int d;
    public final int e;

    public eeo(egj $$0, int $$1, int $$2) {
        super($$0);
        this.d = $$1;
        this.e = $$2;
    }
}

