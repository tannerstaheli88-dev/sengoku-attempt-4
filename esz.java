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

public class esz
extends ete {
    public static final MapCodec<esz> a = RecordCodecBuilder.mapCodec($$02 -> esz.a($$02).and($$02.group((App)cs.a.fieldOf("item_filter").forGetter($$0 -> $$0.b), (App)eth.c.fieldOf("modifier").forGetter($$0 -> $$0.c))).apply((Applicative)$$02, esz::new));
    private final cs b;
    private final etf c;

    private esz(List<evc> $$0, cs $$1, etf $$2) {
        super($$0);
        this.b = $$1;
        this.c = $$2;
    }

    public etg<esz> b() {
        return eth.v;
    }

    @Override
    public cuq a(cuq $$0, err $$1) {
        if (this.b.a($$0)) {
            return (cuq)this.c.apply($$0, $$1);
        }
        return $$0;
    }

    @Override
    public void a(erx $$0) {
        super.a($$0);
        this.c.a($$0.a(".modifier"));
    }
}

