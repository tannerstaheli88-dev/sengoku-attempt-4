/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  org.slf4j.Logger
 */
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;

public class eug
extends ete {
    private static final Logger b = LogUtils.getLogger();
    public static final MapCodec<eug> a = RecordCodecBuilder.mapCodec($$0 -> eug.a($$0).apply((Applicative)$$0, eug::new));

    private eug(List<evc> $$0) {
        super($$0);
    }

    public etg<eug> b() {
        return eth.l;
    }

    @Override
    public cuq a(cuq $$0, err $$1) {
        cuq $$3;
        if ($$0.e()) {
            return $$0;
        }
        Optional<czb<czq>> $$2 = $$1.d().r().a(czf.b, new czp($$0), $$1.d());
        if ($$2.isPresent() && !($$3 = $$2.get().b().a($$1.d().H_())).e()) {
            return $$3.c($$0.H());
        }
        b.warn("Couldn't smelt {} because there is no smelting recipe", (Object)$$0);
        return $$0;
    }

    public static ete.a<?> c() {
        return eug.a(eug::new);
    }
}

