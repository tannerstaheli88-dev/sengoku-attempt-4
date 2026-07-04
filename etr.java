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
import java.util.Set;

public class etr
extends ete {
    static final MapCodec<etr> a = RecordCodecBuilder.mapCodec($$02 -> etr.a($$02).and((App)evz.a.fieldOf("value").forGetter($$0 -> $$0.b)).apply((Applicative)$$02, etr::new));
    private final evy b;

    private etr(List<evc> $$0, evy $$1) {
        super($$0);
        this.b = $$1;
    }

    @Override
    public Set<euk<?>> a() {
        return this.b.a();
    }

    public etg<etr> b() {
        return eth.R;
    }

    @Override
    public cuq a(cuq $$0, err $$1) {
        $$0.b(kq.o, new cxi(this.b.a($$1)));
        return $$0;
    }
}

