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
import java.util.function.Consumer;

public class esb
extends esj {
    public static final MapCodec<esb> a = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)akr.a.fieldOf("name").forGetter($$0 -> $$0.j)).and(esb.b($$02)).apply((Applicative)$$02, esb::new));
    private final akr j;

    private esb(akr $$0, int $$1, int $$2, List<evc> $$3, List<etf> $$4) {
        super($$1, $$2, $$3, $$4);
        this.j = $$0;
    }

    @Override
    public esi a() {
        return esf.e;
    }

    @Override
    public void a(Consumer<cuq> $$0, err $$1) {
        $$1.a(this.j, $$0);
    }

    public static esj.a<?> a(akr $$0) {
        return esb.a((int $$1, int $$2, List<evc> $$3, List<etf> $$4) -> new esb($$0, $$1, $$2, $$3, $$4));
    }
}

