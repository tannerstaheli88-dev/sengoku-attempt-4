/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableMap
 *  com.google.common.collect.ImmutableMap$Builder
 *  com.mojang.datafixers.kinds.App
 *  com.mojang.datafixers.kinds.Applicative
 *  com.mojang.serialization.Codec
 *  com.mojang.serialization.DataResult
 *  com.mojang.serialization.Lifecycle
 *  com.mojang.serialization.codecs.RecordCodecBuilder
 */
import com.google.common.collect.ImmutableMap;
import com.mojang.datafixers.kinds.App;
import com.mojang.datafixers.kinds.Applicative;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.Lifecycle;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import java.util.Map;
import java.util.Optional;

public class ejg {
    public static final Codec<ejg> a = RecordCodecBuilder.create($$02 -> $$02.group((App)Codec.unboundedMap(akq.a(lu.bb), dwz.a).fieldOf("dimensions").forGetter($$0 -> $$0.c)).apply((Applicative)$$02, ejg::new)).validate(ejg::a);
    public static final Codec<jm<ejg>> b = akn.a(lu.aY, a);
    private final Map<akq<dwz>, dwz> c;

    public ejg(Map<akq<dwz>, dwz> $$0) {
        this.c = $$0;
    }

    private ImmutableMap<akq<dwz>, dwz> c() {
        ImmutableMap.Builder $$0 = ImmutableMap.builder();
        dzt.a(this.c.keySet().stream()).forEach($$1 -> {
            dwz $$2 = this.c.get($$1);
            if ($$2 != null) {
                $$0.put($$1, (Object)$$2);
            }
        });
        return $$0.build();
    }

    public dzt a() {
        return new dzt((Map<akq<dwz>, dwz>)this.c());
    }

    public Optional<dwz> b() {
        return Optional.ofNullable(this.c.get(dwz.b));
    }

    private static DataResult<ejg> a(ejg $$0) {
        if ($$0.b().isEmpty()) {
            return DataResult.error(() -> "Missing overworld dimension");
        }
        return DataResult.success((Object)$$0, (Lifecycle)Lifecycle.stable());
    }
}

