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

public class qx {
    public static final akq<elb> a = qx.a("empty");

    public static akq<elb> a(String $$0) {
        return akq.a(lu.aU, akr.b($$0));
    }

    public static akq<elb> b(String $$0) {
        return akq.a(lu.aU, akr.a($$0));
    }

    public static void a(qq<elb> $$0, String $$1, elb $$2) {
        $$0.a(qx.a($$1), $$2);
    }

    public static void a(qq<elb> $$0) {
        jn<elb> $$1 = $$0.a(lu.aU);
        jm.c<elb> $$2 = $$1.b(a);
        $$0.a(a, new elb($$2, (List<Pair<Function<elb.a, ? extends ekz>, Integer>>)ImmutableList.of(), elb.a.b));
        qm.a($$0);
        qv.a($$0);
        ri.a($$0);
        qh.a($$0);
        rg.a($$0);
        rh.a($$0);
    }
}

