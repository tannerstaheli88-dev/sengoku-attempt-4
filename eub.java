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

public class eub
extends ete {
    static final MapCodec<eub> a = RecordCodecBuilder.mapCodec($$02 -> eub.a($$02).and((App)evz.a.fieldOf("amplifier").forGetter($$0 -> $$0.b)).apply((Applicative)$$02, eub::new));
    private final evy b;

    private eub(List<evc> $$0, evy $$1) {
        super($$0);
        this.b = $$1;
    }

    @Override
    public Set<euk<?>> a() {
        return this.b.a();
    }

    public etg<eub> b() {
        return eth.Q;
    }

    @Override
    public cuq a(cuq $$0, err $$1) {
        int $$2 = ayo.a(this.b.a($$1), 0, 4);
        $$0.b(kq.Q, Integer.valueOf($$2));
        return $$0;
    }

    public evy c() {
        return this.b;
    }

    public static ete.a<?> a(evy $$0) {
        return eub.a((List<evc> $$1) -> new eub((List<evc>)$$1, $$0));
    }
}

