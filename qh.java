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

public class qh {
    public static final akq<elb> a = qx.a("ancient_city/city_center");

    public static void a(qq<elb> $$0) {
        jn<enr> $$1 = $$0.a(lu.aS);
        jm.c<enr> $$2 = $$1.b(qy.G);
        jn<elb> $$3 = $$0.a(lu.aU);
        jm.c<elb> $$4 = $$3.b(qx.a);
        $$0.a(a, new elb($$4, (List<Pair<Function<elb.a, ? extends ekz>, Integer>>)ImmutableList.of((Object)Pair.of(ekz.b("ancient_city/city_center/city_center_1", $$2), (Object)1), (Object)Pair.of(ekz.b("ancient_city/city_center/city_center_2", $$2), (Object)1), (Object)Pair.of(ekz.b("ancient_city/city_center/city_center_3", $$2), (Object)1)), elb.a.b));
        qi.a($$0);
    }
}

