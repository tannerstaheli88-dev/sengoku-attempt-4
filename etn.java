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

public class etn
extends ete {
    public static final MapCodec<etn> a = RecordCodecBuilder.mapCodec($$02 -> etn.a($$02).and((App)kn.b.fieldOf("components").forGetter($$0 -> $$0.b)).apply((Applicative)$$02, etn::new));
    private final kn b;

    private etn(List<evc> $$0, kn $$1) {
        super($$0);
        this.b = $$1;
    }

    public etg<etn> b() {
        return eth.k;
    }

    @Override
    public cuq a(cuq $$0, err $$1) {
        $$0.a(this.b);
        return $$0;
    }

    public static <T> ete.a<?> a(kp<T> $$0, T $$1) {
        return etn.a((List<evc> $$2) -> new etn((List<evc>)$$2, kn.a().a($$0, $$1).a()));
    }
}

