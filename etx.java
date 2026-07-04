/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  org.slf4j.Logger
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Set;
import org.slf4j.Logger;

public class etx
extends ete {
    private static final Logger b = LogUtils.getLogger();
    public static final MapCodec<etx> a = RecordCodecBuilder.mapCodec($$02 -> etx.a($$02).and($$02.group((App)evz.a.fieldOf("damage").forGetter($$0 -> $$0.c), (App)Codec.BOOL.fieldOf("add").orElse((Object)false).forGetter($$0 -> $$0.d))).apply((Applicative)$$02, etx::new));
    private final evy c;
    private final boolean d;

    private etx(List<evc> $$0, evy $$1, boolean $$2) {
        super($$0);
        this.c = $$1;
        this.d = $$2;
    }

    public etg<etx> b() {
        return eth.n;
    }

    @Override
    public Set<euk<?>> a() {
        return this.c.a();
    }

    @Override
    public cuq a(cuq $$0, err $$1) {
        if ($$0.l()) {
            int $$2 = $$0.o();
            float $$3 = this.d ? 1.0f - (float)$$0.n() / (float)$$2 : 0.0f;
            float $$4 = 1.0f - ayo.a(this.c.b($$1) + $$3, 0.0f, 1.0f);
            $$0.b(ayo.d($$4 * (float)$$2));
        } else {
            b.warn("Couldn't set damage of loot item {}", (Object)$$0);
        }
        return $$0;
    }

    public static ete.a<?> a(evy $$0) {
        return etx.a((List<evc> $$1) -> new etx((List<evc>)$$1, $$0, false));
    }

    public static ete.a<?> a(evy $$0, boolean $$1) {
        return etx.a((List<evc> $$2) -> new etx((List<evc>)$$2, $$0, $$1));
    }
}

