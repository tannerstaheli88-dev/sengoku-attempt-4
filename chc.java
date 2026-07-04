/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableSet
 *  com.mojang.datafixers.util.Pair
 */
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.util.Pair;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class chc {
    private static final float a = 2.0f;
    private static final float b = 0.5f;
    private static final float c = 1.25f;

    protected static buq<?> a(buq<chb> $$0) {
        chc.b($$0);
        chc.c($$0);
        $$0.a((Set<com>)ImmutableSet.of((Object)com.a));
        $$0.b(com.b);
        $$0.f();
        return $$0;
    }

    private static void b(buq<chb> $$0) {
        $$0.a(com.a, 0, (ImmutableList<bvi<chb>>)ImmutableList.of(new bvc(2.0f), (Object)new bwn(45, 90), (Object)new bwr(), (Object)new bvn(ccs.P)));
    }

    private static void c(buq<chb> $$02) {
        $$02.a(com.b, (ImmutableList<Pair<Integer, bvi<chb>>>)ImmutableList.of((Object)Pair.of((Object)0, bxh.a(bsx.by, 6.0f, bqc.a(30, 60))), (Object)Pair.of((Object)1, (Object)new bvu($$0 -> Float.valueOf(1.25f))), (Object)Pair.of((Object)2, new bvv((Map<ccs<?>, cct>)ImmutableMap.of(ccs.m, (Object)((Object)cct.b)), (Set<ccs<?>>)ImmutableSet.of(), bvv.a.a, bvv.b.b, ImmutableList.of((Object)Pair.of(bwz.c(0.5f), (Object)2), (Object)Pair.of(bxo.a(0.5f, 3), (Object)3), (Object)Pair.of(byu.a(bsr::bi), (Object)5))))));
    }

    public static void a(chb $$0) {
        $$0.dT().a((List<com>)ImmutableList.of((Object)com.b));
    }
}

