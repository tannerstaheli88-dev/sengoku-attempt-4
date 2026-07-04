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
import java.util.Optional;

public class etm
extends ete {
    public static final MapCodec<etm> a = RecordCodecBuilder.mapCodec($$02 -> etm.a($$02).and($$02.group((App)arl.a(Codec.string((int)0, (int)32)).optionalFieldOf("title").forGetter($$0 -> $$0.c), (App)Codec.STRING.optionalFieldOf("author").forGetter($$0 -> $$0.b), (App)axw.a(0, 3).optionalFieldOf("generation").forGetter($$0 -> $$0.d))).apply((Applicative)$$02, etm::new));
    private final Optional<String> b;
    private final Optional<arl<String>> c;
    private final Optional<Integer> d;

    public etm(List<evc> $$0, Optional<arl<String>> $$1, Optional<String> $$2, Optional<Integer> $$3) {
        super($$0);
        this.b = $$2;
        this.c = $$1;
        this.d = $$3;
    }

    @Override
    protected cuq a(cuq $$0, err $$1) {
        $$0.a(kq.J, cyb.a, this::a);
        return $$0;
    }

    private cyb a(cyb $$0) {
        return new cyb(this.c.orElseGet($$0::d), this.b.orElseGet($$0::e), this.d.orElseGet($$0::f), $$0.a(), $$0.g());
    }

    public etg<etm> b() {
        return eth.M;
    }
}

