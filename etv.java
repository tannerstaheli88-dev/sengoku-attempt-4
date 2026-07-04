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

public class etv
extends ete {
    public static final MapCodec<etv> a = RecordCodecBuilder.mapCodec($$02 -> etv.a($$02).and((App)awu.b(lu.I).fieldOf("options").forGetter($$0 -> $$0.b)).apply((Applicative)$$02, etv::new));
    private final awu<cui> b;

    private etv(List<evc> $$0, awu<cui> $$1) {
        super($$0);
        this.b = $$1;
    }

    public etg<etv> b() {
        return eth.G;
    }

    @Override
    public cuq a(cuq $$0, err $$1) {
        cuj.a($$0, this.b, $$1.b());
        return $$0;
    }

    public static ete.a<?> a(awu<cui> $$0) {
        return etv.a((List<evc> $$1) -> new etv((List<evc>)$$1, $$0));
    }
}

