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

public class etq
extends ete {
    public static final MapCodec<etq> a = RecordCodecBuilder.mapCodec($$02 -> etq.a($$02).and((App)uz.j.fieldOf("tag").forGetter($$0 -> $$0.b)).apply((Applicative)$$02, etq::new));
    private final ub b;

    private etq(List<evc> $$0, ub $$1) {
        super($$0);
        this.b = $$1;
    }

    public etg<etq> b() {
        return eth.j;
    }

    @Override
    public cuq a(cuq $$02, err $$1) {
        cxh.a(kq.b, $$02, (ub $$0) -> $$0.a(this.b));
        return $$02;
    }

    @Deprecated
    public static ete.a<?> a(ub $$0) {
        return etq.a((List<evc> $$1) -> new etq((List<evc>)$$1, $$0));
    }
}

