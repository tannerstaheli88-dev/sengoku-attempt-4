/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.HashBasedTable
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.mojang.logging.LogUtils
 *  org.slf4j.Logger
 */
import com.google.common.collect.HashBasedTable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.mojang.logging.LogUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;

public class fga
extends avs {
    private static final Logger c = LogUtils.getLogger();
    private Map<fgw, List<fse>> d = ImmutableMap.of();
    private List<fse> e = ImmutableList.of();

    public void a(Iterable<czb<?>> $$0, ka $$1) {
        Map<fgw, List<List<czb<?>>>> $$22 = fga.a($$0);
        HashMap $$32 = Maps.newHashMap();
        ImmutableList.Builder $$42 = ImmutableList.builder();
        $$22.forEach(($$3, $$4) -> $$32.put($$3, (List)$$4.stream().map($$1 -> new fse($$1, (List<czb<?>>)$$1)).peek(arg_0 -> ((ImmutableList.Builder)$$42).add(arg_0)).collect(ImmutableList.toImmutableList())));
        fgw.w.forEach(($$12, $$2) -> $$32.put($$12, (List)$$2.stream().flatMap($$1 -> ((List)$$32.getOrDefault($$1, ImmutableList.of())).stream()).collect(ImmutableList.toImmutableList())));
        this.d = ImmutableMap.copyOf((Map)$$32);
        this.e = $$42.build();
    }

    private static Map<fgw, List<List<czb<?>>>> a(Iterable<czb<?>> $$02) {
        HashMap $$1 = Maps.newHashMap();
        HashBasedTable $$2 = HashBasedTable.create();
        for (czb<?> $$3 : $$02) {
            Object $$4 = $$3.b();
            if ($$4.as_() || $$4.i()) continue;
            fgw $$5 = fga.g($$3);
            String $$6 = $$4.c();
            if ($$6.isEmpty()) {
                $$1.computeIfAbsent($$5, $$0 -> Lists.newArrayList()).add(ImmutableList.of($$3));
                continue;
            }
            List $$7 = (List)$$2.get((Object)$$5, (Object)$$6);
            if ($$7 == null) {
                $$7 = Lists.newArrayList();
                $$2.put((Object)$$5, (Object)$$6, (Object)$$7);
                $$1.computeIfAbsent($$5, $$0 -> Lists.newArrayList()).add($$7);
            }
            $$7.add($$3);
        }
        return $$1;
    }

    private static fgw g(czb<?> $$0) {
        Object $$1 = $$0.b();
        if ($$1 instanceof cyq) {
            cyq $$2 = (cyq)$$1;
            return switch ($$2.d()) {
                default -> throw new MatchException(null, null);
                case cyo.a -> fgw.b;
                case cyo.c -> fgw.d;
                case cyo.b -> fgw.c;
                case cyo.d -> fgw.e;
            };
        }
        czf<?> $$3 = $$1.e();
        if ($$1 instanceof cyh) {
            cyh $$4 = (cyh)$$1;
            cyn $$5 = $$4.f();
            if ($$3 == czf.b) {
                return switch ($$5) {
                    default -> throw new MatchException(null, null);
                    case cyn.b -> fgw.h;
                    case cyn.a -> fgw.g;
                    case cyn.c -> fgw.i;
                };
            }
            if ($$3 == czf.c) {
                return $$5 == cyn.b ? fgw.k : fgw.l;
            }
            if ($$3 == czf.d) {
                return fgw.n;
            }
            if ($$3 == czf.e) {
                return fgw.q;
            }
        }
        if ($$3 == czf.f) {
            return fgw.o;
        }
        if ($$3 == czf.g) {
            return fgw.p;
        }
        c.warn("Unknown recipe category: {}/{}", LogUtils.defer(() -> lt.q.b($$1.e())), LogUtils.defer($$0::a));
        return fgw.r;
    }

    public List<fse> b() {
        return this.e;
    }

    public List<fse> a(fgw $$0) {
        return this.d.getOrDefault((Object)$$0, Collections.emptyList());
    }
}

