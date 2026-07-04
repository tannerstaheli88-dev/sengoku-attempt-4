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

public class qm {
    public static final akq<elb> a = qx.a("bastion/starts");

    public static void a(qq<elb> $$0) {
        jn<enr> $$1 = $$0.a(lu.aS);
        jm.c<enr> $$2 = $$1.b(qy.w);
        jn<elb> $$3 = $$0.a(lu.aU);
        jm.c<elb> $$4 = $$3.b(qx.a);
        $$0.a(a, new elb($$4, (List<Pair<Function<elb.a, ? extends ekz>, Integer>>)ImmutableList.of((Object)Pair.of(ekz.b("bastion/units/air_base", $$2), (Object)1), (Object)Pair.of(ekz.b("bastion/hoglin_stable/air_base", $$2), (Object)1), (Object)Pair.of(ekz.b("bastion/treasure/big_air_full", $$2), (Object)1), (Object)Pair.of(ekz.b("bastion/bridge/starting_pieces/entrance_base", $$2), (Object)1)), elb.a.b));
        ql.a($$0);
        qk.a($$0);
        qo.a($$0);
        qj.a($$0);
        qn.a($$0);
    }
}

