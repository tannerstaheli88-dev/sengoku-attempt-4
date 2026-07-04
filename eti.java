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

public class eti
extends ete {
    public static final MapCodec<eti> a = RecordCodecBuilder.mapCodec($$02 -> eti.a($$02).and($$02.group((App)erp.e.fieldOf("component").forGetter($$0 -> $$0.b), (App)eth.c.fieldOf("modifier").forGetter($$0 -> $$0.c))).apply((Applicative)$$02, eti::new));
    private final ero<?> b;
    private final etf c;

    private eti(List<evc> $$0, ero<?> $$1, etf $$2) {
        super($$0);
        this.b = $$1;
        this.c = $$2;
    }

    public etg<eti> b() {
        return eth.u;
    }

    @Override
    public cuq a(cuq $$0, err $$12) {
        if ($$0.e()) {
            return $$0;
        }
        this.b.a($$0, $$1 -> (cuq)this.c.apply($$1, $$12));
        return $$0;
    }

    @Override
    public void a(erx $$0) {
        super.a($$0);
        this.c.a($$0.a(".modifier"));
    }
}

