/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.MapCodec
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Optional;

public record ddo(ub d, Optional<a> e, Optional<bta> f) {
    public static final String a = "entity";
    public static final Codec<ddo> b = RecordCodecBuilder.create($$02 -> $$02.group((App)ub.a.fieldOf(a).forGetter($$0 -> $$0.d), (App)ddo$a.a.optionalFieldOf("custom_spawn_rules").forGetter($$0 -> $$0.e), (App)bta.b.optionalFieldOf("equipment").forGetter($$0 -> $$0.f)).apply((Applicative)$$02, ddo::new));
    public static final Codec<bpb<ddo>> c = bpb.a(b);

    public ddo() {
        this(new ub(), Optional.empty(), Optional.empty());
    }

    public ddo {
        if ($$0.e("id")) {
            akr $$3 = akr.c($$0.l("id"));
            if ($$3 != null) {
                $$0.a("id", $$3.toString());
            } else {
                $$0.r("id");
            }
        }
    }

    public ub a() {
        return this.d;
    }

    public Optional<a> b() {
        return this.e;
    }

    public Optional<bta> c() {
        return this.f;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{ddo.class, "entityToSpawn;customSpawnRules;equipment", "d", "e", "f"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{ddo.class, "entityToSpawn;customSpawnRules;equipment", "d", "e", "f"}, this);
    }

    @Override
    public final boolean equals(Object $$0) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{ddo.class, "entityToSpawn;customSpawnRules;equipment", "d", "e", "f"}, this, $$0);
    }

    public static final class a
    extends Record {
        private final ayg<Integer> b;
        private final ayg<Integer> c;
        private static final ayg<Integer> d = new ayg<Integer>(0, 15);
        public static final Codec<a> a = RecordCodecBuilder.create($$02 -> $$02.group((App)ddo$a.a("block_light_limit").forGetter($$0 -> $$0.b), (App)ddo$a.a("sky_light_limit").forGetter($$0 -> $$0.c)).apply((Applicative)$$02, a::new));

        public a(ayg<Integer> $$0, ayg<Integer> $$1) {
            this.b = $$0;
            this.c = $$1;
        }

        private static DataResult<ayg<Integer>> a(ayg<Integer> $$0) {
            if (!d.a($$0)) {
                return DataResult.error(() -> "Light values must be withing range " + String.valueOf(d));
            }
            return DataResult.success($$0);
        }

        private static MapCodec<ayg<Integer>> a(String $$0) {
            return ayg.a.lenientOptionalFieldOf($$0, d).validate(a::a);
        }

        public boolean a(jd $$0, aqu $$1) {
            return this.b.a($$1.a(ddf.b, $$0)) && this.c.a($$1.a(ddf.a, $$0));
        }

        @Override
        public final String toString() {
            return ObjectMethods.bootstrap("toString", new MethodHandle[]{a.class, "blockLightLimit;skyLightLimit", "b", "c"}, this);
        }

        @Override
        public final int hashCode() {
            return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{a.class, "blockLightLimit;skyLightLimit", "b", "c"}, this);
        }

        @Override
        public final boolean equals(Object $$0) {
            return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{a.class, "blockLightLimit;skyLightLimit", "b", "c"}, this, $$0);
        }

        public ayg<Integer> a() {
            return this.b;
        }

        public ayg<Integer> b() {
            return this.c;
        }
    }
}

