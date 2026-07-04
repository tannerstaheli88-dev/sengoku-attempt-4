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

public class euc
extends ete {
    public static final MapCodec<euc> a = RecordCodecBuilder.mapCodec($$02 -> euc.a($$02).and((App)cws.a.fieldOf("id").forGetter($$0 -> $$0.b)).apply((Applicative)$$02, euc::new));
    private final jm<cws> b;

    private euc(List<evc> $$0, jm<cws> $$1) {
        super($$0);
        this.b = $$1;
    }

    public etg<euc> b() {
        return eth.F;
    }

    @Override
    public cuq a(cuq $$0, err $$1) {
        $$0.a(kq.G, cwu.a, this.b, cwu::b);
        return $$0;
    }

    public static ete.a<?> a(jm<cws> $$0) {
        return euc.a((List<evc> $$1) -> new euc((List<evc>)$$1, $$0));
    }
}

