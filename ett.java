/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  it.unimi.dsi.fastutil.ints.IntList
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.ints.IntList;
import java.util.List;
import java.util.Optional;

public class ett
extends ete {
    public static final MapCodec<ett> a = RecordCodecBuilder.mapCodec($$02 -> ett.a($$02).and($$02.group((App)cxl.a.g.optionalFieldOf("shape").forGetter($$0 -> $$0.c), (App)cxl.b.optionalFieldOf("colors").forGetter($$0 -> $$0.d), (App)cxl.b.optionalFieldOf("fade_colors").forGetter($$0 -> $$0.e), (App)Codec.BOOL.optionalFieldOf("trail").forGetter($$0 -> $$0.f), (App)Codec.BOOL.optionalFieldOf("twinkle").forGetter($$0 -> $$0.h))).apply((Applicative)$$02, ett::new));
    public static final cxl b = new cxl(cxl.a.a, IntList.of(), IntList.of(), false, false);
    final Optional<cxl.a> c;
    final Optional<IntList> d;
    final Optional<IntList> e;
    final Optional<Boolean> f;
    final Optional<Boolean> h;

    public ett(List<evc> $$0, Optional<cxl.a> $$1, Optional<IntList> $$2, Optional<IntList> $$3, Optional<Boolean> $$4, Optional<Boolean> $$5) {
        super($$0);
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
        this.f = $$4;
        this.h = $$5;
    }

    @Override
    protected cuq a(cuq $$0, err $$1) {
        $$0.a(kq.U, b, this::a);
        return $$0;
    }

    private cxl a(cxl $$0) {
        return new cxl(this.c.orElseGet($$0::a), this.d.orElseGet($$0::b), this.e.orElseGet($$0::c), this.f.orElseGet($$0::d), this.h.orElseGet($$0::e));
    }

    public etg<ett> b() {
        return eth.L;
    }
}

