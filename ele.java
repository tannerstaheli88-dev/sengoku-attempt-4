/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.util.Pair
 *  com.mojang.serialization.MapCodec
 */
import com.mojang.datafixers.util.Pair;
import com.mojang.serialization.MapCodec;
import java.util.List;

public class ele {
    public static MapCodec<? extends eld> a(jz<MapCodec<? extends eld>> $$0) {
        jz.a($$0, "random", elg.a);
        jz.a($$0, "random_group", elh.a);
        return jz.a($$0, "direct", elc.a);
    }

    public static void a(qq<elb> $$02, jm<elb> $$1, List<eld> $$22) {
        $$22.stream().flatMap(eld::a).map($$0 -> $$0.a().a()).forEach($$2 -> qx.a($$02, $$2, new elb($$1, List.of(Pair.of(ekz.b($$2), (Object)1)), elb.a.b)));
    }
}

