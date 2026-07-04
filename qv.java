/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.mojang.datafixers.util.Pair
 */
import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.util.Pair;
import java.util.List;
import java.util.function.Function;

public class qv {
    public static final akq<elb> a = qx.a("pillager_outpost/base_plates");

    public static void a(qq<elb> $$0) {
        jn<enr> $$1 = $$0.a(lu.aS);
        jm.c<enr> $$2 = $$1.b(qy.q);
        jn<elb> $$3 = $$0.a(lu.aU);
        jm.c<elb> $$4 = $$3.b(qx.a);
        $$0.a(a, new elb($$4, (List<Pair<Function<elb.a, ? extends ekz>, Integer>>)ImmutableList.of((Object)Pair.of(ekz.a("pillager_outpost/base_plate"), (Object)1)), elb.a.b));
        qx.a($$0, "pillager_outpost/towers", new elb($$4, (List<Pair<Function<elb.a, ? extends ekz>, Integer>>)ImmutableList.of((Object)Pair.of(ekz.b((List<Function<elb.a, ? extends ekz>>)ImmutableList.of(ekz.a("pillager_outpost/watchtower"), ekz.a("pillager_outpost/watchtower_overgrown", $$2))), (Object)1)), elb.a.b));
        qx.a($$0, "pillager_outpost/feature_plates", new elb($$4, (List<Pair<Function<elb.a, ? extends ekz>, Integer>>)ImmutableList.of((Object)Pair.of(ekz.a("pillager_outpost/feature_plate"), (Object)1)), elb.a.a));
        qx.a($$0, "pillager_outpost/features", new elb($$4, (List<Pair<Function<elb.a, ? extends ekz>, Integer>>)ImmutableList.of((Object)Pair.of(ekz.a("pillager_outpost/feature_cage1"), (Object)1), (Object)Pair.of(ekz.a("pillager_outpost/feature_cage2"), (Object)1), (Object)Pair.of(ekz.a("pillager_outpost/feature_cage_with_allays"), (Object)1), (Object)Pair.of(ekz.a("pillager_outpost/feature_logs"), (Object)1), (Object)Pair.of(ekz.a("pillager_outpost/feature_tent1"), (Object)1), (Object)Pair.of(ekz.a("pillager_outpost/feature_tent2"), (Object)1), (Object)Pair.of(ekz.a("pillager_outpost/feature_targets"), (Object)1), (Object)Pair.of(ekz.h(), (Object)6)), elb.a.b));
    }
}

