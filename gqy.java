/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public class gqy
implements gqp {
    public static final MapCodec<gqy> b = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)ayx.a.fieldOf("pattern").forGetter($$0 -> $$0.c)).apply((Applicative)$$02, gqy::new));
    private final ayx c;

    public gqy(ayx $$0) {
        this.c = $$0;
    }

    @Override
    public void a(aue $$0, gqp.a $$1) {
        $$1.a(this.c.c());
    }

    @Override
    public gqr a() {
        return gqs.c;
    }
}

