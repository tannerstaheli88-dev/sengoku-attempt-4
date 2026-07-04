/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Suppliers
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.Lists
 *  com.google.common.collect.Maps
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.logging.LogUtils
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.Keyable
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 *  org.slf4j.Logger
 */
import com.google.common.base.Suppliers;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Codec;
import com.mojang.serialization.Keyable;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import org.slf4j.Logger;

public class ddx {
    private static final Logger c = LogUtils.getLogger();
    public static final ddx a = new ddx((Map<dyu.a, jq<ebc<?>>>)ImmutableMap.of(), (List<jq<eiv>>)ImmutableList.of());
    public static final MapCodec<ddx> b = RecordCodecBuilder.mapCodec($$02 -> $$02.group((App)Codec.simpleMap(dyu.a.c, (Codec)ebc.c.promotePartial(ad.a("Carver: ", arg_0 -> ((Logger)c).error(arg_0))), (Keyable)azk.a(dyu.a.values())).fieldOf("carvers").forGetter($$0 -> $$0.d), (App)eiv.d.promotePartial(ad.a("Features: ", arg_0 -> ((Logger)c).error(arg_0))).fieldOf("features").forGetter($$0 -> $$0.e)).apply((Applicative)$$02, ddx::new));
    private final Map<dyu.a, jq<ebc<?>>> d;
    private final List<jq<eiv>> e;
    private final Supplier<List<ebq<?, ?>>> f;
    private final Supplier<Set<eiv>> g;

    ddx(Map<dyu.a, jq<ebc<?>>> $$0, List<jq<eiv>> $$1) {
        this.d = $$0;
        this.e = $$1;
        this.f = Suppliers.memoize(() -> (List)$$1.stream().flatMap(jq::a).map(jm::a).flatMap(eiv::a).filter($$0 -> $$0.b() == ece.g).collect(ImmutableList.toImmutableList()));
        this.g = Suppliers.memoize(() -> $$1.stream().flatMap(jq::a).map(jm::a).collect(Collectors.toSet()));
    }

    public Iterable<jm<ebc<?>>> a(dyu.a $$0) {
        return Objects.requireNonNullElseGet((Iterable)this.d.get($$0), List::of);
    }

    public List<ebq<?, ?>> a() {
        return this.f.get();
    }

    public List<jq<eiv>> b() {
        return this.e;
    }

    public boolean a(eiv $$0) {
        return this.g.get().contains($$0);
    }

    public static class a
    extends b {
        private final jn<eiv> a;
        private final jn<ebc<?>> b;

        public a(jn<eiv> $$0, jn<ebc<?>> $$1) {
            this.a = $$0;
            this.b = $$1;
        }

        public a a(dyu.b $$0, akq<eiv> $$1) {
            this.a($$0.ordinal(), this.a.b($$1));
            return this;
        }

        public a a(dyu.a $$0, akq<ebc<?>> $$1) {
            this.a($$0, this.b.b($$1));
            return this;
        }
    }

    public static class b {
        private final Map<dyu.a, List<jm<ebc<?>>>> a = Maps.newLinkedHashMap();
        private final List<List<jm<eiv>>> b = Lists.newArrayList();

        public b a(dyu.b $$0, jm<eiv> $$1) {
            return this.a($$0.ordinal(), $$1);
        }

        public b a(int $$0, jm<eiv> $$1) {
            this.a($$0);
            this.b.get($$0).add($$1);
            return this;
        }

        public b a(dyu.a $$02, jm<ebc<?>> $$1) {
            this.a.computeIfAbsent($$02, $$0 -> Lists.newArrayList()).add($$1);
            return this;
        }

        private void a(int $$0) {
            while (this.b.size() <= $$0) {
                this.b.add(Lists.newArrayList());
            }
        }

        public ddx a() {
            return new ddx((Map)this.a.entrySet().stream().collect(ImmutableMap.toImmutableMap(Map.Entry::getKey, $$0 -> jq.a((List)$$0.getValue()))), (List)this.b.stream().map(jq::a).collect(ImmutableList.toImmutableList()));
        }
    }
}

