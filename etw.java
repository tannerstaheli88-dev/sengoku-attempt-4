/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Set;

public class etw
extends ete {
    public static final MapCodec<etw> a = RecordCodecBuilder.mapCodec($$02 -> etw.a($$02).and($$02.group((App)evz.a.fieldOf("count").forGetter($$0 -> $$0.b), (App)Codec.BOOL.fieldOf("add").orElse((Object)false).forGetter($$0 -> $$0.c))).apply((Applicative)$$02, etw::new));
    private final evy b;
    private final boolean c;

    private etw(List<evc> $$0, evy $$1, boolean $$2) {
        super($$0);
        this.b = $$1;
        this.c = $$2;
    }

    public etg<etw> b() {
        return eth.e;
    }

    @Override
    public Set<euk<?>> a() {
        return this.b.a();
    }

    @Override
    public cuq a(cuq $$0, err $$1) {
        int $$2 = this.c ? $$0.H() : 0;
        $$0.e($$2 + this.b.a($$1));
        return $$0;
    }

    public static ete.a<?> a(evy $$0) {
        return etw.a((List<evc> $$1) -> new etw((List<evc>)$$1, $$0, false));
    }

    public static ete.a<?> a(evy $$0, boolean $$1) {
        return etw.a((List<evc> $$2) -> new etw((List<evc>)$$2, $$0, $$1));
    }
}

