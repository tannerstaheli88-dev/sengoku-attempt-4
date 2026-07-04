/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableMap$Builder
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Map;
import java.util.Optional;
import java.util.function.Predicate;

public final class cs
extends Record
implements Predicate<cuq> {
    private final Optional<jq<cul>> b;
    private final dh.d c;
    private final ko d;
    private final Map<ct.a<?>, ct> e;
    public static final Codec<cs> a = RecordCodecBuilder.create($$0 -> $$0.group((App)kb.a(lu.K).optionalFieldOf("items").forGetter(cs::a), (App)dh.d.d.optionalFieldOf("count", (Object)dh.d.c).forGetter(cs::b), (App)ko.a.optionalFieldOf("components", (Object)ko.c).forGetter(cs::c), (App)ct.b.optionalFieldOf("predicates", Map.of()).forGetter(cs::d)).apply((Applicative)$$0, cs::new));

    public cs(Optional<jq<cul>> $$0, dh.d $$1, ko $$2, Map<ct.a<?>, ct> $$3) {
        this.b = $$0;
        this.c = $$1;
        this.d = $$2;
        this.e = $$3;
    }

    public boolean a(cuq $$0) {
        if (this.b.isPresent() && !$$0.a(this.b.get())) {
            return false;
        }
        if (!this.c.d($$0.H())) {
            return false;
        }
        if (!this.d.a($$0)) {
            return false;
        }
        for (ct $$1 : this.e.values()) {
            if ($$1.a($$0)) continue;
            return false;
        }
        return true;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{cs.class, "items;count;components;subPredicates", "b", "c", "d", "e"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{cs.class, "items;count;components;subPredicates", "b", "c", "d", "e"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{cs.class, "items;count;components;subPredicates", "b", "c", "d", "e"}, this, $$0);
    }

    public Optional<jq<cul>> a() {
        return this.b;
    }

    public dh.d b() {
        return this.c;
    }

    public ko c() {
        return this.d;
    }

    public Map<ct.a<?>, ct> d() {
        return this.e;
    }

    @Override
    public /* synthetic */ boolean test(Object object) {
        return this.a((cuq)object);
    }

    public static class a {
        private Optional<jq<cul>> a = Optional.empty();
        private dh.d b = dh.d.c;
        private ko c = ko.c;
        private final ImmutableMap.Builder<ct.a<?>, ct> d = ImmutableMap.builder();

        private a() {
        }

        public static a a() {
            return new a();
        }

        public a a(dcv ... $$02) {
            this.a = Optional.of(jq.a($$0 -> $$0.r().o(), $$02));
            return this;
        }

        public a a(awu<cul> $$0) {
            this.a = Optional.of(lt.g.a($$0));
            return this;
        }

        public a a(dh.d $$0) {
            this.b = $$0;
            return this;
        }

        public <T extends ct> a a(ct.a<T> $$0, T $$1) {
            this.d.put($$0, $$1);
            return this;
        }

        public a a(ko $$0) {
            this.c = $$0;
            return this;
        }

        public cs b() {
            return new cs(this.a, this.b, this.c, (Map<ct.a<?>, ct>)this.d.build());
        }
    }
}

