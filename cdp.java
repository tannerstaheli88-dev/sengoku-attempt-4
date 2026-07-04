/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableSet
 *  com.mojang.datafixers.util.Pair
 *  it.unimi.dsi.fastutil.longs.Long2LongMap
 *  it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap
 */
import com.google.common.collect.ImmutableSet;
import com.mojang.datafixers.util.Pair;
import it.unimi.dsi.fastutil.longs.Long2LongMap;
import it.unimi.dsi.fastutil.longs.Long2LongOpenHashMap;
import java.util.Optional;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class cdp
extends cdy<btp> {
    private static final int a = 40;
    private static final int c = 5;
    private static final int d = 20;
    private final Long2LongMap e = new Long2LongOpenHashMap();
    private int f;
    private long g;

    public cdp() {
        super(20);
    }

    @Override
    public Set<ccs<?>> a() {
        return ImmutableSet.of(ccs.w);
    }

    @Override
    protected void a(aqu $$02, btp $$1) {
        Predicate<jd> $$3;
        if (!$$1.o_()) {
            return;
        }
        this.f = 0;
        this.g = $$02.Z() + (long)$$02.E_().a(20);
        ces $$2 = $$02.y();
        Set<Pair<jm<cev>, jd>> $$4 = $$2.b($$0 -> $$0.a(cew.n), $$3 = $$0 -> {
            long $$1 = $$0.a();
            if (this.e.containsKey($$1)) {
                return false;
            }
            if (++this.f >= 5) {
                return false;
            }
            this.e.put($$1, this.g + 40L);
            return true;
        }, $$1.do(), 48, ces.b.c).collect(Collectors.toSet());
        eps $$5 = bva.a($$1, $$4);
        if ($$5 != null && $$5.j()) {
            jd $$6 = $$5.l();
            Optional<jm<cev>> $$7 = $$2.c($$6);
            if ($$7.isPresent()) {
                $$1.dT().a(ccs.w, $$6);
            }
        } else if (this.f < 5) {
            this.e.long2LongEntrySet().removeIf($$0 -> $$0.getLongValue() < this.g);
        }
    }
}

