/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.List;
import java.util.Optional;
import net.minecraft.server.MinecraftServer;

public final class ak
extends Record {
    private final int c;
    private final List<akq<erw>> d;
    private final List<akr> e;
    private final Optional<eo> f;
    public static final Codec<ak> a = RecordCodecBuilder.create($$0 -> $$0.group((App)Codec.INT.optionalFieldOf("experience", (Object)0).forGetter(ak::a), (App)akq.a(lu.bc).listOf().optionalFieldOf("loot", List.of()).forGetter(ak::b), (App)akr.a.listOf().optionalFieldOf("recipes", List.of()).forGetter(ak::c), (App)eo.a.optionalFieldOf("function").forGetter(ak::d)).apply((Applicative)$$0, ak::new));
    public static final ak b = new ak(0, List.of(), List.of(), Optional.empty());

    public ak(int $$0, List<akq<erw>> $$1, List<akr> $$2, Optional<eo> $$3) {
        this.c = $$0;
        this.d = $$1;
        this.e = $$2;
        this.f = $$3;
    }

    public void a(aqv $$0) {
        $$0.d(this.c);
        eru $$12 = new eru.a($$0.A()).a(eun.a, $$0).a(eun.f, $$0.dm()).a(eum.m);
        boolean $$22 = false;
        for (akq<erw> $$3 : this.d) {
            for (cuq $$4 : $$0.d.be().b($$3).a($$12)) {
                if ($$0.i($$4)) {
                    $$0.dO().a(null, $$0.dt(), $$0.dv(), $$0.dz(), avp.nC, avq.h, 0.2f, (($$0.dR().i() - $$0.dR().i()) * 0.7f + 1.0f) * 2.0f);
                    $$22 = true;
                    continue;
                }
                cjh $$5 = $$0.a($$4, false);
                if ($$5 == null) continue;
                $$5.w();
                $$5.b($$0.cz());
            }
        }
        if ($$22) {
            $$0.cd.d();
        }
        if (!this.e.isEmpty()) {
            $$0.b(this.e);
        }
        MinecraftServer $$6 = $$0.d;
        this.f.flatMap($$1 -> $$1.a($$6.aF())).ifPresent($$2 -> $$6.aF().a((ig<et>)$$2, $$0.dg().a().a(2)));
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ak.class, "experience;loot;recipes;function", "c", "d", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ak.class, "experience;loot;recipes;function", "c", "d", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ak.class, "experience;loot;recipes;function", "c", "d", "e", "f"}, this, $$0);
    }

    public int a() {
        return this.c;
    }

    public List<akq<erw>> b() {
        return this.d;
    }

    public List<akr> c() {
        return this.e;
    }

    public Optional<eo> d() {
        return this.f;
    }

    public static class a {
        private int a;
        private final ImmutableList.Builder<akq<erw>> b = ImmutableList.builder();
        private final ImmutableList.Builder<akr> c = ImmutableList.builder();
        private Optional<akr> d = Optional.empty();

        public static a a(int $$0) {
            return new a().b($$0);
        }

        public a b(int $$0) {
            this.a += $$0;
            return this;
        }

        public static a a(akq<erw> $$0) {
            return new a().b($$0);
        }

        public a b(akq<erw> $$0) {
            this.b.add($$0);
            return this;
        }

        public static a a(akr $$0) {
            return new a().b($$0);
        }

        public a b(akr $$0) {
            this.c.add((Object)$$0);
            return this;
        }

        public static a c(akr $$0) {
            return new a().d($$0);
        }

        public a d(akr $$0) {
            this.d = Optional.of($$0);
            return this;
        }

        public ak a() {
            return new ak(this.a, (List<akq<erw>>)this.b.build(), (List<akr>)this.c.build(), this.d.map(eo::new));
        }
    }
}

