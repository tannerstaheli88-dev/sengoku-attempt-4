/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableSet
 *  com.mojang.datafixers.util.Pair
 */
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.util.Pair;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class bxe<E extends btn>
extends bvv<E> {
    public bxe(List<Pair<? extends bvi<? super E>, Integer>> $$0) {
        this((Map<ccs<?>, cct>)ImmutableMap.of(), (List<Pair<bvi<E>, Integer>>)$$0);
    }

    public bxe(Map<ccs<?>, cct> $$0, List<Pair<? extends bvi<? super E>, Integer>> $$1) {
        super($$0, (Set<ccs<?>>)ImmutableSet.of(), bvv.a.b, bvv.b.a, $$1);
    }
}

