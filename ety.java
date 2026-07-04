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
import java.util.List;

public class ety
extends ete {
    public static final MapCodec<ety> a = RecordCodecBuilder.mapCodec($$02 -> ety.a($$02).and((App)ako.a(lu.K).fieldOf("item").forGetter($$0 -> $$0.b)).apply((Applicative)$$02, ety::new));
    private final jm<cul> b;

    private ety(List<evc> $$0, jm<cul> $$1) {
        super($$0);
        this.b = $$1;
    }

    public etg<ety> b() {
        return eth.f;
    }

    @Override
    public cuq a(cuq $$0, err $$1) {
        return $$0.a((dcv)this.b.a());
    }
}

