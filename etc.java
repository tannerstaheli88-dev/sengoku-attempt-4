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

public class etc
extends ete {
    public static final MapCodec<etc> a = RecordCodecBuilder.mapCodec($$02 -> etc.a($$02).and((App)erq.a.fieldOf("limit").forGetter($$0 -> $$0.b)).apply((Applicative)$$02, etc::new));
    private final erq b;

    private etc(List<evc> $$0, erq $$1) {
        super($$0);
        this.b = $$1;
    }

    public etg<etc> b() {
        return eth.w;
    }

    @Override
    public Set<euk<?>> a() {
        return this.b.a();
    }

    @Override
    public cuq a(cuq $$0, err $$1) {
        int $$2 = this.b.a($$1, $$0.H());
        $$0.e($$2);
        return $$0;
    }

    public static ete.a<?> a(erq $$0) {
        return etc.a((List<evc> $$1) -> new etc((List<evc>)$$1, $$0));
    }
}

