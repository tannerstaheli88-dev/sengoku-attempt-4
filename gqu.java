/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class gqu
implements gqp {
    public static final MapCodec<gqu> b = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)Codec.STRING.fieldOf("source").forGetter($$0 -> $$0.c), (App)Codec.STRING.fieldOf("prefix").forGetter($$0 -> $$0.d)).apply((Applicative)$$02, gqu::new));
    private final String c;
    private final String d;

    public gqu(String $$0, String $$1) {
        this.c = $$0;
        this.d = $$1;
    }

    @Override
    public void a(aue $$0, gqp.a $$1) {
        akk $$22 = new akk("textures/" + this.c, ".png");
        $$22.a($$0).forEach(($$2, $$3) -> {
            akr $$4 = $$22.b((akr)$$2).f(this.d);
            $$1.a($$4, (auc)$$3);
        });
    }

    @Override
    public gqr a() {
        return gqs.b;
    }
}

