/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Set;

public class esy
extends ete {
    public static final MapCodec<esy> a = RecordCodecBuilder.mapCodec($$02 -> esy.a($$02).and((App)err.b.e.fieldOf("entity").forGetter($$0 -> $$0.b)).apply((Applicative)$$02, esy::new));
    private final err.b b;

    public esy(List<evc> $$0, err.b $$1) {
        super($$0);
        this.b = $$1;
    }

    public etg<esy> b() {
        return eth.B;
    }

    @Override
    public Set<euk<?>> a() {
        return ImmutableSet.of(this.b.a());
    }

    @Override
    public cuq a(cuq $$0, err $$1) {
        bsr bsr2;
        if ($$0.a(cut.un) && (bsr2 = $$1.c(this.b.a())) instanceof cmx) {
            cmx $$2 = (cmx)bsr2;
            $$0.b(kq.W, new cxu($$2.fX()));
        }
        return $$0;
    }

    public static ete.a<?> a(err.b $$0) {
        return esy.a((List<evc> $$1) -> new esy((List<evc>)$$1, $$0));
    }
}

